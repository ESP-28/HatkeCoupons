package com.buyhatke.coupons.presentation.coupon

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.buyhatke.coupons.databinding.ItemResultCouponBinding
import com.buyhatke.coupons.domain.model.Coupon
import com.buyhatke.coupons.util.toRupeeString

class ResultCouponAdapter : ListAdapter<Coupon, ResultCouponAdapter.ViewHolder>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemResultCouponBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) =
        holder.bind(getItem(position))

    inner class ViewHolder(private val b: ItemResultCouponBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(coupon: Coupon) {
            b.tvCode.text = coupon.code
            b.tvDescription.text = coupon.description.ifBlank { coupon.code }
            val savings = if (coupon.appliedDiscount > 0)
                coupon.appliedDiscount.toLong().toRupeeString() + " off"
            else coupon.discountRaw.ifBlank { "Discount applied" }
            b.tvDiscount.text = savings
        }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<Coupon>() {
            override fun areItemsTheSame(a: Coupon, b: Coupon) = a.code == b.code
            override fun areContentsTheSame(a: Coupon, b: Coupon) = a == b
        }
    }
}
