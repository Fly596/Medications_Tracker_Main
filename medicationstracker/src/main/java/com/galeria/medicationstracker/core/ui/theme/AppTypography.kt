package com.galeria.medicationstracker.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val GTypography =
    GAppTypography(
        display1 =
            TextStyle(
                fontSize = 57.sp,
                fontWeight = FontWeight(400),
                fontFamily = FontFamily.Default,
                lineHeight = 64.sp,
            ), // Used for titles and headings that need to make a strong visual impact.
        display1Emphasized =
            TextStyle(
                fontSize = 57.sp,
                fontWeight = FontWeight(700),
                fontFamily = FontFamily.Default,
                lineHeight = 64.sp,
            ), // Used for titles and headings that need to make a strong visual impact.
        display2 =
            TextStyle(
                fontSize = 45.sp,
                fontWeight = FontWeight(400),
                fontFamily = FontFamily.Default,
                lineHeight = 52.sp,
                // color = Color.Black
            ),
        display2Emphasized =
            TextStyle(
                fontSize = 45.sp,
                fontWeight = FontWeight(700),
                fontFamily = FontFamily.Default,
                lineHeight = 52.sp,
                // color = Color.Black
            ),
        display3 =
            TextStyle(
                fontSize = 36.sp,
                fontWeight = FontWeight(400),
                fontFamily = FontFamily.Default,
                lineHeight = 44.sp,
                // color = Color.Black
            ),
        display3Emphasized = TextStyle(
            fontSize = 36.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            lineHeight = 44.sp,
            // color = Color.Black
        ),
        headlineLarge = TextStyle(
            fontSize = 32.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            lineHeight = 40.sp,
            // color = Color.Black
        ),
        headlineLargeEmphasized = TextStyle(
            fontSize = 32.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            lineHeight = 40.sp,
            // color = Color.Black
        ),
        headlineMedium = TextStyle(
            fontSize = 28.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            lineHeight = 36.sp,
            // color = Color.Black
        ),
        headlineMediumEmphasized = TextStyle(
            fontSize = 28.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            lineHeight = 36.sp,
            // color = Color.Black
        ),
        headlineSmall = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            lineHeight = 32.sp,
            // color = Color.Black
        ),
        headlineSmallEmphasized = TextStyle(
            fontSize = 24.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            lineHeight = 32.sp,
            // color = Color.Black
        ),
        title1 = TextStyle(
            fontSize = 22.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            lineHeight = 28.sp,
            // color = Color.Black
        ),
        title1Emphasized = TextStyle(
            fontSize = 22.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            lineHeight = 28.sp,
            // color = Color.Black
        ),
        title2 = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        title2Emphasized = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        title3 = TextStyle(
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        title3Emphasized = TextStyle(
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodyLarge = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodyLargeEmphasized = TextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodyMedium = TextStyle(
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodyMediumEmphasized = TextStyle(
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodySmall = TextStyle(
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        bodySmallEmphasized = TextStyle(
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelLarge = TextStyle(
            // button
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelLargeEmphasized = TextStyle(
            // button
            fontSize = 14.sp,
            lineHeight = 20.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelMedium = TextStyle(
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelMediumEmphasized = TextStyle(
            fontSize = 12.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelSmall = TextStyle(
            fontSize = 11.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(400),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
        labelSmallEmphasized = TextStyle(
            fontSize = 11.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight(700),
            fontFamily = FontFamily.Default,
            // color = Color.Black
        ),
    )

@Immutable
data class GAppTypography(
    val display1: TextStyle,
    val display1Emphasized: TextStyle,
    val display2: TextStyle,
    val display2Emphasized: TextStyle,
    val display3: TextStyle,
    val display3Emphasized: TextStyle,
    val headlineLarge: TextStyle,
    val headlineLargeEmphasized: TextStyle,
    val headlineMedium: TextStyle,
    val headlineMediumEmphasized: TextStyle,
    val headlineSmall: TextStyle,
    val headlineSmallEmphasized: TextStyle,
    val title1: TextStyle,
    val title1Emphasized: TextStyle,
    val title2: TextStyle,
    val title2Emphasized: TextStyle,
    val title3: TextStyle,
    val title3Emphasized: TextStyle,
    val bodyLarge: TextStyle,
    val bodyLargeEmphasized: TextStyle,
    val bodyMedium: TextStyle,
    val bodyMediumEmphasized: TextStyle,
    val bodySmall: TextStyle,
    val bodySmallEmphasized: TextStyle,
    val labelLarge: TextStyle,
    val labelLargeEmphasized: TextStyle,
    val labelMedium: TextStyle,
    val labelMediumEmphasized: TextStyle,
    val labelSmall: TextStyle,
    val labelSmallEmphasized: TextStyle,
)

fun GAppTypography.toMaterialTypography() = Typography(
    displayLarge = display1,
    displayMedium = display2,
    displaySmall = display3,
    headlineLarge = headlineLarge,
    headlineMedium = headlineLargeEmphasized,
    titleLarge = title1,
    titleMedium = title2,
    titleSmall = title3,
    bodyLarge = bodyLarge,
    bodyMedium = bodyMedium,
    bodySmall = bodySmall,
    labelLarge = labelLarge,
    labelMedium = labelMedium,
    labelSmall = labelSmall,
)
