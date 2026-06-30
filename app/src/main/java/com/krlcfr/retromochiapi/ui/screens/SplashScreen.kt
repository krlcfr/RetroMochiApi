package com.krlcfr.retromochiapi.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import coil.ImageLoader
import coil.compose.LocalImageLoader
import coil.compose.rememberAsyncImagePainter
import coil.decode.GifDecoder
import kotlinx.coroutines.delay

private const val duracion_pantalla = 2900L

@Composable
fun SplashScreen(
    onSplashFinished: () -> Unit
) {
    val context = LocalContext.current

    val gifImageLoader = remember {
        ImageLoader.Builder(context)
            .components { add(GifDecoder.Factory()) }
            .build()
    }

    var mostrandoPrimera by remember { mutableStateOf(true) }

    CompositionLocalProvider(LocalImageLoader provides gifImageLoader) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            if (mostrandoPrimera) {
                Image(
                    painter = rememberAsyncImagePainter("file:///android_asset/pantalla1.gif"),
                    contentDescription = "Pantalla de inicio",
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { mostrandoPrimera = false },
                    contentScale = ContentScale.Fit
                )
            } else {
                Image(
                    painter = rememberAsyncImagePainter("file:///android_asset/pantalla2.gif"),
                    contentDescription = "Animacion de transicion",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )

                LaunchedEffect(Unit) {
                    delay(duracion_pantalla)
                    onSplashFinished()
                }
            }
        }
    }
}
