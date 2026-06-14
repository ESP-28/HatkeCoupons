package com.buyhatke.coupons.presentation.coupon

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.buyhatke.coupons.R
import com.buyhatke.coupons.databinding.ItemCouponProgressBinding
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.domain.model.CouponState
import com.buyhatke.coupons.util.Constants
import com.buyhatke.coupons.util.toRupeeString

class CouponAdapter : ListAdapter<Coupon, CouponAdapter.CouponViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CouponViewHolder {
        val binding = ItemCouponProgressBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CouponViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CouponViewHolder, position: Int) {
        holder.bind(getItem(position), position)
    }

    inner class CouponViewHolder(private val b: ItemCouponProgressBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(coupon: Coupon, position: Int) {
            b.tvCouponCode.text = coupon.code
            b.tvCouponDesc.text = coupon.description.ifBlank { coupon.code }

            val context = b.root.context
            when (coupon.state) {
                CouponState.PENDING -> {
                    b.ivState.setImageResource(R.drawable.ic_coupon_pending)
                    b.ivState.contentDescription = context.getString(R.string.cd_coupon_pending_icon)
                    b.tvDiscount.text = context.getString(R.string.coupon_state_pending)
                    b.tvDiscount.setTextColor(ContextCompat.getColor(context, R.color.coupon_pending))
                    b.root.setBackgroundColor(ContextCompat.getColor(context, R.color.coupon_pending_bg))
                }
                CouponState.TRYING -> {
                    b.ivState.setImageResource(R.drawable.ic_coupon_trying)
                    b.ivState.contentDescription = context.getString(R.string.cd_coupon_trying_icon)
                    b.tvDiscount.text = context.getString(R.string.coupon_state_trying)
                    b.tvDiscount.setTextColor(ContextCompat.getColor(context, R.color.coupon_trying))
                    b.root.setBackgroundColor(ContextCompat.getColor(context, R.color.coupon_trying_bg))
                }
                CouponState.SUCCESS -> {
                    b.ivState.setImageResource(R.drawable.ic_coupon_success)
                    b.ivState.contentDescription = context.getString(R.string.cd_coupon_success_icon)
                    val discount = if (coupon.appliedDiscount > 0)
                        coupon.appliedDiscount.toLong().toRupeeString() + " off"
                    else coupon.discountRaw
                    b.tvDiscount.text = discount
                    b.tvDiscount.setTextColor(ContextCompat.getColor(context, R.color.coupon_success))
                    b.root.setBackgroundColor(ContextCompat.getColor(context, R.color.coupon_success_bg))
                }
                CouponState.FAILED -> {
                    b.ivState.setImageResource(R.drawable.ic_coupon_failed)
                    b.ivState.contentDescription = context.getString(R.string.cd_coupon_failed_icon)
                    b.tvDiscount.text = context.getString(R.string.coupon_state_failed)
                    b.tvDiscount.setTextColor(ContextCompat.getColor(context, R.color.coupon_failed))
                    b.root.setBackgroundColor(ContextCompat.getColor(context, R.color.coupon_failed_bg))
                }
            }

            // Staggered slide-in animation for newly appearing items
            if (coupon.state == CouponState.TRYING) {
                val anim = AnimationUtils.loadAnimation(context, R.anim.slide_in_right)
                anim.startOffset = (position * Constants.COUPON_ITEM_STAGGER_MS)
                    .coerceAtMost(300L)
                b.root.startAnimation(anim)
            }
        }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Coupon>() {
            override fun areItemsTheSame(a: Coupon, b: Coupon) = a.code == b.code
            override fun areContentsTheSame(a: Coupon, b: Coupon) =
                a.state == b.state && a.appliedDiscount == b.appliedDiscount
        }
    }
}

