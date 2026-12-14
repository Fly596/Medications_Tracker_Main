package com.galeria.medicationstracker.core.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

val gPrimary = Color(0xFF0772de)
val gPrimarybackground = Color(0xffffffff)
val gSecondarybackground = Color(0xffF0F0F2)
val gSurface = Color(0xffF0F0F2)
val gPrimarytext = Color(0xff000000)
val gSecondarytext = Color(0xff787880)
val gDisabledtext = Color(0xFFBDBDBF)
val gSeparator = Color(0x56545456)
val gOpaqueSeparator = Color(0xFFC6C6C8)

// system
val gblack = Color(0xff000000)
val gwhite = Color(0xffffffff)
val gred = Color(0xfff20505)
val ggreen = Color(0xff05f299)
val gyellow = Color(0xfff2bf05)
val gtransparent = Color(0x00ffffff)

// Primary: строгий, глубокий синий (Linear/iOS-style)
val primary400 = Color(0xFF2E82F5)
val primary500 = Color(0xFF166CE5)
val primary600 = Color(0xFF0F54B8)
val primaryTinted = Color(0x1A166CE5) // 10% альфа для бейджей и чипов
val primaryLight = Color(0xFFEDF4FE)  // мягкая подложка активных элементов

// Secondary: сбалансированный нейтральный шалфейный тон (Health/Clinical Minimal)
val secondary400 = Color(0xFF5B7A75)
val secondary500 = Color(0xFF486460)
val secondary600 = Color(0xFF374E4A)
val secondaryTinted = Color(0x1A486460)
val secondaryLight = Color(0xFFEEF3F2)

// Fills & Controls (чистые нейтральные тона с прозрачностью)
val primaryFill = Color(0x331E2022)   // Слайдеры, неактивные треки
val secondaryFill = Color(0x1F1E2022) // Треки свитчей, селекторы
val tertiaryFill = Color(0x0D1E2022)  // Поля ввода, чипы

// Surfaces & Backgrounds (светлая тема: чистые, воздушные слои)
val primaryBackground = Color(0xFFFFFFFF)
val secondaryBackground = Color(0xFFF7F8FA)
val tertiaryBackground = Color(0xFFEEF0F4)

// Grouped Containers (Light)
val primaryBackgroundGrouped = Color(0xFFF7F8FA)
val secondaryBackgroundGrouped = Color(0xFFFFFFFF)
val tertiaryBackgroundGrouped = Color(0xFFEEF0F4)

// Surfaces & Backgrounds (тёмная тема: глубокий серый графит вместо чистого #000)
val primaryBackgroundDark = Color(0xFF121315)
val secondaryBackgroundDark = Color(0xFF1B1D20)
val tertiaryBackgroundDark = Color(0xFF24272B)

// Grouped Containers (Dark)
val primaryGroupedBackgroundDark = Color(0xFF1B1D20)
val secondaryGroupedBackgroundDark = Color(0xFF121315)
val tertiaryGroupedBackgroundDark = Color(0xFF24272B)

// Typography (Light): мягкий глубокий графит вместо едкого #000000
val primaryLabel = Color(0xFF1C1D1F)
val secondaryLabel = Color(0xFF6B7280)
val tertiaryLabel = Color(0xFF9CA3AF)

// Typography (Dark): мягкий молочный белый
val primaryLabelDark = Color(0xFFF3F4F6)
val secondaryLabelDark = Color(0xFF9CA3AF)
val tertiaryLabelDark = Color(0xFF6B7280)

// Separators & Borders (микро-границы)
val separator = Color(0x141C1D1F)
val opaqueSeparator = Color(0xFFE5E7EB)

// Functional & Semantic (чистые, приглушённые сигнальные цвета)
val sysError = Color(0xFFDC3545)
val sysWarning = Color(0xFFE67E22)
val sysSuccess = Color(0xFF2E7D32)
val sysWhite = Color(0xFFFFFFFF)
val sysBlack = Color(0xFF121315)
val sysTransparent = Color(0x00000000)

@Immutable
data class MedTrackerColors(
    val primary400: Color,
    val primary500: Color,
    val primary600: Color,
    val primaryLight: Color,
    val primaryTinted: Color,
    val secondary400: Color,
    val secondary500: Color,
    val secondary600: Color,
    val secondaryLight: Color,
    val secondaryTinted: Color,
    val primaryFill: Color, // for thin and small shapes, such as slider's track.
    val secondaryFill: Color, // for medium-size shapes, such as the background of a switch.
    val tertiaryFill: Color, // for large shapes, such as input fields, search bars, or buttons.
    val primaryBackground: Color,
    val secondaryBackground: Color,
    val tertiaryBackground: Color,
    // Containers.
    val primaryBackgroundGrouped: Color,
    val secondaryBackgroundGrouped: Color,
    val tertiaryBackgroundGrouped: Color,
    val primaryBackgroundDark: Color,
    val secondaryBackgroundDark: Color,
    val tertiaryBackgroundDark: Color,
    // Containers.
    val primaryGroupedBackgroundDark: Color,
    val secondaryGroupedBackgroundDark: Color,
    val tertiaryGroupedBackgroundDark: Color,
    // typo.
    val primaryLabel: Color,
    val secondaryLabel: Color,
    val tertiaryLabel: Color,
    val primaryLabelDark: Color,
    val secondaryLabelDark: Color,
    val tertiaryLabelDark: Color,
    // Separators.
    val separator: Color,
    val opaqueSeparator: Color,
    // Functional colors.
    val sysError: Color,
    val sysWarning: Color,
    val sysSuccess: Color,
    val sysWhite: Color,
    val sysBlack: Color,
    val sysTransparent: Color,
)

fun MedTrackerColors.toMaterialColorScheme(): ColorScheme = lightColorScheme(
    primary = primary500,
    onPrimary = sysWhite,
    primaryContainer = primaryLight,
    onPrimaryContainer = primary600,
    secondary = secondary500,
    onSecondary = sysWhite,
    secondaryContainer = secondaryLight,
    onSecondaryContainer = secondary600,
    tertiary = secondary400,
    onTertiary = sysWhite,
    background = primaryBackground,
    onBackground = primaryLabel,
    surface = primaryBackground,
    onSurface = primaryLabel,
    surfaceVariant = secondaryBackground,
    onSurfaceVariant = secondaryLabel,
    outline = opaqueSeparator,
    outlineVariant = separator,
    error = sysError,
    onError = sysWhite,
)