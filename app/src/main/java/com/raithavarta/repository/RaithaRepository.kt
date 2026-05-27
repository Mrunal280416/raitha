package com.raithavarta.repository

import androidx.lifecycle.LiveData
import com.raithavarta.database.FarmerStoryDao
import com.raithavarta.database.TipDao
import com.raithavarta.models.AiResponse
import com.raithavarta.models.FarmerStoryEntity
import com.raithavarta.models.TipEntity
import com.raithavarta.network.ApiService
import com.raithavarta.utils.AiRecommendationEngine
import com.raithavarta.utils.DummyDataProvider

class RaithaRepository(
    private val tipDao: TipDao,
    private val storyDao: FarmerStoryDao,
    private val apiService: ApiService,
    private val aiEngine: AiRecommendationEngine
) {
    fun observeTips(cropType: String): LiveData<List<TipEntity>> =
        if (cropType == "All") tipDao.observeTips() else tipDao.observeTipsByCrop(cropType)

    fun observeBookmarkedTips(): LiveData<List<TipEntity>> = tipDao.observeBookmarkedTips()

    fun observeStories(): LiveData<List<FarmerStoryEntity>> = storyDao.observeStories()

    suspend fun refresh() {
        if (tipDao.count() == 0) tipDao.upsertTips(DummyDataProvider.tips())
        if (storyDao.count() == 0) storyDao.upsertStories(DummyDataProvider.stories())

        runCatching { apiService.getTips() }
            .getOrNull()
            ?.takeIf { it.isNotEmpty() }
            ?.let { tipDao.upsertTips(it) }

        runCatching { apiService.getFarmerStories() }
            .getOrNull()
            ?.takeIf { it.isNotEmpty() }
            ?.let { storyDao.upsertStories(it) }
    }

    suspend fun setBookmarked(tipId: Int, bookmarked: Boolean) {
        tipDao.updateBookmark(tipId, bookmarked)
    }

    fun generateAiAdvice(cropType: String, question: String): AiResponse =
        aiEngine.answerQuestion(cropType, question)
}
