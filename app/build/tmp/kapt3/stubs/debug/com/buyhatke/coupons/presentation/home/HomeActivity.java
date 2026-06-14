package com.buyhatke.coupons.presentation.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.buyhatke.coupons.R;
import com.buyhatke.coupons.databinding.ActivityHomeBinding;
import com.buyhatke.coupons.databinding.ItemSiteCardBinding;
import com.buyhatke.coupons.presentation.browser.BrowserActivity;
import com.buyhatke.coupons.presentation.common.BaseActivity;
import com.buyhatke.coupons.util.Constants;
import com.buyhatke.coupons.util.SiteDetector;
import dagger.hilt.android.AndroidEntryPoint;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0014B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0014J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0015"}, d2 = {"Lcom/buyhatke/coupons/presentation/home/HomeActivity;", "Lcom/buyhatke/coupons/presentation/common/BaseActivity;", "()V", "binding", "Lcom/buyhatke/coupons/databinding/ActivityHomeBinding;", "viewModel", "Lcom/buyhatke/coupons/presentation/home/HomeViewModel;", "getViewModel", "()Lcom/buyhatke/coupons/presentation/home/HomeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "animateEntrance", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openBrowser", "site", "Lcom/buyhatke/coupons/util/SiteDetector$Site;", "setupRecyclerView", "SiteAdapter", "app_debug"})
public final class HomeActivity extends com.buyhatke.coupons.presentation.common.BaseActivity {
    private com.buyhatke.coupons.databinding.ActivityHomeBinding binding;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.Lazy viewModel$delegate = null;
    
    public HomeActivity() {
        super();
    }
    
    private final com.buyhatke.coupons.presentation.home.HomeViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void openBrowser(com.buyhatke.coupons.util.SiteDetector.Site site) {
    }
    
    private final void animateEntrance() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0015B\'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J \u0010\u000e\u001a\u00020\n2\u000e\u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0010\u001a\u00020\rH\u0016J \u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\rH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2 = {"Lcom/buyhatke/coupons/presentation/home/HomeActivity$SiteAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/buyhatke/coupons/presentation/home/HomeActivity$SiteAdapter$SiteViewHolder;", "Lcom/buyhatke/coupons/presentation/home/HomeActivity;", "items", "", "Lcom/buyhatke/coupons/presentation/home/HomeViewModel$SiteItem;", "onClick", "Lkotlin/Function1;", "Lcom/buyhatke/coupons/util/SiteDetector$Site;", "", "(Lcom/buyhatke/coupons/presentation/home/HomeActivity;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "SiteViewHolder", "app_debug"})
    final class SiteAdapter extends androidx.recyclerview.widget.RecyclerView.Adapter<com.buyhatke.coupons.presentation.home.HomeActivity.SiteAdapter.SiteViewHolder> {
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem> items = null;
        @org.jetbrains.annotations.NotNull()
        private final kotlin.jvm.functions.Function1<com.buyhatke.coupons.util.SiteDetector.Site, kotlin.Unit> onClick = null;
        
        public SiteAdapter(@org.jetbrains.annotations.NotNull()
        java.util.List<com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem> items, @org.jetbrains.annotations.NotNull()
        kotlin.jvm.functions.Function1<? super com.buyhatke.coupons.util.SiteDetector.Site, kotlin.Unit> onClick) {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.buyhatke.coupons.presentation.home.HomeActivity.SiteAdapter.SiteViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
        android.view.ViewGroup parent, int viewType) {
            return null;
        }
        
        @java.lang.Override()
        public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.presentation.home.HomeActivity.SiteAdapter.SiteViewHolder holder, int position) {
        }
        
        @java.lang.Override()
        public int getItemCount() {
            return 0;
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/buyhatke/coupons/presentation/home/HomeActivity$SiteAdapter$SiteViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "b", "Lcom/buyhatke/coupons/databinding/ItemSiteCardBinding;", "(Lcom/buyhatke/coupons/presentation/home/HomeActivity$SiteAdapter;Lcom/buyhatke/coupons/databinding/ItemSiteCardBinding;)V", "bind", "", "item", "Lcom/buyhatke/coupons/presentation/home/HomeViewModel$SiteItem;", "app_debug"})
        public final class SiteViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
            @org.jetbrains.annotations.NotNull()
            private final com.buyhatke.coupons.databinding.ItemSiteCardBinding b = null;
            
            public SiteViewHolder(@org.jetbrains.annotations.NotNull()
            com.buyhatke.coupons.databinding.ItemSiteCardBinding b) {
                super(null);
            }
            
            public final void bind(@org.jetbrains.annotations.NotNull()
            com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem item) {
            }
        }
    }
}