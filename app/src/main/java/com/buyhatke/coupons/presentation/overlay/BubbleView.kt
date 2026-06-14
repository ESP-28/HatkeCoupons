package com.buyhatke.coupons.presentation.overlay

import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Rect
import android.os.Build
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.ImageView.ScaleType
import androidx.dynamicanimation.animation.FloatPropertyCompat
import androidx.dynamicanimation.animation.SpringAnimation
import androidx.dynamicanimation.animation.SpringForce
import com.buyhatke.coupons.R
import com.buyhatke.coupons.util.Constants

/**
 * Circular floating bubble that can be dragged around the screen.
 * Uses spring-physics for snapping to screen edges and a pulsing glow animation.
 */
class BubbleView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : androidx.appcompat.widget.AppCompatImageView(context, attrs, defStyleAttr) {

    var onTap: (() -> Unit)? = null
    var onDragStart: (() -> Unit)? = null
    var onDragEnd: (() -> Unit)? = null
    var onPositionChanged: ((Int, Int) -> Unit)? = null

    private var wlp: WindowManager.LayoutParams? = null
    private var wm: WindowManager? = null

    private var initialX = 0
    private var initialY = 0
    private var touchStartX = 0f
    private var touchStartY = 0f
    private var isDragging = false

    private var springX: SpringAnimation? = null
    private var springY: SpringAnimation? = null
    private var pulseAnimator: ValueAnimator? = null

    fun attach(windowManager: WindowManager, lp: WindowManager.LayoutParams) {
        wm = windowManager
        wlp = lp
        setBackgroundResource(R.drawable.bg_bubble)
        setImageResource(R.drawable.ic_shopping_bag)
        scaleType = ScaleType.CENTER_INSIDE
        val pad = (12 * resources.displayMetrics.density).toInt()
        setPadding(pad, pad, pad, pad)
        startPulseAnimation()
        // Exclude the bubble area from Android 10+ system back/home gesture zones.
        // Without this, dragging the bubble from the screen edge is intercepted by
        // the OS as a back gesture, which finishes the underlying BrowserActivity.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            post {
                systemGestureExclusionRects = listOf(Rect(0, 0, width, height))
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val lp = wlp ?: return false
        val windowManager = wm ?: return false

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                initialX = lp.x
                initialY = lp.y
                touchStartX = event.rawX
                touchStartY = event.rawY
                isDragging = false
                cancelSpringAnimations()
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = event.rawX - touchStartX
                val dy = event.rawY - touchStartY
                if (!isDragging && (Math.abs(dx) > 8 || Math.abs(dy) > 8)) {
                    isDragging = true
                    onDragStart?.invoke()
                    stopPulseAnimation()
                }
                if (isDragging) {
                    lp.x = (initialX + dx).toInt()
                    lp.y = (initialY + dy).toInt()
                    runCatching { windowManager.updateViewLayout(this, lp) }
                    onPositionChanged?.invoke(lp.x, lp.y)
                }
            }
            MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                if (isDragging) {
                    snapToEdge()
                    onDragEnd?.invoke()
                } else {
                    onTap?.invoke()
                }
                isDragging = false
            }
        }
        return true
    }

    private fun snapToEdge() {
        val lp = wlp ?: return
        val windowManager = wm ?: return
        val screenWidth = getScreenWidth(windowManager)
        val midX = screenWidth / 2
        val targetX = if (lp.x + width / 2 < midX) EDGE_MARGIN else screenWidth - width - EDGE_MARGIN
        animateToPosition(targetX.toFloat(), lp.y.toFloat())
    }

    private fun animateToPosition(targetX: Float, targetY: Float) {
        val lp = wlp ?: return
        val windowManager = wm ?: return

        val springForce = SpringForce().apply {
            stiffness = SpringForce.STIFFNESS_MEDIUM
            dampingRatio = SpringForce.DAMPING_RATIO_NO_BOUNCY
        }

        val propX = object : FloatPropertyCompat<BubbleView>("overlayX") {
            override fun getValue(view: BubbleView) = lp.x.toFloat()
            override fun setValue(view: BubbleView, value: Float) {
                lp.x = value.toInt()
                runCatching { windowManager.updateViewLayout(view, lp) }
            }
        }
        val propY = object : FloatPropertyCompat<BubbleView>("overlayY") {
            override fun getValue(view: BubbleView) = lp.y.toFloat()
            override fun setValue(view: BubbleView, value: Float) {
                lp.y = value.toInt()
                runCatching { windowManager.updateViewLayout(view, lp) }
            }
        }

        springX = SpringAnimation(this, propX, targetX).apply { spring = springForce }
        springY = SpringAnimation(this, propY, targetY).apply { spring = springForce }

        springX?.addEndListener { _, _, _, _ -> startPulseAnimation() }
        springX?.start()
        springY?.start()
    }

    fun startPulseAnimation() {
        pulseAnimator?.cancel()
        pulseAnimator = ValueAnimator.ofFloat(1f, 1.15f, 1f).apply {
            duration = Constants.BUBBLE_PULSE_DURATION_MS
            repeatCount = ValueAnimator.INFINITE
            repeatMode = ValueAnimator.RESTART
            addUpdateListener { animator ->
                val scale = animator.animatedValue as Float
                scaleX = scale
                scaleY = scale
            }
        }
        pulseAnimator?.start()
    }

    fun stopPulseAnimation() {
        pulseAnimator?.cancel()
        scaleX = 1f
        scaleY = 1f
    }

    private fun cancelSpringAnimations() {
        springX?.cancel()
        springY?.cancel()
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stopPulseAnimation()
        cancelSpringAnimations()
    }

    private fun getScreenWidth(windowManager: WindowManager): Int {
        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            windowManager.currentWindowMetrics.bounds.width()
        } else {
            @Suppress("DEPRECATION")
            val size = android.graphics.Point()
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay.getSize(size)
            size.x
        }
    }

    companion object {
        private const val EDGE_MARGIN = 16
    }
}
