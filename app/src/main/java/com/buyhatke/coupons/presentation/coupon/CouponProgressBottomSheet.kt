package com.buyhatke.coupons.presentation.coupon

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.buyhatke.coupons.R
import com.buyhatke.coupons.databinding.BottomSheetCouponProgressBinding
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.usecase.ApplyCouponsUseCase
import com.buyhatke.coupons.util.toRupeeString
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CouponProgressBottomSheet : BottomSheetDialogFragment() {

    interface Callback {
        fun onApplyCoupon(coupon: Coupon)
    }

    private var _binding: BottomSheetCouponProgressBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CouponViewModel by viewModels()
    private val adapter = CouponAdapter()
    private var callback: Callback? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        callback = context as? Callback
    }

    override fun onDetach() {
        super.onDetach()
        callback = null
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetCouponProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        isCancelable = false

        binding.rvCoupons.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = this@CouponProgressBottomSheet.adapter
        }

        val coupons = requireArguments().getParcelableArrayList<Coupon>(ARG_COUPONS) ?: return

        observeViewModel()
        startApplyingCoupons(coupons)
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                launch {
                    viewModel.progressState.collect { state ->
                        when (state) {
                            is CouponViewModel.ProgressUiState.InProgress -> {
                                val progress = state.applied.toFloat() / state.total
                                binding.circularProgress.progress = (progress * 100).toInt()
                                binding.linearProgress.progress = (progress * 100).toInt()
                                binding.tvProgress.text = getString(
                                    R.string.coupon_applying_format, state.applied, state.total
                                )
                                adapter.submitList(state.coupons.toList())

                                val best = state.bestSoFar
                                if (best != null) {
                                    binding.tvBestSoFar.text = getString(
                                        R.string.coupon_best_so_far,
                                        best.code,
                                        best.appliedDiscount.toLong().toRupeeString()
                                    )
                                } else {
                                    binding.tvBestSoFar.text = getString(R.string.coupon_best_none)
                                }
                            }
                            else -> Unit
                        }
                    }
                }
                launch {
                    viewModel.events.collect { event ->
                        when (event) {
                            is CouponViewModel.CouponEvent.ShowResult -> {
                                dismiss()
                                CouponResultDialog.newInstance(
                                    ArrayList(event.coupons),
                                    event.bestCoupon
                                ).show(parentFragmentManager, CouponResultDialog.TAG)
                            }
                        }
                    }
                }
            }
        }
    }

    private fun startApplyingCoupons(coupons: List<Coupon>) {
        val browserActivity = activity as? com.buyhatke.coupons.presentation.browser.BrowserActivity
        val browserVm = browserActivity?.let {
            androidx.lifecycle.ViewModelProvider(it)[
                com.buyhatke.coupons.presentation.browser.BrowserViewModel::class.java
            ]
        }

        viewModel.startApplying(
            coupons = coupons,
            injectFn = { coupon -> callback?.onApplyCoupon(coupon) },
            awaitResult = { coupon ->
                browserVm?.awaitCouponResult()
                    ?: ApplyCouponsUseCase.ApplyResult.Failure("No browser context")
            }
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "CouponProgressBottomSheet"
        private const val ARG_COUPONS = "arg_coupons"

        fun newInstance(coupons: ArrayList<Coupon>): CouponProgressBottomSheet =
            CouponProgressBottomSheet().apply {
                arguments = Bundle().apply { putParcelableArrayList(ARG_COUPONS, coupons) }
            }
    }
}
