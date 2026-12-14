package com.galeria.medicationstracker.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle

// TODO: shapes
val LocalMedTrackerColors = staticCompositionLocalOf {
    MedTrackerColors(
        primary400 = Color.Unspecified,
        primary500 = Color.Unspecified,
        primary600 = Color.Unspecified,
        primaryLight = Color.Unspecified,
        primaryTinted = Color.Unspecified,
        secondary400 = Color.Unspecified,
        secondary500 = Color.Unspecified,
        secondary600 = Color.Unspecified,
        secondaryLight = Color.Unspecified,
        secondaryTinted = Color.Unspecified,
        primaryFill = Color.Unspecified, // for thin and small shapes, such as slider's track.
        secondaryFill =
            Color.Unspecified, // for medium-size shapes, such as the background of a switch.
        tertiaryFill =
            Color.Unspecified, // for large shapes, such as input fields, search bars, or buttons.
        primaryBackground = Color.Unspecified,
        secondaryBackground = Color.Unspecified,
        tertiaryBackground = Color.Unspecified,
        primaryBackgroundGrouped = Color.Unspecified,
        secondaryBackgroundGrouped = Color.Unspecified,
        tertiaryBackgroundGrouped = Color.Unspecified,
        primaryBackgroundDark = Color.Unspecified,
        secondaryBackgroundDark = Color.Unspecified,
        tertiaryBackgroundDark = Color.Unspecified,
        primaryGroupedBackgroundDark = Color.Unspecified,
        secondaryGroupedBackgroundDark = Color.Unspecified,
        tertiaryGroupedBackgroundDark = Color.Unspecified,
        primaryLabel = Color.Unspecified,
        secondaryLabel = Color.Unspecified,
        tertiaryLabel = Color.Unspecified,
        primaryLabelDark = Color.Unspecified,
        secondaryLabelDark = Color.Unspecified,
        tertiaryLabelDark = Color.Unspecified,
        separator = Color.Unspecified,
        opaqueSeparator = Color.Unspecified,
        sysError = Color.Unspecified,
        sysWarning = Color.Unspecified,
        sysSuccess = Color.Unspecified,
        sysWhite = Color.Unspecified,
        sysBlack = Color.Unspecified,
        sysTransparent = Color.Unspecified,
    )
}
/*val LocalMedTrackerTypography = staticCompositionLocalOf {
    MedTrackerTypography(
        // Used for titles and headings that need to make a strong visual impact.
        largeTitle =
            TextStyle.Default, // Used for titles and headings that need to make a strong visual impact.
        title1 = TextStyle.Default,
        title2 = TextStyle.Default,
        title3 = TextStyle.Default,
        headline = TextStyle.Default,
        body = TextStyle.Default,
        callout = TextStyle.Default,
        subhead = TextStyle.Default,
        footnote = TextStyle.Default,
        caption1 = TextStyle.Default,
        caption2 = TextStyle.Default,
        largeTitleEmphasized =
            TextStyle.Default, // Used for titles and headings that need to make a strong visual impact.
        title1Emphasized = TextStyle.Default,
        title2Emphasized = TextStyle.Default,
        title3Emphasized = TextStyle.Default,
        headlineItalic = TextStyle.Default,
        bodyEmphasized = TextStyle.Default,
        calloutEmphasized = TextStyle.Default,
        subheadEmphasized = TextStyle.Default,
        footnoteEmphasized = TextStyle.Default,
        caption1Emphasized = TextStyle.Default,
        caption2Emphasized = TextStyle.Default,
    )
}*/

// region G
val LocalGAppTypography = staticCompositionLocalOf {
    GAppTypography(
        display1 = TextStyle.Default,
        display1Emphasized = TextStyle.Default,
        display2 = TextStyle.Default,
        display2Emphasized = TextStyle.Default,
        display3 = TextStyle.Default,
        display3Emphasized = TextStyle.Default,
        headlineLarge = TextStyle.Default,
        headlineLargeEmphasized = TextStyle.Default,
        headlineMedium = TextStyle.Default,
        headlineMediumEmphasized = TextStyle.Default,
        headlineSmall = TextStyle.Default,
        headlineSmallEmphasized = TextStyle.Default,
        title1 = TextStyle.Default,
        title1Emphasized = TextStyle.Default,
        title2 = TextStyle.Default,
        title2Emphasized = TextStyle.Default,
        title3 = TextStyle.Default,
        title3Emphasized = TextStyle.Default,
        bodyLarge = TextStyle.Default,
        bodyLargeEmphasized = TextStyle.Default,
        bodyMedium = TextStyle.Default,
        bodyMediumEmphasized = TextStyle.Default,
        bodySmall = TextStyle.Default,
        bodySmallEmphasized = TextStyle.Default,
        labelLarge = TextStyle.Default,
        labelLargeEmphasized = TextStyle.Default,
        labelMedium = TextStyle.Default,
        labelMediumEmphasized = TextStyle.Default,
        labelSmall = TextStyle.Default,
        labelSmallEmphasized = TextStyle.Default,
    )
}

val LocalGShapes = staticCompositionLocalOf {
    GShapesImmut(
        maxLarge = RoundedCornerShape(ZeroCornerSize),
        extraLarge = RoundedCornerShape(ZeroCornerSize),
        large = RoundedCornerShape(ZeroCornerSize),
        medium = RoundedCornerShape(ZeroCornerSize),
        small = RoundedCornerShape(ZeroCornerSize),
        extraSmall = RoundedCornerShape(ZeroCornerSize),
        circle = RoundedCornerShape(ZeroCornerSize),
        rectangle = RoundedCornerShape(ZeroCornerSize),
    )
}

// endregion

@Composable
fun MedTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val medTrackerColors = MedTrackerColors(
        primary400 = primary400,
        primary500 = primary500,
        primary600 = primary600,
        primaryLight = primaryLight,
        primaryTinted = primaryTinted,
        secondary400 = secondary400,
        secondary500 = secondary500,
        secondary600 = secondary600,
        secondaryLight = secondaryLight,
        secondaryTinted = secondaryTinted,
        primaryFill = primaryFill,
        secondaryFill = secondaryFill,
        tertiaryFill = tertiaryFill,
        primaryBackground = primaryBackground,
        secondaryBackground = secondaryBackground,
        tertiaryBackground = tertiaryBackground,
        primaryBackgroundGrouped = primaryBackgroundGrouped,
        secondaryBackgroundGrouped = secondaryBackgroundGrouped,
        tertiaryBackgroundGrouped = tertiaryBackgroundGrouped,
        primaryBackgroundDark = primaryBackgroundDark,
        secondaryBackgroundDark = secondaryBackgroundDark,
        tertiaryBackgroundDark = tertiaryBackgroundDark,
        primaryGroupedBackgroundDark = primaryGroupedBackgroundDark,
        secondaryGroupedBackgroundDark = secondaryGroupedBackgroundDark,
        tertiaryGroupedBackgroundDark = tertiaryGroupedBackgroundDark,
        primaryLabel = primaryLabel,
        secondaryLabel = secondaryLabel,
        tertiaryLabel = tertiaryLabel,
        primaryLabelDark = primaryLabelDark,
        secondaryLabelDark = secondaryLabelDark,
        tertiaryLabelDark = tertiaryLabelDark,
        separator = separator,
        opaqueSeparator = opaqueSeparator,
        sysError = sysError,
        sysWarning = sysWarning,
        sysSuccess = sysSuccess,
        sysWhite = sysWhite,
        sysBlack = sysBlack,
        sysTransparent = sysTransparent
    )
    /*val medTrackerColors =
        MedTrackerColors(
            primary400,
            primary500,
            primary600,
            primaryLight,
            primaryTinted,
            secondary400,
            secondary500,
            secondary600,
            secondaryLight,
            secondaryTinted,
            primaryFill,
            secondaryFill,
            tertiaryFill,
            primaryBackground,
            secondaryBackground,
            tertiaryBackground,
            primaryBackgroundGrouped,
            secondaryBackgroundGrouped,
            tertiaryBackgroundGrouped,
            primaryBackgroundDark,
            secondaryBackgroundDark,
            tertiaryBackgroundDark,
            primaryGroupedBackgroundDark,
            secondaryGroupedBackgroundDark,
            tertiaryGroupedBackgroundDark,
            primaryLabel,
            secondaryLabel,
            tertiaryLabel,
            primaryLabelDark,
            secondaryLabelDark,
            tertiaryLabelDark,
            separator,
            opaqueSeparator,
            sysError,
            sysWarning,
            sysSuccess,
            sysWhite,
            sysBlack,
            sysTransparent,
        )*/
    // val medTrackerTypography = AppTypography
    val gAppTypography = GTypography
    val gAppShapes = GShapes


    CompositionLocalProvider(
        LocalMedTrackerColors provides medTrackerColors,
        LocalGAppTypography provides gAppTypography,
        LocalGShapes provides gAppShapes,
        /* LocalMedTrackerTypography provides medTrackerTypography, */

    ) {
        MaterialTheme(
            colorScheme = medTrackerColors.toMaterialColorScheme(),
            typography = gAppTypography.toMaterialTypography(),
            shapes = gAppShapes.toMaterialShapes(),
            content = content,
        )
    }
}

object MedTrackerTheme {

    val colors: MedTrackerColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMedTrackerColors.current
    val typography: GAppTypography
        @Composable
        @ReadOnlyComposable
        get() = LocalGAppTypography.current
    val shapes: GShapesImmut
        @Composable
        @ReadOnlyComposable
        get() = LocalGShapes.current
}

val ButtonShape = RoundedCornerShape(percent = 50)
/*

// New theme
@Composable
fun GAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val gMedTrackerColors =
        GMedTrackerColors(
            gPrimary,
            gPrimarybackground,
            gSecondarybackground,
            gSurface,
            gPrimarytext,
            gSecondarytext,
            gDisabledtext,
            gSeparator,
            gOpaqueSeparator,
            gblack,
            gwhite,
            gred,
            ggreen,
            gyellow,
            gtransparent,
        )
    val gAppTypography = GTypography
    val gAppShapes = GShapes


    CompositionLocalProvider(
        LocalGColors provides gMedTrackerColors,
        LocalGAppTypography provides gAppTypography,
        LocalGShapes provides gAppShapes,
        content = content,
    )
}

object GAppTheme {

    val colors: GMedTrackerColors
        @Composable get() = LocalGColors.current
    val typography: GAppTypography
        @Composable get() = LocalGAppTypography.current
    val shapes: GShapesImmut
        @Composable get() = LocalGShapes.current
}*/
