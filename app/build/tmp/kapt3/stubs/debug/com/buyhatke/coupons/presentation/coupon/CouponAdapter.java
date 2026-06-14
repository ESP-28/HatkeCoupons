package com.buyhatke.coupons.presentation.coupon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.databinding.ItemCouponProgressBinding;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.model.CouponState;
import com.buyhatke.coupons.util.Constants;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u000e\u000fB\u0005\u00a2\u0006\u0002\u0010\u0004J\u001c\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/buyhatke/coupons/domain/model/Coupon;", "Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter$CouponViewHolder;", "()V", "onBindViewHolder", "", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "Companion", "CouponViewHolder", "app_debug"})
public final class CouponAdapter extends androidx.recyclerview.widget.ListAdapter<com.buyhatke.coupons.domain.model.Coupon, com.buyhatke.coupons.presentation.coupon.CouponAdapter.CouponViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private static final androidx.recyclerview.widget.DiffUtil.ItemCallback<com.buyhatke.coupons.domain.model.Coupon> DIFF = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.coupon.CouponAdapter.Companion Companion = null;
    
    public CouponAdapter() {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.buyhatke.coupons.presentation.coupon.CouponAdapter.CouponViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.buyhatke.coupons.presentation.coupon.CouponAdapter.CouponViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter$Companion;", "", "()V", "DIFF", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/buyhatke/coupons/domain/model/Coupon;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter$CouponViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/buyhatke/coupons/databinding/ItemCouponProgressBinding;", "(Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter;Lcom/buyhatke/coupons/databinding/ItemCouponProgressBinding;)V", "bind", "", "coupon", "Lcom/buyhatke/coupons/domain/model/Coupon;", "position", "", "app_debug"})
    public final class CouponViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.buyhatke.coupons.databinding.ItemCouponProgressBinding b = null;
        
        public CouponViewHolder(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.databinding.ItemCouponProgressBinding b) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.domain.model.Coupon coupon, int position) {
        }
    }
}