package com.buyhatke.coupons.presentation.coupon;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.databinding.BottomSheetCouponProgressBinding;
import com.buyhatke.coupons.domain.model.Coupon;
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import dagger.hilt.android.AndroidEntryPoint;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0002\'(B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J$\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0013H\u0016J\b\u0010 \u001a\u00020\u0013H\u0016J\u001a\u0010!\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0016\u0010#\u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006)"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "_binding", "Lcom/buyhatke/coupons/databinding/BottomSheetCouponProgressBinding;", "adapter", "Lcom/buyhatke/coupons/presentation/coupon/CouponAdapter;", "binding", "getBinding", "()Lcom/buyhatke/coupons/databinding/BottomSheetCouponProgressBinding;", "callback", "Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet$Callback;", "viewModel", "Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel;", "getViewModel", "()Lcom/buyhatke/coupons/presentation/coupon/CouponViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "observeViewModel", "", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onDetach", "onViewCreated", "view", "startApplyingCoupons", "coupons", "", "Lcom/buyhatke/coupons/domain/model/Coupon;", "Callback", "Companion", "app_debug"})
public final class CouponProgressBottomSheet extends com.google.android.material.bottomsheet.BottomSheetDialogFragment {
    @org.jetbrains.annotations.Nullable()
    private com.buyhatke.coupons.databinding.BottomSheetCouponProgressBinding _binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.NotNull()
    private final com.buyhatke.coupons.presentation.coupon.CouponAdapter adapter = null;
    @org.jetbrains.annotations.Nullable()
    private com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet.Callback callback;
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String TAG = "CouponProgressBottomSheet";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String ARG_COUPONS = "arg_coupons";
    @org.jetbrains.annotations.NotNull()
    public static final com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet.Companion Companion = null;
    
    public CouponProgressBottomSheet() {
        super();
    }
    
    private final com.buyhatke.coupons.databinding.BottomSheetCouponProgressBinding getBinding() {
        return null;
    }
    
    private final com.buyhatke.coupons.presentation.coupon.CouponViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    public void onAttach(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    @java.lang.Override()
    public void onDetach() {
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
    
    private final void observeViewModel() {
    }
    
    private final void startApplyingCoupons(java.util.List<com.buyhatke.coupons.domain.model.Coupon> coupons) {
    }
    
    @java.lang.Override()
    public void onDestroyView() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet$Callback;", "", "onApplyCoupon", "", "coupon", "Lcom/buyhatke/coupons/domain/model/Coupon;", "app_debug"})
    public static abstract interface Callback {
        
        public abstract void onApplyCoupon(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.domain.model.Coupon coupon);
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet$Companion;", "", "()V", "ARG_COUPONS", "", "TAG", "newInstance", "Lcom/buyhatke/coupons/presentation/coupon/CouponProgressBottomSheet;", "coupons", "Ljava/util/ArrayList;", "Lcom/buyhatke/coupons/domain/model/Coupon;", "Lkotlin/collections/ArrayList;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.presentation.coupon.CouponProgressBottomSheet newInstance(@org.jetbrains.annotations.NotNull()
        java.util.ArrayList<com.buyhatke.coupons.domain.model.Coupon> coupons) {
            return null;
        }
    }
}