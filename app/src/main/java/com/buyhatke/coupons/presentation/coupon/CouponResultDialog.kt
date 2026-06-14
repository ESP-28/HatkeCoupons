package com.buyhatke.coupons.presentation.coupon

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.buyhatke.coupons.R
import com.buyhatke.coupons.databinding.DialogCouponResultBinding
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import com.buyhatke.coupons.util.Constants
import com.buyhatke.coupons.util.countUp
import com.buyhatke.coupons.util.showToast
import com.buyhatke.coupons.util.toRupeeString
import com.buyhatke.coupons.util.triggerHapticConfirm
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CouponResultDialog : BottomSheetDialogFragment() {

    private var _binding: DialogCouponResultBinding? = null
    private val binding get() = _binding!!

    private val resultAdapter = ResultCouponAdapter()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = DialogCouponResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val allCoupons = requireArguments().getParcelableArrayList<Coupon>(ARG_COUPONS) ?: emptyList<Coupon>()
        val bestCoupon = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            requireArguments().getParcelable(ARG_BEST_COUPON, Coupon::class.java)
        } else {
            @Suppress("DEPRECATION")
            requireArguments().getParcelable(ARG_BEST_COUPON)
        }

        val successCoupons = allCoupons.filter { it.state == CouponState.SUCCESS }
            .sortedByDescending { it.appliedDiscount }

        setupResultDisplay(bestCoupon, successCoupons)
        setupRecyclerView(successCoupons)
        setupButtons(bestCoupon)
        startCelebration(bestCoupon)
    }

    private fun setupResultDisplay(bestCoupon: Coupon?, successCoupons: List<Coupon>) {
        if (bestCoupon != null) {
            binding.tvNoSavings.visibility = View.GONE
            binding.groupSavings.visibility = View.VISIBLE
            binding.tvCouponCode.text = bestCoupon.code
            binding.tvResultSubtitle.setText(R.string.result_subtitle)

            val savings = bestCoupon.appliedDiscount.toLong()
            lifecycleScope.launch {
                countUp(savings, com.buyhatke.coupons.util.Constants.RESULT_COUNT_UP_DURATION_MS) { current ->
                    binding.tvSavingsAmount.text = getString(
                        R.string.result_title, current.toRupeeString()
                    )
                }
            }
        } else {
            binding.groupSavings.visibility = View.GONE
            binding.tvNoSavings.visibility = View.VISIBLE
            binding.lottieConfetti.visibility = View.GONE
        }
    }

    private fun setupRecyclerView(successCoupons: List<Coupon>) {
        if (successCoupons.isEmpty()) {
            binding.tvAllCouponsHeader.visibility = View.GONE
            binding.rvResultCoupons.visibility = View.GONE
        } else {
            binding.rvResultCoupons.apply {
                layoutManager = LinearLayoutManager(requireContext())
                adapter = resultAdapter
                isNestedScrollingEnabled = false
            }
            resultAdapter.submitList(successCoupons)
        }
    }

    private fun setupButtons(bestCoupon: Coupon?) {
        binding.btnContinueShopping.setOnClickListener { dismiss() }

        binding.btnCopyCoupon.setOnClickListener {
            bestCoupon?.let { coupon ->
                val clipboard = requireContext()
                    .getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("coupon", coupon.code))
                requireContext().showToast(getString(R.string.result_code_copied))
            }
        }

        binding.btnShareSavings.setOnClickListener {
            bestCoupon?.let { coupon ->
                val site = com.buyhatke.coupons.util.SiteDetector
                    .siteForPos(coupon.category.toIntOrNull() ?: -1).displayName
                val shareText = getString(
                    R.string.share_savings_template,
                    coupon.appliedDiscount.toLong().toRupeeString(),
                    coupon.code,
                    site.ifBlank { "the store" }
                )
                startActivity(Intent.createChooser(
                    Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, shareText)
                    },
                    getString(R.string.share_title)
                ))
            }
        }
    }

    private fun startCelebration(bestCoupon: Coupon?) {
        if (bestCoupon == null) return
        requireContext().triggerHapticConfirm()
        binding.lottieConfetti.apply {
            visibility = View.VISIBLE
            playAnimation()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "CouponResultDialog"
        private const val ARG_COUPONS = "arg_coupons"
        private const val ARG_BEST_COUPON = "arg_best_coupon"

        fun newInstance(coupons: ArrayList<Coupon>, bestCoupon: Coupon?): CouponResultDialog =
            CouponResultDialog().apply {
                arguments = Bundle().apply {
                    putParcelableArrayList(ARG_COUPONS, coupons)
                    putParcelable(ARG_BEST_COUPON, bestCoupon)
                }
            }
    }
}

