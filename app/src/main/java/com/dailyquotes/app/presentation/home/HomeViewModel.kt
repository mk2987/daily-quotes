package com.dailyquotes.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dailyquotes.app.domain.model.Quote
import com.dailyquotes.app.domain.usecase.GetDailyQuoteUseCase
import com.dailyquotes.app.domain.usecase.GetRandomQuoteUseCase
import com.dailyquotes.app.domain.usecase.ShareQuoteUseCase
import com.dailyquotes.app.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val quote: Quote) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

sealed class HomeEvent {
    data class ShareQuote(val shareText: String) : HomeEvent()
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getDailyQuoteUseCase: GetDailyQuoteUseCase,
    private val getRandomQuoteUseCase: GetRandomQuoteUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val shareQuoteUseCase: ShareQuoteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<HomeEvent>()
    val events: SharedFlow<HomeEvent> = _events.asSharedFlow()

    init {
        loadDailyQuote()
    }

    fun loadDailyQuote() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = getDailyQuoteUseCase()
            result.fold(
                onSuccess = { quote ->
                    _uiState.value = HomeUiState.Success(quote)
                },
                onFailure = { error ->
                    _uiState.value = HomeUiState.Error(
                        error.message ?: "Failed to load quote"
                    )
                }
            )
        }
    }

    fun toggleFavorite() {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is HomeUiState.Success) {
                val quote = currentState.quote
                toggleFavoriteUseCase(quote)
                // Update the UI state with the new favorite status
                _uiState.value = HomeUiState.Success(
                    quote.copy(isFavorite = !quote.isFavorite)
                )
            }
        }
    }

    fun shareQuote() {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is HomeUiState.Success) {
                val intent = shareQuoteUseCase(currentState.quote)
                _events.emit(HomeEvent.ShareQuote(intent.getStringExtra(android.content.Intent.EXTRA_TEXT) ?: ""))
            }
        }
    }

    fun refresh() {
        // Get a new random quote
        loadRandomQuote()
    }

    fun loadRandomQuote() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            val result = getRandomQuoteUseCase()
            result.fold(
                onSuccess = { quote ->
                    _uiState.value = HomeUiState.Success(quote)
                },
                onFailure = { error ->
                    _uiState.value = HomeUiState.Error(
                        error.message ?: "Failed to load quote"
                    )
                }
            )
        }
    }

    fun onSwipeLeft() {
        // Swipe left to get next quote
        loadRandomQuote()
    }

    fun onSwipeRight() {
        // Swipe right to get next quote (same behavior)
        loadRandomQuote()
    }
}
