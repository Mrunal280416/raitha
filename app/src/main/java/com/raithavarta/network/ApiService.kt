package com.raithavarta.network

import com.raithavarta.models.FarmerStoryEntity
import com.raithavarta.models.TipEntity
import retrofit2.http.GET

interface ApiService {
    @GET("tips.json")
    suspend fun getTips(): List<TipEntity>

    @GET("stories.json")
    suspend fun getFarmerStories(): List<FarmerStoryEntity>
}
