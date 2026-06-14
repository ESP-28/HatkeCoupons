package com.buyhatke.coupons.presentation.overlay;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.PixelFormat;
import android.util.Log;
import android.view.Gravity;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleService;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.presentation.home.HomeActivity;
import com.buyhatke.coupons.util.Constants;

/**
 * Foreground service that manages the floating bubble overlay.
 * Uses LifecycleService so coroutine scopes can be lifecycle-aware.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\b\u0010\u0018\u001a\u00020\u0012H\u0002J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\"\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\b\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\u0012H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/FloatingBubbleService;", "Landroidx/lifecycle/LifecycleService;", "()V", "bubbleView", "Lcom/buyhatke/coupons/presentation/overlay/BubbleView;", "commandReceiver", "Landroid/content/BroadcastReceiver;", "dismissZoneView", "Lcom/buyhatke/coupons/presentation/overlay/DismissZoneView;", "isDragReleased", "", "localBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "windowManager", "Landroid/view/WindowManager;", "buildNotification", "Landroid/app/Notification;", "createNotificationChannel", "", "getScreenSize", "Lkotlin/Pair;", "", "hideBubble", "hideDismissZone", "notifyBubbleTapped", "onCreate", "onDestroy", "onStartCommand", "intent", "Landroid/content/Intent;", "flags", "startId", "showBubble", "showDismissZone", "Companion", "app_debug"})
public final class FloatingBubbleService extends androidx.lifecycle.LifecycleService {
    private android.view.WindowManager windowManager;
    @org.jetbrains.annotations.Nullable()
    private com.buyhatke.coupons.presentation.overlay.BubbleView bubbleView;
    @org.jetbrains.annotations.Nullable()
    private com.buyhatke.coupons.presentation.overlay.DismissZoneView dismissZoneView;
    private androidx.localbroadcastmanager.content.LocalBroadcastManager localBroadcastManager;
    @org.jetbrains.annotations.NotNull()
    private final android.content.BroadcastReceiver commandReceiver = null;
    private boolean isDragReleased = false;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "FloatingBubbleService";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.overlay.FloatingBubbleService.Companion Companion = null;
    
    public FloatingBubbleService() {
        super();
    }
    
    @java.lang.Override()
    public void onCreate() {
    }
    
    @java.lang.Override()
    public int onStartCommand(@org.jetbrains.annotations.Nullable()
    android.content.Intent intent, int flags, int startId) {
        return 0;
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    private final void showBubble() {
    }
    
    private final void hideBubble() {
    }
    
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> getScreenSize() {
        return null;
    }
    
    private final void showDismissZone() {
    }
    
    private final void hideDismissZone() {
    }
    
    private final void notifyBubbleTapped() {
    }
    
    private final android.app.Notification buildNotification() {
        return null;
    }
    
    private final void createNotificationChannel() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/FloatingBubbleService$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}