package com.buyhatke.coupons.presentation.home;

import androidx.lifecycle.ViewModel;
import com.buyhatke.coupons.util.SiteDetector;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/buyhatke/coupons/presentation/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "sites", "", "Lcom/buyhatke/coupons/presentation/home/HomeViewModel$SiteItem;", "getSites", "()Ljava/util/List;", "SiteItem", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem> sites = null;
    
    @javax.inject.Inject()
    public HomeViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem> getSites() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J\'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017"}, d2 = {"Lcom/buyhatke/coupons/presentation/home/HomeViewModel$SiteItem;", "", "site", "Lcom/buyhatke/coupons/util/SiteDetector$Site;", "logoResId", "", "descriptionResId", "(Lcom/buyhatke/coupons/util/SiteDetector$Site;II)V", "getDescriptionResId", "()I", "getLogoResId", "getSite", "()Lcom/buyhatke/coupons/util/SiteDetector$Site;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
    public static final class SiteItem {
        @org.jetbrains.annotations.NotNull()
        private final com.buyhatke.coupons.util.SiteDetector.Site site = null;
        private final int logoResId = 0;
        private final int descriptionResId = 0;
        
        public SiteItem(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.util.SiteDetector.Site site, int logoResId, int descriptionResId) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.util.SiteDetector.Site getSite() {
            return null;
        }
        
        public final int getLogoResId() {
            return 0;
        }
        
        public final int getDescriptionResId() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.util.SiteDetector.Site component1() {
            return null;
        }
        
        public final int component2() {
            return 0;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.buyhatke.coupons.presentation.home.HomeViewModel.SiteItem copy(@org.jetbrains.annotations.NotNull()
        com.buyhatke.coupons.util.SiteDetector.Site site, int logoResId, int descriptionResId) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}