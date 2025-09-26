package com.example.comfama.presentation.home

import android.Manifest
import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.comfama.R
import com.example.comfama.domain.model.PokemonInfo
import com.example.comfama.presentation.shared.SharedAction
import com.example.comfama.presentation.shared.SharedUiState
import com.example.comfama.presentation.shared.SharedViewModel
import com.example.comfama.presentation.ui.component.PokemonInfoCard
import com.example.comfama.presentation.ui.theme.ComfamaTheme
import com.example.comfama.presentation.util.checkLocationPermissionFlow
import com.example.comfama.presentation.util.shouldShowLocationPermissionRationale
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

@Composable
fun HomeScreen(
    homeViewModel: HomeViewModel = hiltViewModel<HomeViewModel>(),
    sharedViewModel: SharedViewModel,
    innerPadding: PaddingValues,
    sharedUiState: SharedUiState,
) {
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    Content(
        uiState = uiState,
        innerPadding = innerPadding,
        sharedUiState = sharedUiState,
        onAction = { action ->
            homeViewModel.onAction(action)
        },
        onSharedAction = { action ->
            sharedViewModel.onAction(action)
        },
    )
}

@Composable
private fun Content(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    sharedUiState: SharedUiState,
    innerPadding: PaddingValues,
    onAction: (HomeScreenAction) -> Unit = {},
    onSharedAction: (SharedAction) -> Unit = {},
) {
    val context = LocalContext.current
    val activity = context as ComponentActivity
    val fusedLocationClient = remember {
        LocationServices.getFusedLocationProviderClient(context)
    }

    val locationPermissions = arrayOf(
        Manifest.permission.ACCESS_COARSE_LOCATION,
        Manifest.permission.ACCESS_FINE_LOCATION,
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) { perms ->
        val hasFineLocationPermission = perms[Manifest.permission.ACCESS_FINE_LOCATION] == true

        if (hasFineLocationPermission) {
//            onSharedAction(
//                SharedAction.AddCartItem(
//                    pokemonInfo = element,
//                    lat = location.latitude,
//                    lon = location.longitude,
//                )
//            )
        } else {
            if (!activity.shouldShowLocationPermissionRationale()) {
                showSettingsRedirectDialog(activity)
            }
        }
    }

    val performAddToCartAction: (element: PokemonInfo, location: Location) -> Unit =
        { element, location ->
            onSharedAction(
                SharedAction.AddCartItem(
                    pokemonInfo = element,
                    lat = location.latitude,
                    lon = location.longitude,
                )
            )
        }

    val requestLocationAndAddToCart: (element: PokemonInfo) -> Unit = { element ->
        activity.checkLocationPermissionFlow(
            onLaunchRequest = {
                permissionLauncher.launch(locationPermissions)
            },
            onShowRationale = {
                showRationaleDialog(activity) {
                    permissionLauncher.launch(locationPermissions)
                }
            }
        ).let { isGranted ->
            if (isGranted) {
                getLastKnownLocation(
                    context = context,
                    fusedLocationClient = fusedLocationClient,
                    onLocationReceived = { location ->
                        performAddToCartAction(element, location)
                    },
                    onFailure = { error ->
                        onSharedAction(
                            SharedAction.AddCartItem(
                                pokemonInfo = element,
                                lat = -1.0,
                                lon = -1.0,
                            )
                        )
                    },
                )
            }
        }
    }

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
                PokemonInfoCard(
                    pokemonInfo = element,
                    cartIds = sharedUiState.cartIds,
                    onAddToCart = {
                        requestLocationAndAddToCart(element)
                    },
                    onRemoveFromCart = {
                        onSharedAction(SharedAction.RemoveCartItem(element))
                    },
                )
            }
            if (uiState.isLoadingData)
                item {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    ) {
                        CircularProgressIndicator()
                    }
                }
            if (!uiState.isLoadingData && uiState.hasNextPage)
                item {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                    ) {
                        Button({ onAction(HomeScreenAction.NextPage) }) {
                            Text(
                                if (uiState.items.isEmpty())
                                    stringResource(R.string.retry)
                                else
                                    stringResource(R.string.load_more)
                            )
                        }
                    }
                }
        }
    }
}

private fun showRationaleDialog(
    activity: ComponentActivity,
    onContinue: () -> Unit
) {
    AlertDialog.Builder(activity)
        .setTitle("Location Permission Needed")
        .setMessage("We need your location to find the nearest store for your purchase. Please tap 'Continue' to proceed with the request.")
        .setPositiveButton("Continue") { dialog, _ ->
            dialog.dismiss()
            onContinue()
        }
        .setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }
        .create()
        .show()
}

private fun showSettingsRedirectDialog(activity: ComponentActivity) {
    AlertDialog.Builder(activity)
        .setTitle("Permission Permanently Denied")
        .setMessage("You have permanently denied location access. Please go to Settings to enable it manually.")
        .setPositiveButton("Go to Settings") { dialog, _ ->
            dialog.dismiss()
            val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.fromParts("package", activity.packageName, null)
            }
            activity.startActivity(intent)
        }
        .setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }
        .create()
        .show()
}

@SuppressLint("MissingPermission")
fun getLastKnownLocation(
    context: Context,
    fusedLocationClient: FusedLocationProviderClient,
    onLocationReceived: (Location) -> Unit,
    onFailure: (Exception) -> Unit
) {
    if (ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED
    ) {
        onFailure(SecurityException("Location permission not granted."))
        return
    }

    fusedLocationClient.lastLocation
        .addOnSuccessListener { location: Location? ->
            if (location != null) {
                onLocationReceived(location)
            } else {
                onFailure(IllegalStateException("Last known location is null."))
            }
        }
        .addOnFailureListener { e: Exception ->
            onFailure(e)
        }
}

@Preview(showBackground = true)
@Composable
private fun PreviewContent() {
    ComfamaTheme {
        Content(
            uiState = HomeUiState(),
            sharedUiState = SharedUiState(),
            innerPadding = PaddingValues(0.dp),
        )
    }
}
