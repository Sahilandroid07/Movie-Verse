package com.movieverse.theme_custom.color

import androidx.compose.ui.graphics.Color

class MovieColorScheme(
    val white: Color = MovieColor.white,
    val black: Color = MovieColor.black,
    val offBlue: Color = MovieColor.offBlue,
    val borderMedium: Color = MovieColor.borderMedium,
    val lightGreen: Color = MovieColor.lightGreen,
    val orange: Color = MovieColor.orange,
    val darkGrey: Color = MovieColor.darkGrey,
    val offWhite: Color = MovieColor.offWhite,
    val blue: Color = MovieColor.blue,
    val purple: Color = MovieColor.purple,
    val boldGreen: Color = MovieColor.boldGreen,
    val lightestGreen: Color = MovieColor.lightestGreen,
    val lightestRed: Color = MovieColor.lightestRed,
    val pinkishPurple: Color = MovieColor.pinkishPurple,
    val babyPink: Color = MovieColor.babyPink,
    val buttonGreen: Color = MovieColor.buttonGreen,
    val textError: Color = MovieColor.textError
)


object MovieColor {
    val white = Color(0xFFFFFFFF)
    val black = Color(0xFF000000)
    val offBlue = Color(0xFF74DAF3)
    val borderMedium = Color(0XFFE2E5DB)
    val lightGreen = Color(0XFFE3F7BB)
    val orange = Color(0xFFE2BC6F)
    val darkGrey = Color(0xFF3A3939)
    val offWhite = Color(0XFFF4F4F4)
    val blue = Color(0XFF2A55B4)
    val purple = Color(0XFF8B97F0)
    val boldGreen = Color(0XFFB3DA39)
    val lightestGreen = Color(0XFFECFDD2)
    val lightestRed = Color(0xFFF8A9C8)
    val pinkishPurple = Color(0XFFCAA7FC)
    val babyPink = Color(0XFFF3DCFE)
    val buttonGreen = Color(0XFF81D829)
    val textError = Color(0XEDF63E3E)
}

fun lightColorScheme(): MovieColorScheme = MovieColorScheme()