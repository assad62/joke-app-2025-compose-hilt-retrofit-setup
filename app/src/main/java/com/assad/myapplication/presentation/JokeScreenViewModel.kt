package com.assad.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.assad.myapplication.domain.GetAnyJokeUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject // <-- 1. Changed from 'jakarta' to 'javax' for Hilt consistency
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class JokeScreenViewModel @Inject constructor(
    private val getAnyJokeUseCase: GetAnyJokeUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(JokeScreenUiState())
    val uiState: StateFlow<JokeScreenUiState> = _uiState.asStateFlow()

    init {
        getJoke()
    }

    fun getJoke() {
        viewModelScope.launch {
            // Set loading and a placeholder text
            _uiState.update {
                it.copy(isLoading = true, joke = "...")
            }

            // This is now a suspend function that does all the work!
            val jokeText = getAnyJokeUseCase()

            // Set the final state
            _uiState.update { currentState ->
                currentState.copy(
                    isLoading = false,
                    joke = jokeText
                )
            }
        }
    }
}

data class JokeScreenUiState(
    val isLoading: Boolean = false,
    val joke: String? = null,
//    val error: String? = null,
)