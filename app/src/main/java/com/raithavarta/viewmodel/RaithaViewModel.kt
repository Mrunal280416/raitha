package com.raithavarta.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.raithavarta.models.AiResponse
import com.raithavarta.models.TipEntity
import com.raithavarta.repository.RaithaRepository
import com.raithavarta.utils.DummyDataProvider
import kotlinx.coroutines.launch

class RaithaViewModel(private val repository: RaithaRepository) : ViewModel() {
    private val selectedCrop = MutableLiveData("All")
    private val _loading = MutableLiveData(false)
    private val _error = MutableLiveData<String?>(null)
    private val _aiResponse = MutableLiveData<AiResponse?>()

    val cropTypes: List<String> = DummyDataProvider.cropTypes
    val tips: LiveData<List<TipEntity>> = selectedCrop.switchMap { repository.observeTips(it) }
    val bookmarkedTips: LiveData<List<TipEntity>> = repository.observeBookmarkedTips()
    val stories = repository.observeStories()
    val loading: LiveData<Boolean> = _loading
    val error: LiveData<String?> = _error
    val aiResponse: LiveData<AiResponse?> = _aiResponse

    init {
        refresh()
    }

    fun selectCrop(cropType: String) {
        selectedCrop.value = cropType
    }

    fun refresh() {
        viewModelScope.launch {
            _loading.value = true
            _error.value = null
            runCatching { repository.refresh() }
                .onFailure { _error.value = it.localizedMessage }
            _loading.value = false
        }
    }

    fun toggleBookmark(tip: TipEntity) {
        viewModelScope.launch {
            repository.setBookmarked(tip.id, !tip.isBookmarked)
        }
    }

    fun askExpert(cropType: String, question: String) {
        _aiResponse.value = repository.generateAiAdvice(cropType, question)
    }
}

class RaithaViewModelFactory(
    private val repository: RaithaRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RaithaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return RaithaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
