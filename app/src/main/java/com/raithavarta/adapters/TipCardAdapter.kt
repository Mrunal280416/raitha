package com.raithavarta.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.databinding.ItemTipCardBinding
import com.raithavarta.models.TipEntity

class TipCardAdapter(
    private val onBookmarkClick: (TipEntity) -> Unit
) : ListAdapter<TipEntity, TipCardAdapter.TipViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val binding = ItemTipCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TipViewHolder(binding, onBookmarkClick)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class TipViewHolder(
        private val binding: ItemTipCardBinding,
        private val onBookmarkClick: (TipEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(tip: TipEntity) = with(binding) {
            cropName.text = tip.cropType
            tipTitle.text = tip.title
            tipDescription.text = tip.description
            recommendedAction.text = tip.recommendedAction
            pestControl.text = root.context.getString(R.string.pest_control_format, tip.pestControlSuggestion)
            weatherAdvice.text = root.context.getString(R.string.weather_advice_format, tip.weatherRecommendation)
            fertilizerAdvice.text = root.context.getString(R.string.fertilizer_guidance_format, tip.fertilizerGuidance)
            bookmarkButton.setImageResource(
                if (tip.isBookmarked) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark
            )
            bookmarkButton.contentDescription = root.context.getString(
                if (tip.isBookmarked) R.string.remove_bookmark else R.string.save_tip
            )
            bookmarkButton.setOnClickListener { onBookmarkClick(tip) }
            Glide.with(cropImage)
                .load(tip.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .centerCrop()
                .into(cropImage)
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<TipEntity>() {
        override fun areItemsTheSame(oldItem: TipEntity, newItem: TipEntity): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: TipEntity, newItem: TipEntity): Boolean = oldItem == newItem
    }
}
