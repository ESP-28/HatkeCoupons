package com.buyhatke.coupons.util;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.os.VibratorManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.StringRes;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006H\u0086@\u00a2\u0006\u0002\u0010\u0007\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\t\u001a\u001e\u0010\n\u001a\u00020\u0001*\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\t\u001a\n\u0010\u000f\u001a\u00020\u0001*\u00020\t\u001a\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0012\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\t\u001a\u001e\u0010\u0014\u001a\u00020\u0001*\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u001a\u001c\u0010\u0014\u001a\u00020\u0001*\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00122\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u001a\n\u0010\u001a\u001a\u00020\u0012*\u00020\u001b\u001a\n\u0010\u001c\u001a\u00020\u0001*\u00020\u0015\u00a8\u0006\u001d"}, d2 = {"countUp", "", "target", "", "durationMs", "onUpdate", "Lkotlin/Function1;", "(JJLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyBottomInsetAsMargin", "Landroid/view/View;", "applySystemBarInsets", "top", "", "bottom", "hide", "invisible", "parseDiscount", "", "", "show", "showToast", "Landroid/content/Context;", "messageRes", "", "duration", "message", "toRupeeString", "", "triggerHapticConfirm", "app_debug"})
public final class ExtensionsKt {
    
    public static final void show(@org.jetbrains.annotations.NotNull()
    android.view.View $this$show) {
    }
    
    public static final void hide(@org.jetbrains.annotations.NotNull()
    android.view.View $this$hide) {
    }
    
    public static final void invisible(@org.jetbrains.annotations.NotNull()
    android.view.View $this$invisible) {
    }
    
    public static final void showToast(@org.jetbrains.annotations.NotNull()
    android.content.Context $this$showToast, @androidx.annotation.StringRes()
    int messageRes, int duration) {
    }
    
    public static final void showToast(@org.jetbrains.annotations.NotNull()
    android.content.Context $this$showToast, @org.jetbrains.annotations.NotNull()
    java.lang.String message, int duration) {
    }
    
    /**
     * Formats a number as Indian rupee string, e.g. 1200 → "₹1,200"
     */
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String toRupeeString(@org.jetbrains.annotations.NotNull()
    java.lang.Number $this$toRupeeString) {
        return null;
    }
    
    /**
     * Parses a discount string that may contain "₹", "%", or just numbers. Returns 0 if unparseable.
     */
    public static final double parseDiscount(@org.jetbrains.annotations.NotNull()
    java.lang.String $this$parseDiscount) {
        return 0.0;
    }
    
    /**
     * Triggers a confirm-style haptic feedback.
     */
    public static final void triggerHapticConfirm(@org.jetbrains.annotations.NotNull()
    android.content.Context $this$triggerHapticConfirm) {
    }
    
    /**
     * Applies window insets as padding so content doesn't hide behind system bars.
     */
    public static final void applySystemBarInsets(@org.jetbrains.annotations.NotNull()
    android.view.View $this$applySystemBarInsets, boolean top, boolean bottom) {
    }
    
    /**
     * Applies bottom inset as margin (for floating bottom views).
     */
    public static final void applyBottomInsetAsMargin(@org.jetbrains.annotations.NotNull()
    android.view.View $this$applyBottomInsetAsMargin) {
    }
    
    /**
     * Animates a count-up from 0 to [target] over [durationMs], calling [onUpdate] each frame.
     */
    @org.jetbrains.annotations.Nullable()
    public static final java.lang.Object countUp(long target, long durationMs, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> onUpdate, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}