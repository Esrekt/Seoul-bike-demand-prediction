package com.ekranfotografim.feature.home.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ekranfotografim.domain.model.Screenshot
import com.ekranfotografim.domain.usecase.ObserveScreenshotsUseCase
import com.ekranfotografim.domain.usecase.SeedDemoDataUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    observeScreenshots: ObserveScreenshotsUseCase,
    private val seedDemoData: SeedDemoDataUseCase
) : ViewModel() {
    val items: StateFlow<List<Screenshot>> = observeScreenshots().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    fun addDemo() = viewModelScope.launch { seedDemoData() }
}
