package com.example.comfama.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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
class CartViewModel @Inject constructor(
    private val cartPokemonUseCase: CartPokemonUseCase,
) : ViewModel() {
    private val _uiState = MutableStateFlow(CartUiState())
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
                        items = items,
                        total = items
                            .takeIf { it.isNotEmpty() }
                            ?.map { it.price }
                            ?.reduce { acc, price -> acc + price }
                            ?: 0,
                    )
                }
            }
        }
    }

    fun onAction(action: CartScreenAction) {
        when (action) {
            is CartScreenAction.RemoveItem -> {
                viewModelScope.launch {
                    cartPokemonUseCase.removeItem(action.item)
                }
            }
        }
    }
}
