package com.scmobile.cartcounter.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.scmobile.cartcounter.R
import androidx.compose.ui.unit.sp


val Anton = FontFamily(
    Font(R.font.anton)
)

val Typography = Typography(
    displayLarge = TextStyle(
        fontFamily = Anton,
        fontSize = 56.sp
    ),
    headlineLarge = TextStyle(
        fontFamily = Anton,
        fontSize = 40.sp
    ),
    titleLarge = TextStyle(
        fontFamily = Anton,
        fontSize = 28.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = Anton,
        fontSize = 22.sp
    ),
    labelLarge = TextStyle(
        fontFamily = Anton,
        fontSize = 22.sp
    )
)
