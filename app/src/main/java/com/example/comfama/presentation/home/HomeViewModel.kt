package com.example.comfama.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.comfama.domain.usecase.PokemonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val pokemonUseCase: PokemonUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = _uiState.value,
    )

    init {
        viewModelScope.launch {
            loadPage()
        }
    }

    fun onAction(action: HomeScreenAction) {
        when (action) {
            HomeScreenAction.NextPage -> {
                viewModelScope.launch {
                    loadPage()
                }
            }
        }
    }

    private suspend fun loadPage() {
        _uiState.update {
            it.copy(
                isLoadingData = true,
            )
        }
        _uiState.value.let { state ->
            if (state.hasNextPage) {
                val data = pokemonUseCase.getPokemonPage(_uiState.value.page)
                _uiState.update { s ->
                    s.copy(
                        hasNextPage = data.third,
                        items = s.items + data.second,
                        page = data
                            .second
                            .takeIf { it.isNotEmpty() }
                            ?.let { s.page + 1 }
                            ?: s.page,
                    )
                }
            }
        }
        _uiState.update {
            it.copy(
                isLoadingData = false,
            )
        }

    }
}
