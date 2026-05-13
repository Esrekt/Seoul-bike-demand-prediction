package com.ekranfotografim.feature.search.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ekranfotografim.domain.model.Screenshot
import com.ekranfotografim.domain.usecase.SearchScreenshotsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class SearchViewModel @Inject constructor(searchUseCase: SearchScreenshotsUseCase) : ViewModel() {
    private val query = MutableStateFlow("")
    val items: StateFlow<List<Screenshot>> = query.flatMapLatest { searchUseCase(it) }
        .stateIn(viewModelScope, kotlinx.coroutines.flow.SharingStarted.WhileSubscribed(5_000), emptyList())
    fun setQuery(value: String) { query.value = value }
}
