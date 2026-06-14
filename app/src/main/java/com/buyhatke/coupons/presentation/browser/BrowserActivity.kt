package com.buyhatke.coupons.presentation.browser

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.buyhatke.coupons.R
import com.buyhatke.coupons.databinding.ActivityBrowserBinding
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase
import com.buyhatke.coupons.presentation.common.BaseActivity
import com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet
import com.buyhatke.coupons.presentation.overlay.FloatingBubbleService
import com.buyhatke.coupons.util.Constants
import com.buyhatke.coupons.util.CouponJsInjector
import com.buyhatke.coupons.util.SiteDetector
import com.buyhatke.coupons.util.applySystemBarInsets
import com.buyhatke.coupons.util.showToast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@AndroidEntryPoint
class BrowserActivity : BaseActivity(), CouponBridge.Listener,
    CouponProgressBottomSheet.Callback {

    private lateinit var binding: ActivityBrowserBinding
    private val viewModel: BrowserViewModel by viewModels()

    private lateinit var localBroadcastManager: LocalBroadcastManager

    private val bubbleTapReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action == Constants.ACTION_BUBBLE_TAPPED) {
                viewModel.startCouponFlow()
            }
        }
    }

    // ── Lifecycle ──────────────────────────────────────────────────────────────

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBrowserBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.appbar.applySystemBarInsets(top = true, bottom = false)

        localBroadcastManager = LocalBroadcastManager.getInstance(this)

        val url = intent.getStringExtra(EXTRA_URL) ?: Constants.URL_MYNTRA
        val sitePos = intent.getIntExtra(EXTRA_SITE_POS, Constants.POS_MYNTRA)
        viewModel.setSitePos(sitePos)

        setupToolbar(url, sitePos)
        setupWebView()
        observeViewModel()
        loadUrl(url)
    }

    override fun onStart() {
        super.onStart()
        localBroadcastManager.registerReceiver(
            bubbleTapReceiver,
            IntentFilter(Constants.ACTION_BUBBLE_TAPPED)
        )
    }

    override fun onStop() {
        super.onStop()
        localBroadcastManager.unregisterReceiver(bubbleTapReceiver)
    }

    override fun onDestroy() {
        super.onDestroy()
        destroyWebView()
        stopBubbleService()
    }

    // ── Setup ─────────────────────────────────────────────────────────────────

    private fun setupToolbar(url: String, sitePos: Int) {
        val site = SiteDetector.siteForPos(sitePos)
        binding.tvToolbarTitle.text = site.displayName
        binding.btnBack.setOnClickListener {
            if (binding.webView.canGoBack()) binding.webView.goBack()
            else finish()
        }
        binding.btnRefresh.setOnClickListener { binding.webView.reload() }
    }

    @Suppress("SetJavaScriptEnabled")
    private fun setupWebView() {
        binding.webView.apply {
            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                setSupportZoom(true)
                builtInZoomControls = true
                displayZoomControls = false
                useWideViewPort = true
                loadWithOverviewMode = true
                // Set a real Chrome UA so sites don't block the WebView
                userAgentString = "Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 " +
                    "(KHTML, like Gecko) Chrome/124.0.0.0 Mobile Safari/537.36"
            }

            // Register the JS bridge BEFORE loading any URL
            addJavascriptInterface(CouponBridge(this@BrowserActivity), CouponBridge.BRIDGE_NAME)

            webViewClient = HatkeWebViewClient()
            webChromeClient = HatkeWebChromeClient()
        }
    }

    private fun loadUrl(url: String) {
        binding.webView.loadUrl(url)
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch { viewModel.uiState.collect { } } // reserved for future state-driven UI
                launch {
                    viewModel.events.collect { event ->
                        when (event) {
                            is BrowserViewModel.BrowserEvent.ShowBubble -> showBubble()
                            is BrowserViewModel.BrowserEvent.HideBubble -> hideBubble()
                            is BrowserViewModel.BrowserEvent.ShowCouponProgress ->
                                showCouponProgress(event.coupons)
                            is BrowserViewModel.BrowserEvent.ShowError ->
                                showToast(event.message)
                            is BrowserViewModel.BrowserEvent.ShowNoCouponsMessage ->
                                showToast(getString(R.string.error_api_failed))
                        }
                    }
                }
            }
        }
    }

    // ── Bubble / Overlay ──────────────────────────────────────────────────────

    private fun showBubble() {
        if (!Settings.canDrawOverlays(this)) {
            requestOverlayPermission()
            return
        }
        // Starting the service is enough — FloatingBubbleService.onStartCommand shows
        // the bubble directly, avoiding a race where the broadcast arrives before
        // the service has registered its receiver in onCreate().
        startForegroundService(Intent(this, FloatingBubbleService::class.java))
    }

    private fun hideBubble() {
        localBroadcastManager.sendBroadcast(Intent(Constants.ACTION_HIDE_BUBBLE))
    }

    private fun stopBubbleService() {
        localBroadcastManager.sendBroadcast(Intent(Constants.ACTION_HIDE_BUBBLE))
        stopService(Intent(this, FloatingBubbleService::class.java))
    }

    private fun requestOverlayPermission() {
        AlertDialog.Builder(this)
            .setTitle(R.string.overlay_permission_title)
            .setMessage(R.string.overlay_permission_message)
            .setPositiveButton(R.string.overlay_permission_go_to_settings) { _, _ ->
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            }
            .setNegativeButton(R.string.overlay_permission_cancel) { dialog, _ ->
                dialog.dismiss()
                showToast(R.string.overlay_permission_denied_toast)
            }
            .show()
    }

    // ── Coupon flow ───────────────────────────────────────────────────────────

    private fun showCouponProgress(coupons: List<Coupon>) {
        val sheet = CouponProgressBottomSheet.newInstance(ArrayList(coupons))
        sheet.show(supportFragmentManager, CouponProgressBottomSheet.TAG)
    }

    /** Called by CouponProgressBottomSheet when it needs to inject a coupon. */
    override fun onApplyCoupon(coupon: Coupon) {
        lifecycleScope.launch(Dispatchers.Main) {
            delay(Constants.JS_INJECT_DELAY_MS)
            val js = CouponJsInjector.buildApplyCouponJs(coupon.code)
            binding.webView.evaluateJavascript(js, null)
        }
    }

    // ── JS Bridge callbacks (called on a background thread by WebView) ─────────

    override fun onCheckoutDetected(url: String) {
        runOnUiThread { viewModel.onCheckoutPageDetected() }
    }

    override fun onCouponApplySuccess(couponCode: String, discountText: String) {
        viewModel.onJsCouponSuccess(couponCode, discountText)
    }

    override fun onCouponApplyError(couponCode: String, reason: String) {
        viewModel.onJsCouponError(couponCode, reason)
    }

    override fun onCartTotalRead(totalText: String) {
        Log.d(TAG, "Cart total from DOM: $totalText")
    }

    // ── WebView cleanup ───────────────────────────────────────────────────────

    private fun destroyWebView() {
        binding.webView.apply {
            clearHistory()
            removeAllViews()
            stopLoading()
            destroy()
        }
    }

    // ── Inner WebViewClient ───────────────────────────────────────────────────

    private inner class HatkeWebViewClient : WebViewClient() {

        override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
            binding.progressBar.visibility = View.VISIBLE
            binding.tvToolbarUrl.text = url
            viewModel.onPageChanged(url)
        }

        override fun onPageFinished(view: WebView, url: String) {
            binding.progressBar.visibility = View.GONE
            // Inject checkout observer on every page load
            lifecycleScope.launch(Dispatchers.Main) {
                delay(Constants.JS_INJECT_DELAY_MS)
                view.evaluateJavascript(CouponJsInjector.CHECKOUT_OBSERVER_JS, null)
            }
        }

        override fun onReceivedError(
            view: WebView,
            request: WebResourceRequest,
            error: WebResourceError
        ) {
            if (request.isForMainFrame) {
                Log.e(TAG, "WebView error: ${error.description} for ${request.url}")
            }
        }

        @Deprecated("Needed for API < 24")
        override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
            viewModel.onPageChanged(url)
            return false
        }

        override fun shouldOverrideUrlLoading(
            view: WebView,
            request: WebResourceRequest
        ): Boolean {
            viewModel.onPageChanged(request.url.toString())
            return false
        }
    }

    // ── Inner WebChromeClient ─────────────────────────────────────────────────

    private inner class HatkeWebChromeClient : WebChromeClient() {
        override fun onProgressChanged(view: WebView, newProgress: Int) {
            binding.progressBar.progress = newProgress
            binding.progressBar.visibility = if (newProgress == 100) View.GONE else View.VISIBLE
        }

        override fun onReceivedTitle(view: WebView, title: String) {
            binding.tvToolbarTitle.text = title.take(30)
        }
    }

    companion object {
        const val EXTRA_URL = "extra_url"
        const val EXTRA_SITE_POS = "extra_site_pos"
        private const val TAG = "BrowserActivity"
    }
}
