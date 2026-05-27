package com.raithavarta.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.raithavarta.databinding.ItemCategoryBinding

class CropCategoryAdapter(
    private val crops: List<String>,
    private val onCropSelected: (String) -> Unit
) : RecyclerView.Adapter<CropCategoryAdapter.CategoryViewHolder>() {
    private var selected = "All"

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding)
    }

    override fun getItemCount(): Int = crops.size

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(crops[position], crops[position] == selected)
    }

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(crop: String, isSelected: Boolean) = with(binding.categoryButton) {
            text = crop
            isChecked = isSelected
            setOnClickListener {
                selected = crop
                notifyDataSetChanged()
                onCropSelected(crop)
            }
        }
    }
}
