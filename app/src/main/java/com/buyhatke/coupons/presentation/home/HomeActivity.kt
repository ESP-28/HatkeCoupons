package com.buyhatke.coupons.presentation.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.activity.viewModels
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.buyhatke.coupons.R
import com.buyhatke.coupons.databinding.ActivityHomeBinding
import com.buyhatke.coupons.databinding.ItemSiteCardBinding
import com.buyhatke.coupons.presentation.browser.BrowserActivity
import com.buyhatke.coupons.presentation.common.BaseActivity
import com.buyhatke.coupons.util.Constants
import com.buyhatke.coupons.util.SiteDetector
import com.buyhatke.coupons.util.applySystemBarInsets
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeActivity : BaseActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.root.applySystemBarInsets(top = true, bottom = true)
        setupRecyclerView()
        animateEntrance()
    }

    private fun setupRecyclerView() {
        binding.rvSites.apply {
            layoutManager = LinearLayoutManager(this@HomeActivity)
            adapter = SiteAdapter(viewModel.sites) { site ->
                openBrowser(site)
            }
        }
    }

    private fun openBrowser(site: SiteDetector.Site) {
        val url = when (site) {
            SiteDetector.Site.JABONG -> Constants.URL_JABONG
            SiteDetector.Site.MYNTRA -> Constants.URL_MYNTRA
            else -> return
        }
        val intent = Intent(this, BrowserActivity::class.java).apply {
            putExtra(BrowserActivity.EXTRA_URL, url)
            putExtra(BrowserActivity.EXTRA_SITE_POS, site.pos)
        }
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun animateEntrance() {
        val slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade_in)
        binding.tvTagline.startAnimation(slideUp)
        binding.ivLogo.alpha = 0f
        binding.ivLogo.animate().alpha(1f).setDuration(600).setStartDelay(100).start()
    }

    // ── Inner adapter ─────────────────────────────────────────────────────────

    private inner class SiteAdapter(
        private val items: List<HomeViewModel.SiteItem>,
        private val onClick: (SiteDetector.Site) -> Unit,
    ) : RecyclerView.Adapter<SiteAdapter.SiteViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SiteViewHolder {
            val binding = ItemSiteCardBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            return SiteViewHolder(binding)
        }

        override fun onBindViewHolder(holder: SiteViewHolder, position: Int) =
            holder.bind(items[position])

        override fun getItemCount() = items.size

        inner class SiteViewHolder(private val b: ItemSiteCardBinding) :
            RecyclerView.ViewHolder(b.root) {

            fun bind(item: HomeViewModel.SiteItem) {
                b.ivSiteLogo.setImageResource(item.logoResId)
                b.tvSiteName.setText(item.site.displayName)
                b.tvSiteDesc.setText(item.descriptionResId)
                b.ivSiteLogo.contentDescription = getString(
                    when (item.site) {
                        SiteDetector.Site.JABONG -> R.string.cd_jabong_logo
                        SiteDetector.Site.MYNTRA -> R.string.cd_myntra_logo
                        else -> R.string.cd_app_logo
                    }
                )
                b.root.setOnClickListener { onClick(item.site) }
                b.root.setOnTouchListener { v, event ->
                    when (event.action) {
                        android.view.MotionEvent.ACTION_DOWN ->
                            v.animate().scaleX(0.95f).scaleY(0.95f).setDuration(100).start()
                        android.view.MotionEvent.ACTION_UP,
                        android.view.MotionEvent.ACTION_CANCEL ->
                            v.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                    }
                    false
                }
            }
        }
    }
}
