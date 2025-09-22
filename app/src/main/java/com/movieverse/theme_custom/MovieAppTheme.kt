package com.movieverse.theme_custom

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import com.movieverse.theme_custom.color.MovieColorScheme
import com.movieverse.theme_custom.color.lightColorScheme
import com.movieverse.theme_custom.shapes.MovieShapes
import com.movieverse.theme_custom.typography.MovieTypography

object MovieAppTheme {
    val colorScheme: MovieColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalColorScheme.current

    val typography: MovieTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalTypography.current

    val shapes: MovieShapes
        @Composable
        @ReadOnlyComposable
        get() = LocalShapes.current
}

internal val LocalColorScheme = staticCompositionLocalOf { lightColorScheme() }
internal val LocalTypography = staticCompositionLocalOf { MovieTypography() }
internal val LocalShapes = staticCompositionLocalOf { MovieShapes() }