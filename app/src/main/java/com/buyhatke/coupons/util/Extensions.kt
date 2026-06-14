package com.buyhatke.coupons.util

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.StringRes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updateLayoutParams
import androidx.core.view.updatePadding
import kotlinx.coroutines.delay

fun View.show() { isVisible = true }
fun View.hide() { isVisible = false }
fun View.invisible() { visibility = View.INVISIBLE }

fun Context.showToast(@StringRes messageRes: Int, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, messageRes, duration).show()
}

fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

/** Formats a number as Indian rupee string, e.g. 1200 → "₹1,200" */
fun Number.toRupeeString(): String {
    val amount = this.toLong()
    return if (amount == 0L) "₹0" else "₹${String.format("%,d", amount)}"
}

/** Parses a discount string that may contain "₹", "%", or just numbers. Returns 0 if unparseable. */
fun String.parseDiscount(): Double {
    return try {
        this.replace("[^0-9.]".toRegex(), "").toDoubleOrNull() ?: 0.0
    } catch (e: NumberFormatException) {
        0.0
    }
}

/** Triggers a confirm-style haptic feedback. */
fun Context.triggerHapticConfirm() {
    try {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val manager = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
            manager.defaultVibrator.vibrate(
                VibrationEffect.createPredefined(VibrationEffect.EFFECT_HEAVY_CLICK)
            )
        } else {
            @Suppress("DEPRECATION")
            val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(50L, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(50L)
            }
        }
    } catch (_: Exception) {
        // Vibration not critical — swallow
    }
}

/** Applies window insets as padding so content doesn't hide behind system bars. */
fun View.applySystemBarInsets(top: Boolean = true, bottom: Boolean = true) {
    ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.updatePadding(
            top = if (top) bars.top else v.paddingTop,
            bottom = if (bottom) bars.bottom else v.paddingBottom
        )
        insets
    }
}

/** Applies bottom inset as margin (for floating bottom views). */
fun View.applyBottomInsetAsMargin() {
    ViewCompat.setOnApplyWindowInsetsListener(this) { v, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        v.updateLayoutParams<ViewGroup.MarginLayoutParams> { bottomMargin = bars.bottom }
        insets
    }
}

/** Animates a count-up from 0 to [target] over [durationMs], calling [onUpdate] each frame. */
suspend fun countUp(target: Long, durationMs: Long, onUpdate: (Long) -> Unit) {
    val steps = 30
    val stepDelay = durationMs / steps
    val stepAmount = target / steps
    var current = 0L
    repeat(steps) { i ->
        current = if (i == steps - 1) target else current + stepAmount
        onUpdate(current)
        delay(stepDelay)
    }
}
