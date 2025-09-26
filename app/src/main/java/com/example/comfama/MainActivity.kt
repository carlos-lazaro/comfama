@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.comfama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.comfama.presentation.cart.CartScreen
import com.example.comfama.presentation.home.HomeScreen
import com.example.comfama.presentation.navigation.Router
import com.example.comfama.presentation.shared.SharedViewModel
import com.example.comfama.presentation.ui.component.IndicatorCartIconButton
import com.example.comfama.presentation.ui.theme.ComfamaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val sharedViewModel by viewModels<SharedViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val sharedUiState by sharedViewModel.uiState.collectAsStateWithLifecycle()

            ComfamaTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(stringResource(R.string.pokemon_shop)) },
                            actions = {
                                IndicatorCartIconButton(sharedUiState.cartIds.size) {
                                    if (sharedUiState.cartIds.isNotEmpty()) {
                                        navController.navigate(Router.ShoppingCart) {
                                            launchSingleTop = true
                                        }
                                    }
                                }
                            },
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Router.Home,
                    ) {
                        composable<Router.Home> {
                            HomeScreen(
                                innerPadding = innerPadding,
                                sharedUiState = sharedUiState,
                                sharedViewModel = sharedViewModel,
                            )
                        }
                        composable<Router.ShoppingCart> {
                            CartScreen(
                                innerPadding = innerPadding,
                                sharedUiState = sharedUiState,
                                sharedViewModel = sharedViewModel,
                            )
                        }
                    }
                }
            }
        }
    }
}
