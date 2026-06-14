package com.buyhatke.coupons.presentation.overlay

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.FrameLayout
import com.buyhatke.coupons.R

/** Semi-transparent X zone at the bottom of the screen for dismissing the bubble. */
class DismissZoneView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : FrameLayout(context, attrs, defStyleAttr) {

    init {
        LayoutInflater.from(context).inflate(R.layout.view_dismiss_zone, this, true)
    }

    fun isOverDismissZone(bubbleY: Int, bubbleHeight: Int, screenHeight: Int): Boolean {
        val bubbleBottom = bubbleY + bubbleHeight
        val dismissTop = screenHeight - DISMISS_ZONE_HEIGHT_DP.dpToPx(context)
        return bubbleBottom > dismissTop
    }

    private fun Int.dpToPx(ctx: Context): Int =
        (this * ctx.resources.displayMetrics.density).toInt()

    companion object {
        private const val DISMISS_ZONE_HEIGHT_DP = 120
    }
}
