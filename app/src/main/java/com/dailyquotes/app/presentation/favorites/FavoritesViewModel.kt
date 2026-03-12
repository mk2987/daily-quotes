package com.dailyquotes.app.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dailyquotes.app.domain.model.Quote
import com.dailyquotes.app.domain.usecase.GetFavoriteQuotesUseCase
import com.dailyquotes.app.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoriteQuotesUseCase: GetFavoriteQuotesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    val favoriteQuotes: StateFlow<List<Quote>> = getFavoriteQuotesUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun removeFavorite(quote: Quote) {
        viewModelScope.launch {
            toggleFavoriteUseCase(quote)
        }
    }
}
