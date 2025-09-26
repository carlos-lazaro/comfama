package com.example.comfama.presentation.shared

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.comfama.domain.model.CartPokemon
import com.example.comfama.domain.usecase.CartPokemonUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class SharedViewModel @Inject constructor(
    private val cartPokemonUseCase: CartPokemonUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(SharedUiState())
    val uiState = _uiState.asStateFlow().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = _uiState.value,
    )

    init {
        viewModelScope.launch {
            cartPokemonUseCase.getCart().collectLatest { items ->
                _uiState.update {
                    it.copy(
                        cartIds = items.map { item -> item.id },
                    )
                }
            }
        }
    }

    fun onAction(action: SharedAction) {
        when (action) {
            is SharedAction.AddCartItem -> {
                viewModelScope.launch {
                    cartPokemonUseCase.addItem(
                        CartPokemon(
                            id = action.pokemonInfo.id,
                            price = action.pokemonInfo.price,
                            image = action.pokemonInfo.image,
                            name = action.pokemonInfo.name,
                            lat = action.lat,
                            lon = action.lon,
                        )
                    )
                }
            }

            is SharedAction.RemoveCartItem -> {
                viewModelScope.launch {
                    cartPokemonUseCase.removeItemById(action.pokemonInfo.id)
                }
            }
        }
    }
}
