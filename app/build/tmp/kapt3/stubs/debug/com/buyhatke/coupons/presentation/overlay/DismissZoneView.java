package com.buyhatke.coupons.presentation.overlay;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.buyhatke.coupons.R;

/**
 * Semi-transparent X zone at the bottom of the screen for dismissing the bubble.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0014\u0010\u000e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0003H\u0002\u00a8\u0006\u0011"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/DismissZoneView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "isOverDismissZone", "", "bubbleY", "bubbleHeight", "screenHeight", "dpToPx", "ctx", "Companion", "app_debug"})
public final class DismissZoneView extends android.widget.FrameLayout {
    private static final int DISMISS_ZONE_HEIGHT_DP = 120;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.overlay.DismissZoneView.Companion Companion = null;
    
    @kotlin.jvm.JvmOverloads()
    public DismissZoneView(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super(null);
    }
    
    @kotlin.jvm.JvmOverloads()
    public DismissZoneView(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.util.AttributeSet attrs) {
        super(null);
    }
    
    @kotlin.jvm.JvmOverloads()
    public DismissZoneView(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.Nullable()
    android.util.AttributeSet attrs, int defStyleAttr) {
        super(null);
    }
    
    public final boolean isOverDismissZone(int bubbleY, int bubbleHeight, int screenHeight) {
        return false;
    }
    
    private final int dpToPx(int $this$dpToPx, android.content.Context ctx) {
        return 0;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/buyhatke/coupons/presentation/overlay/DismissZoneView$Companion;", "", "()V", "DISMISS_ZONE_HEIGHT_DP", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}