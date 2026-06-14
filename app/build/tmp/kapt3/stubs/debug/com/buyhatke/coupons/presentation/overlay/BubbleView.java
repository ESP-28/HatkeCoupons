package com.buyhatke.coupons.presentation.overlay;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.WindowManager;
import android.widget.ImageView.ScaleType;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.util.Constants;

/**
 * Circular floating bubble that can be dragged around the screen.
 * Uses spring-physics for snapping to screen edges and a pulsing glow animation.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ;2\u00020\u0001:\u0001;B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0018\u0010,\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020&2\u0006\u0010.\u001a\u00020&H\u0002J\u0016\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020+2\u0006\u00101\u001a\u00020)J\b\u00102\u001a\u00020\u000fH\u0002J\u0010\u00103\u001a\u00020\u00072\u0006\u00100\u001a\u00020+H\u0002J\b\u00104\u001a\u00020\u000fH\u0014J\u0010\u00105\u001a\u00020\f2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020\u000fH\u0002J\u0006\u00109\u001a\u00020\u000fJ\u0006\u0010:\u001a\u00020\u000fR\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R.\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0018X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\'\u001a\u00020&X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006<"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/BubbleView;", "Landroidx/appcompat/widget/AppCompatImageView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "initialX", "initialY", "isDragging", "", "onDragEnd", "Lkotlin/Function0;", "", "getOnDragEnd", "()Lkotlin/jvm/functions/Function0;", "setOnDragEnd", "(Lkotlin/jvm/functions/Function0;)V", "onDragStart", "getOnDragStart", "setOnDragStart", "onPositionChanged", "Lkotlin/Function2;", "getOnPositionChanged", "()Lkotlin/jvm/functions/Function2;", "setOnPositionChanged", "(Lkotlin/jvm/functions/Function2;)V", "onTap", "getOnTap", "setOnTap", "pulseAnimator", "Landroid/animation/ValueAnimator;", "springX", "Landroidx/dynamicanimation/animation/SpringAnimation;", "springY", "touchStartX", "", "touchStartY", "wlp", "Landroid/view/WindowManager$LayoutParams;", "wm", "Landroid/view/WindowManager;", "animateToPosition", "targetX", "targetY", "attach", "windowManager", "lp", "cancelSpringAnimations", "getScreenWidth", "onDetachedFromWindow", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "snapToEdge", "startPulseAnimation", "stopPulseAnimation", "Companion", "app_debug"})
public final class BubbleView extends androidx.appcompat.widget.AppCompatImageView {
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<kotlin.Unit> onTap;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDragStart;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDragEnd;
    @org.jetbrains.annotations.Nullable()
    private kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> onPositionChanged;
    @org.jetbrains.annotations.Nullable()
    private android.view.WindowManager.LayoutParams wlp;
    @org.jetbrains.annotations.Nullable()
    private android.view.WindowManager wm;
    private int initialX = 0;
    private int initialY = 0;
    private float touchStartX = 0.0F;
    private float touchStartY = 0.0F;
    private boolean isDragging = false;
    @org.jetbrains.annotations.Nullable()
    private androidx.dynamicanimation.animation.SpringAnimation springX;
    @org.jetbrains.annotations.Nullable()
    private androidx.dynamicanimation.animation.SpringAnimation springY;
    @org.jetbrains.annotations.Nullable()
    private android.animation.ValueAnimator pulseAnimator;
    private static final int EDGE_MARGIN = 16;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.overlay.BubbleView.Companion Companion = null;
    
    @kotlin.jvm.JvmOverloads()
    public BubbleView(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @kotlin.jvm.JvmOverloads()
    public BubbleView(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.util.AttributeSet attrs) {
        super(null);
    }
    
    @kotlin.jvm.JvmOverloads()
    public BubbleView(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.util.AttributeSet attrs, int defStyleAttr) {
        super(null);
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnTap() {
        return null;
    }
    
    public final void setOnTap(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnDragStart() {
        return null;
    }
    
    public final void setOnDragStart(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnDragEnd() {
        return null;
    }
    
    public final void setOnDragEnd(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function0<kotlin.Unit> p0) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, kotlin.Unit> getOnPositionChanged() {
        return null;
    }
    
    public final void setOnPositionChanged(@org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> p0) {
    }
    
    public final void attach(@org.jetbrains.annotations.NotNull()
    android.view.WindowManager windowManager, @org.jetbrains.annotations.NotNull()
    android.view.WindowManager.LayoutParams lp) {
    }
    
    @java.lang.Override()
    public boolean onTouchEvent(@org.jetbrains.annotations.NotNull()
    android.view.MotionEvent event) {
        return false;
    }
    
    private final void snapToEdge() {
    }
    
    private final void animateToPosition(float targetX, float targetY) {
    }
    
    public final void startPulseAnimation() {
    }
    
    public final void stopPulseAnimation() {
    }
    
    private final void cancelSpringAnimations() {
    }
    
    @java.lang.Override()
    protected void onDetachedFromWindow() {
    }
    
    private final int getScreenWidth(android.view.WindowManager windowManager) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/BubbleView$Companion;", "", "()V", "EDGE_MARGIN", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}