package com.raithavarta.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "farmer_stories")
data class FarmerStoryEntity(
    @PrimaryKey val id: Int,
    val farmerName: String,
    val village: String,
    val story: String,
    val imageUrl: String
)
