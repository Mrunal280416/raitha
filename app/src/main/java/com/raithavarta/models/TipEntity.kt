package com.raithavarta.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tips")
data class TipEntity(
    @PrimaryKey val id: Int,
    val title: String,
    val description: String,
    val recommendedAction: String,
    val pestControlSuggestion: String,
    val weatherRecommendation: String,
    val fertilizerGuidance: String,
    val cropType: String,
    val imageUrl: String,
    val isBookmarked: Boolean = false
)
