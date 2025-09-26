package com.example.comfama.presentation.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.comfama.R
import com.example.comfama.presentation.shared.SharedAction
import com.example.comfama.presentation.shared.SharedUiState
import com.example.comfama.presentation.shared.SharedViewModel
import com.example.comfama.presentation.ui.component.CartPokemonCard
import com.example.comfama.presentation.ui.theme.ComfamaTheme

@Composable
fun CartScreen(
    cartViewModel: CartViewModel = hiltViewModel<CartViewModel>(),
    sharedViewModel: SharedViewModel,
    innerPadding: PaddingValues,
    sharedUiState: SharedUiState,
) {
    val uiState by cartViewModel.uiState.collectAsStateWithLifecycle()

    Content(
        uiState = uiState,
        innerPadding = innerPadding,
        sharedUiState = sharedUiState,
        onAction = { action ->
            cartViewModel.onAction(action)
        },
        onSharedAction = { action ->
            sharedViewModel.onAction(action)
        },
    )
}

@Composable
fun Content(
    modifier: Modifier = Modifier,
    uiState: CartUiState,
    sharedUiState: SharedUiState,
    innerPadding: PaddingValues,
    onAction: (CartScreenAction) -> Unit = {},
    onSharedAction: (SharedAction) -> Unit = {},
) {
    Column(
        modifier = modifier
            .padding(innerPadding)
            .fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(
                items = uiState.items,
                key = { it.id },
            ) { element ->
                CartPokemonCard(
                    cartPokemon = element,
                    onRemoveFromCart = {
                        onAction(CartScreenAction.RemoveItem(element))
                    },
                )
            }
        }

        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
        )
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                buildAnnotatedString {
                    withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                        append(stringResource(R.string.total))
                    }
                    append(" (${uiState.items.size})")
                },
                color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.headlineMedium,
            )

            Text(
                "$ ${uiState.total}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    ComfamaTheme {
        Content(
            uiState = CartUiState(),
            sharedUiState = SharedUiState(),
            innerPadding = PaddingValues(0.dp),
        )
    }
}
