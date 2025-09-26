package com.example.comfama.presentation.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.comfama.R
import com.example.comfama.domain.model.PokemonInfo

@Composable
fun PokemonInfoCard(
    modifier: Modifier = Modifier,
    pokemonInfo: PokemonInfo,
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
                pokemonInfo.image,
                contentDescription = pokemonInfo.name,
                modifier = Modifier.size(100.dp)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    "${pokemonInfo.name}",
                    style = MaterialTheme.typography.titleMedium
                )
                Text("${pokemonInfo.price} $")
            }

            IconButton(
                onClick = {}
            ) {
                Icon(
                    Icons.Default.AddShoppingCart,
                    stringResource(R.string.shopping_cart),
                )
            }
        }

    }
}

@Preview(showBackground = true)
@Composable
private fun Preview() {
    PokemonInfoCard(
        pokemonInfo = PokemonInfo(
            id = 1,
            price = 10,
            image = "",
            name = "name",
        )
    )
}
