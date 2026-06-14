package com.buyhatke.coupons.presentation.home

import androidx.lifecycle.ViewModel
import com.buyhatke.coupons.util.SiteDetector
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {

    val sites: List<SiteItem> = listOf(
        SiteItem(
            site = SiteDetector.Site.JABONG,
            logoResId = com.buyhatke.coupons.R.drawable.ic_jabong,
            descriptionResId = com.buyhatke.coupons.R.string.desc_jabong,
        ),
        SiteItem(
            site = SiteDetector.Site.MYNTRA,
            logoResId = com.buyhatke.coupons.R.drawable.ic_myntra,
            descriptionResId = com.buyhatke.coupons.R.string.desc_myntra,
        ),
    )

    data class SiteItem(
        val site: SiteDetector.Site,
        val logoResId: Int,
        val descriptionResId: Int,
    )
}
