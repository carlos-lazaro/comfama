package com.example.comfama.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.comfama.presentation.component.PokemonInfoCard

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = hiltViewModel<HomeViewModel>(),
    innerPadding: PaddingValues,
    navController: NavController,
) {
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    Content(
        uiState = uiState,
        innerPadding = innerPadding,
        onAction = { action ->
            homeViewModel.onAction(action)
        },
    )
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    innerPadding: PaddingValues,
    onAction: (HomeScreenAction) -> Unit = {},
) {
    Box(
        modifier = modifier
            .padding(innerPadding)
            .fillMaxSize()
    ) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(
                items = uiState.items,
                key = { it.id },
            ) { element ->
                PokemonInfoCard(pokemonInfo = element)
            }

            if (uiState.isLoadingData)
                item {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        CircularProgressIndicator()
                    }
                }
            if (!uiState.isLoadingData && uiState.hasNextPage)
                item {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button({ onAction(HomeScreenAction.NextPage) }) {
                            Text("Load more")
                        }
                    }
                }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PreviewContent() {
    Content(
        uiState = HomeUiState(),
        innerPadding = PaddingValues(0.dp),
    )
}
