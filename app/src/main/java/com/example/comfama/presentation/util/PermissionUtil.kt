package com.example.comfama.presentation.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import androidx.activity.ComponentActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

fun ComponentActivity.shouldShowLocationPermissionRationale(): Boolean {
    return ActivityCompat.shouldShowRequestPermissionRationale(
        this,
        Manifest.permission.ACCESS_FINE_LOCATION
    )
}

private fun Context.hasPermission(permission: String): Boolean {
    return ContextCompat.checkSelfPermission(
        this,
        permission
    ) == PackageManager.PERMISSION_GRANTED
}

fun Context.hasLocationPermission(): Boolean {
    return hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)
}

fun ComponentActivity.checkLocationPermissionFlow(
    onLaunchRequest: () -> Unit,
    onShowRationale: () -> Unit
): Boolean {
    val hasPermission = hasLocationPermission()

    if (hasPermission) {
        return true
    }

    if (shouldShowLocationPermissionRationale()) {
        onShowRationale()
    } else {
        onLaunchRequest()
    }
    return false
}
