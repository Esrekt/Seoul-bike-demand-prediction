package com.ekranfotografim.feature.detail.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ekranfotografim.domain.model.Screenshot
import com.ekranfotografim.domain.repository.ScreenshotRepository
import com.ekranfotografim.service.ai.InsightGenerator
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: ScreenshotRepository,
    private val insightGenerator: InsightGenerator
) : ViewModel() {
    private val _item = MutableStateFlow<Screenshot?>(null)
    val item: StateFlow<Screenshot?> = _item.asStateFlow()
    private val _insights = MutableStateFlow<List<String>>(emptyList())
    val insights: StateFlow<List<String>> = _insights.asStateFlow()

    fun load(id: String) = viewModelScope.launch {
        val data = repository.observeById(id).first()
        _item.value = data
        if (data != null) _insights.value = insightGenerator.suggestions(data)
    }
}
