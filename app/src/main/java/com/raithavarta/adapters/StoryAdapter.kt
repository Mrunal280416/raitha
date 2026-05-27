package com.raithavarta.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.raithavarta.R
import com.raithavarta.databinding.ItemStoryBinding
import com.raithavarta.models.FarmerStoryEntity

class StoryAdapter : ListAdapter<FarmerStoryEntity, StoryAdapter.StoryViewHolder>(DiffCallback) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        return StoryViewHolder(ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class StoryViewHolder(private val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(story: FarmerStoryEntity) = with(binding) {
            farmerName.text = story.farmerName
            village.text = story.village
            storyText.text = story.story
            Glide.with(farmerImage)
                .load(story.imageUrl)
                .placeholder(R.drawable.bg_image_placeholder)
                .error(R.drawable.bg_image_placeholder)
                .centerCrop()
                .into(farmerImage)
        }
    }

    private object DiffCallback : DiffUtil.ItemCallback<FarmerStoryEntity>() {
        override fun areItemsTheSame(oldItem: FarmerStoryEntity, newItem: FarmerStoryEntity): Boolean = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: FarmerStoryEntity, newItem: FarmerStoryEntity): Boolean = oldItem == newItem
    }
}
