package com.buyhatke.coupons.presentation.overlay

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.PixelFormat
import android.util.Log
import android.view.Gravity
import android.view.WindowManager
import androidx.core.app.NotificationCompat
import androidx.lifecycle.LifecycleService
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import com.buyhatke.coupons.R
import com.buyhatke.coupons.presentation.home.HomeActivity
import com.buyhatke.coupons.util.Constants

/**
 * Foreground service that manages the floating bubble overlay.
 * Uses LifecycleService so coroutine scopes can be lifecycle-aware.
 */
class FloatingBubbleService : LifecycleService() {

    private lateinit var windowManager: WindowManager
    private var bubbleView: BubbleView? = null
    private var dismissZoneView: DismissZoneView? = null
    private lateinit var localBroadcastManager: LocalBroadcastManager

    private val commandReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            when (intent.action) {
                Constants.ACTION_SHOW_BUBBLE -> showBubble()
                Constants.ACTION_HIDE_BUBBLE -> hideBubble()
            }
        }
    }

    // ── Lifecycle ──────────────────────────────────────────────────────────────

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        localBroadcastManager = LocalBroadcastManager.getInstance(this)
        localBroadcastManager.registerReceiver(
            commandReceiver,
            IntentFilter().apply {
                addAction(Constants.ACTION_SHOW_BUBBLE)
                addAction(Constants.ACTION_HIDE_BUBBLE)
            }
        )
        startForeground(Constants.NOTIFICATION_ID_BUBBLE, buildNotification())
        Log.d(TAG, "Service created")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        super.onStartCommand(intent, flags, startId)
        // Show bubble immediately when service is started — do not rely on a broadcast
        // that may arrive before onCreate() has registered the receiver.
        showBubble()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        localBroadcastManager.unregisterReceiver(commandReceiver)
        hideBubble()
        Log.d(TAG, "Service destroyed")
    }

    // ── Bubble management ─────────────────────────────────────────────────────

    private fun showBubble() {
        if (bubbleView != null) return
        val screenSize = getScreenSize()
        val bubbleSize = (56 * resources.displayMetrics.density).toInt()

        val lp = WindowManager.LayoutParams(
            bubbleSize,
            bubbleSize,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = screenSize.first - bubbleSize - 32
            y = screenSize.second / 3
        }

        val bubble = BubbleView(applicationContext).apply {
            contentDescription = getString(R.string.cd_floating_bubble)
            attach(windowManager, lp)
            onTap = { notifyBubbleTapped() }
            onDragStart = { showDismissZone() }
            onDragEnd = { hideDismissZone() }
            onPositionChanged = { _, y ->
                val screenH = screenSize.second
                val isOverDismiss = dismissZoneView?.isOverDismissZone(y, bubbleSize, screenH) == true
                alpha = if (isOverDismiss) 0.5f else 1f
            }
        }

        bubbleView = bubble
        runCatching { windowManager.addView(bubble, lp) }
            .onFailure { Log.e(TAG, "Failed to add bubble view", it) }
    }

    private var isDragReleased = false

    private fun hideBubble() {
        bubbleView?.let { view ->
            runCatching { windowManager.removeView(view) }
            bubbleView = null
        }
        hideDismissZone()
    }

    private fun getScreenSize(): Pair<Int, Int> {
        return if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            val bounds = windowManager.currentWindowMetrics.bounds
            Pair(bounds.width(), bounds.height())
        } else {
            @Suppress("DEPRECATION")
            val size = android.graphics.Point()
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay.getSize(size)
            Pair(size.x, size.y)
        }
    }

    private fun showDismissZone() {
        if (dismissZoneView != null) return
        val zoneHeight = (120 * resources.displayMetrics.density).toInt()

        val lp = WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            zoneHeight,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL
        }

        val zone = DismissZoneView(applicationContext).apply {
            contentDescription = getString(R.string.cd_dismiss_bubble)
        }
        dismissZoneView = zone
        runCatching { windowManager.addView(zone, lp) }
            .onFailure { Log.w(TAG, "Failed to add dismiss zone", it) }
    }

    private fun hideDismissZone() {
        dismissZoneView?.let { view ->
            runCatching { windowManager.removeView(view) }
            dismissZoneView = null
        }
    }

    private fun notifyBubbleTapped() {
        Log.d(TAG, "Bubble tapped — notifying BrowserActivity")
        localBroadcastManager.sendBroadcast(Intent(Constants.ACTION_BUBBLE_TAPPED))
    }

    // ── Notification ──────────────────────────────────────────────────────────

    private fun buildNotification(): Notification {
        createNotificationChannel()
        val contentIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, HomeActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        return NotificationCompat.Builder(this, Constants.NOTIFICATION_CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_app_logo)
            .setContentTitle(getString(R.string.notification_bubble_title))
            .setContentText(getString(R.string.notification_bubble_text))
            .setContentIntent(contentIntent)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setOngoing(true)
            .setSilent(true)
            .build()
    }

    private fun createNotificationChannel() {
        val channel = NotificationChannel(
            Constants.NOTIFICATION_CHANNEL_ID,
            getString(R.string.notification_channel_name),
            NotificationManager.IMPORTANCE_LOW
        ).apply {
            description = getString(R.string.notification_channel_desc)
            setShowBadge(false)
        }
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.createNotificationChannel(channel)
    }

    companion object {
        private const val TAG = "FloatingBubbleService"
    }
}
