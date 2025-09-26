package com.example.comfama.presentation.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RemoveShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.comfama.R
import com.example.comfama.domain.model.CartPokemon
import com.example.comfama.presentation.ui.theme.ComfamaTheme

@Composable
fun CartPokemonCard(
    modifier: Modifier = Modifier,
    cartPokemon: CartPokemon,
    onRemoveFromCart: (CartPokemon) -> Unit,
) {
    Card(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .fillMaxWidth()
        ) {
            AsyncImage(
                cartPokemon.image,
                contentDescription = cartPokemon.name,
                error = painterResource(R.drawable.baseline_broken_image_24),
                modifier = Modifier.size(100.dp)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    "${cartPokemon.name}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("$ ${cartPokemon.price}")
            }

            IconButton(
                onClick = {
                    onRemoveFromCart(cartPokemon)
                },
            ) {
                Icon(
                    Icons.Default.RemoveShoppingCart,
                    stringResource(R.string.shopping_cart),
                    tint = MaterialTheme.colorScheme.error,
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    ComfamaTheme {
        Column {
            CartPokemonCard(
                cartPokemon = CartPokemon(
                    id = 1,
                    price = 10,
                    image = "",
                    name = "name",
                    lat = 0.0,
                    lon = 0.0,
                ),
                onRemoveFromCart = {},
            )
            CartPokemonCard(
                cartPokemon = CartPokemon(
                    id = 1,
                    price = 10,
                    image = "",
                    name = "name",
                    lat = 0.0,
                    lon = 0.0,
                ),
                onRemoveFromCart = {},
            )
        }
    }
}
