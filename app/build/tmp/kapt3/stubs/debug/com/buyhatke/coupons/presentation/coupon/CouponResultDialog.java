package com.buyhatke.coupons.presentation.coupon;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.databinding.DialogCouponResultBinding;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.model.CouponState;
import com.buyhatke.coupons.util.Constants;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import dagger.hilt.android.AndroidEntryPoint;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005\u00a2\u0006\u0002\u0010\u0002J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u001bH\u0002J \u0010\u001c\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u001bH\u0002J\u0012\u0010\u001d\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponResultDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "_binding", "Lcom/buyhatke/coupons/databinding/DialogCouponResultBinding;", "binding", "getBinding", "()Lcom/buyhatke/coupons/databinding/DialogCouponResultBinding;", "resultAdapter", "Lcom/buyhatke/coupons/presentation/coupon/ResultCouponAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onViewCreated", "view", "setupButtons", "bestCoupon", "Lcom/buyhatke/coupons/domain/model/Coupon;", "setupRecyclerView", "successCoupons", "", "setupResultDisplay", "startCelebration", "Companion", "app_debug"})
public final class CouponResultDialog extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    @org.jetbrains.annotations.Nullable()
    private com.buyhatke.coupons.databinding.DialogCouponResultBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.presentation.coupon.ResultCouponAdapter resultAdapter = null;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "CouponResultDialog";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ARG_COUPONS = "arg_coupons";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ARG_BEST_COUPON = "arg_best_coupon";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.coupon.CouponResultDialog.Companion Companion = null;
    
    public CouponResultDialog() {
        super();
    }
    
    private final com.buyhatke.coupons.databinding.DialogCouponResultBinding getBinding() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public android.view.View onCreateView(@org.jetbrains.annotations.NotNull()
    android.view.LayoutInflater inflater, @org.jetbrains.annotations.Nullable()
    android.view.ViewGroup container, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
        return null;
    }
    
    @java.lang.Override()
    public void onViewCreated(@org.jetbrains.annotations.NotNull()
    android.view.View view, @org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupResultDisplay(com.buyhatke.coupons.domain.model.Coupon bestCoupon, java.util.List<com.buyhatke.coupons.domain.model.Coupon> successCoupons) {
    }
    
    private final void setupRecyclerView(java.util.List<com.buyhatke.coupons.domain.model.Coupon> successCoupons) {
    }
    
    private final void setupButtons(com.buyhatke.coupons.domain.model.Coupon bestCoupon) {
    }
    
    private final void startCelebration(com.buyhatke.coupons.domain.model.Coupon bestCoupon) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0007\u001a\u00020\b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponResultDialog$Companion;", "", "()V", "ARG_BEST_COUPON", "", "ARG_COUPONS", "TAG", "newInstance", "Lcom/buyhatke/coupons/presentation/coupon/CouponResultDialog;", "coupons", "Ljava/util/ArrayList;", "Lcom/buyhatke/coupons/domain/model/Coupon;", "Lkotlin/collections/ArrayList;", "bestCoupon", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.presentation.coupon.CouponResultDialog newInstance(@org.jetbrains.annotations.NotNull()
        java.util.ArrayList<com.buyhatke.coupons.domain.model.Coupon> coupons, @org.jetbrains.annotations.Nullable()
        com.buyhatke.coupons.domain.model.Coupon bestCoupon) {
            return null;
        }
    }
}