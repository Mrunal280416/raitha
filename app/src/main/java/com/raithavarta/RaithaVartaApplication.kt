package com.raithavarta

import android.app.Application
import com.raithavarta.database.AppDatabase
import com.raithavarta.network.RetrofitClient
import com.raithavarta.repository.RaithaRepository
import com.raithavarta.utils.AiRecommendationEngine

class RaithaVartaApplication : Application() {
    val repository: RaithaRepository by lazy {
        RaithaRepository(
            tipDao = AppDatabase.getInstance(this).tipDao(),
            storyDao = AppDatabase.getInstance(this).farmerStoryDao(),
            apiService = RetrofitClient.apiService,
            aiEngine = AiRecommendationEngine()
        )
    }
}
