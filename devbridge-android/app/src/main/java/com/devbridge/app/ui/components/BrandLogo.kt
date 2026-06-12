package com.devbridge.app.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun BrandLogo(size: Dp = 84.dp, assetPath: String = "file:///android_asset/logo.png") {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(assetPath)
            .crossfade(true)
            .build(),
        contentDescription = "DevBridge logo",
        modifier = Modifier.size(size)
    )
}
