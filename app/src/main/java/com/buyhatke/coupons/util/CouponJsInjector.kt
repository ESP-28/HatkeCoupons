package com.buyhatke.coupons.util

/**
 * Generates JavaScript snippets for coupon operations inside the WebView.
 * All scripts are wrapped in try/catch and report back via AndroidBridge.
 */
object CouponJsInjector {

    /**
     * Mutation observer script — injected on every page load.
     * Calls AndroidBridge.onCheckoutDetected() when checkout DOM elements appear.
     */
    val CHECKOUT_OBSERVER_JS = """
        (function() {
            try {
                var _hk_observer;
                function _hk_checkForCheckout() {
                    var checkoutSelectors = [
                        '[id*="checkout"]', '[class*="checkout"]',
                        '[id*="cart"]', '[class*="cart"]',
                        '[id*="payment"]', '[class*="payment"]',
                        'input[id*="coupon"]', 'input[name*="coupon"]',
                        'input[id*="promo"]', 'input[name*="promo"]'
                    ];
                    for (var i = 0; i < checkoutSelectors.length; i++) {
                        if (document.querySelector(checkoutSelectors[i])) {
                            if (typeof AndroidBridge !== 'undefined') {
                                AndroidBridge.onCheckoutDetected(window.location.href);
                            }
                            if (_hk_observer) { _hk_observer.disconnect(); }
                            return;
                        }
                    }
                }
                _hk_checkForCheckout();
                _hk_observer = new MutationObserver(function(mutations) {
                    _hk_checkForCheckout();
                });
                _hk_observer.observe(document.body, { childList: true, subtree: true });
            } catch(e) {
                // Silently ignore — page may not have body yet
            }
        })();
    """.trimIndent()

    /**
     * Applies a coupon code to the cart.
     * Tries multiple common DOM selector patterns in a fallback chain.
     * Reports result via AndroidBridge.onCouponApplySuccess/Error.
     */
    fun buildApplyCouponJs(couponCode: String): String {
        val escapedCode = couponCode.replace("'", "\\'").replace("\"", "\\\"")
        return """
            (function() {
                try {
                    var code = '$escapedCode';
                    var inputSelectors = [
                        'input[id*="coupon"]', 'input[name*="coupon"]',
                        'input[placeholder*="coupon" i]', 'input[placeholder*="promo" i]',
                        'input[id*="promo"]', 'input[name*="promo"]',
                        'input[id*="voucher"]', 'input[name*="voucher"]',
                        'input[id*="discount"]', 'input[name*="discount"]',
                        '#couponCode', '#promoCode', '#voucherCode',
                        '.coupon-input input', '.promo-input input'
                    ];
                    var applySelectors = [
                        'button[id*="apply"]', 'button[class*="apply"]',
                        'a[id*="apply"]', 'a[class*="apply"]',
                        'button[id*="coupon"]', 'a[id*="coupon"]',
                        '[data-action="apply-coupon"]',
                        '.apply-coupon', '#applyCoupon', '#applyPromo',
                        'button[type="submit"][id*="coupon"]'
                    ];
                    var input = null;
                    for (var i = 0; i < inputSelectors.length; i++) {
                        input = document.querySelector(inputSelectors[i]);
                        if (input) break;
                    }
                    if (!input) {
                        AndroidBridge.onCouponApplyError(code, 'NO_INPUT');
                        return;
                    }
                    input.value = code;
                    input.dispatchEvent(new Event('input', { bubbles: true }));
                    input.dispatchEvent(new Event('change', { bubbles: true }));
                    input.dispatchEvent(new KeyboardEvent('keyup', { bubbles: true }));

                    var applyBtn = null;
                    for (var j = 0; j < applySelectors.length; j++) {
                        applyBtn = document.querySelector(applySelectors[j]);
                        if (applyBtn) break;
                    }
                    if (!applyBtn) {
                        // Try submitting the parent form
                        var form = input.closest('form');
                        if (form) {
                            form.dispatchEvent(new Event('submit', { bubbles: true, cancelable: true }));
                            AndroidBridge.onCouponApplySuccess(code, '0');
                        } else {
                            AndroidBridge.onCouponApplyError(code, 'NO_BUTTON');
                        }
                        return;
                    }
                    applyBtn.click();
                    setTimeout(function() {
                        try {
                            var discountSelectors = [
                                '[class*="discount"]', '[class*="saving"]',
                                '[class*="promo-value"]', '[id*="discount"]'
                            ];
                            var discountEl = null;
                            for (var k = 0; k < discountSelectors.length; k++) {
                                discountEl = document.querySelector(discountSelectors[k]);
                                if (discountEl) break;
                            }
                            var discountText = discountEl ? discountEl.innerText.trim() : '0';
                            AndroidBridge.onCouponApplySuccess(code, discountText);
                        } catch(e2) {
                            AndroidBridge.onCouponApplySuccess(code, '0');
                        }
                    }, 1500);
                } catch(e) {
                    AndroidBridge.onCouponApplyError('$escapedCode', e.message || 'EXCEPTION');
                }
            })();
        """.trimIndent()
    }

    /** Reads the current cart total from the page DOM. */
    val READ_CART_TOTAL_JS = """
        (function() {
            try {
                var totalSelectors = [
                    '[class*="total"]', '[id*="total"]',
                    '[class*="grand-total"]', '[id*="grand-total"]',
                    '[class*="order-total"]', '[data-qa="order-total"]'
                ];
                for (var i = 0; i < totalSelectors.length; i++) {
                    var el = document.querySelector(totalSelectors[i]);
                    if (el && el.innerText.trim()) {
                        AndroidBridge.onCartTotalRead(el.innerText.trim());
                        return;
                    }
                }
                AndroidBridge.onCartTotalRead('unknown');
            } catch(e) {
                AndroidBridge.onCartTotalRead('error');
            }
        })();
    """.trimIndent()
}
