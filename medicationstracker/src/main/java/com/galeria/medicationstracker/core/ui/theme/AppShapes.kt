package com.galeria.medicationstracker.core.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Immutable
data class GShapesImmut(
    val maxLarge: RoundedCornerShape,
    val extraLarge: RoundedCornerShape,
    val large: RoundedCornerShape,
    val medium: RoundedCornerShape,
    val small: RoundedCornerShape,
    val extraSmall: RoundedCornerShape,
    val circle: RoundedCornerShape,
    val rectangle: Shape,
)

val GShapes = GShapesImmut(
    maxLarge = RoundedCornerShape(100.dp),
    extraLarge = RoundedCornerShape(32.dp),
    large = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(4.dp),
    extraSmall = RoundedCornerShape(2.dp),
    circle = CircleShape,
    rectangle = RectangleShape,
)

fun GShapesImmut.toMaterialShapes() = Shapes(
    extraLarge = extraLarge,
    large = large,
    medium = medium,
    small = small,
    extraSmall = extraSmall,
)