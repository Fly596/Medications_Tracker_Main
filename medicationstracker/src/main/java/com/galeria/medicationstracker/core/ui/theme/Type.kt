package com.galeria.medicationstracker.core.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Set of Material typography styles to start with
val Typography =
    Typography(
        bodyLarge =
            TextStyle(
                fontFamily = FontFamily.Default,
                fontWeight = FontWeight.Normal,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                letterSpacing = 0.5.sp,
            ),
        /* Other default text styles to override
        titleLarge = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Normal,
            fontSize = 22.sp,
            lineHeight = 28.sp,
            letterSpacing = 0.sp
        ),
        labelSmall = TextStyle(
            fontFamily = FontFamily.Default,
            fontWeight = FontWeight.Medium,
            fontSize = 11.sp,
            lineHeight = 16.sp,
            letterSpacing = 0.5.sp
        )
        */
    )
/*

@Immutable
data class MedTrackerTypography(
    val largeTitle:
    TextStyle, // Used for titles and headings that need to make a strong visual impact.
    val largeTitleEmphasized: TextStyle,
    val title1:
    TextStyle, // A major section heading, often used for top-level content within a page or screen.
    val title1Emphasized:
    TextStyle, // A major section heading, often used for top-level content within a page or screen.
    val title2:
    TextStyle, // A secondary heading, used to introduce subsections or groups of related content.
    val title2Emphasized:
    TextStyle, // A secondary heading, used to introduce subsections or groups of related content.
    val title3: TextStyle, // A tertiary heading, used to organize content within a subsection.
    val title3Emphasized:
    TextStyle, // A tertiary heading, used to organize content within a subsection.
    // Body Text and Related Styles.
    val headline:
    TextStyle, // A short, attention-grabbing piece of text, often used for promotional or
    // call-to-action purposes.
    val headlineItalic:
    TextStyle, // A short, attention-grabbing piece of text, often used for promotional or
    // call-to-action purposes.
    val body:
    TextStyle, // The main content of a page or screen, used for paragraphs and blocks of text.
    val bodyEmphasized:
    TextStyle, // The main content of a page or screen, used for paragraphs and blocks of text.
    val callout:
    TextStyle, // Text that highlights important information or provides additional context.
    val calloutEmphasized:
    TextStyle, // Text that highlights important information or provides additional context.
    val subhead:
    TextStyle, // A smaller heading used to introduce a paragraph or section within the body
    // content.
    val subheadEmphasized:
    TextStyle, // A smaller heading used to introduce a paragraph or section within the body
    // content.
    val footnote:
    TextStyle, // Small-sized text typically placed at the bottom of a page or screen for additional
    // information or credits.
    val footnoteEmphasized:
    TextStyle, // Small-sized text typically placed at the bottom of a page or screen for additional
    // information or credits.
    val caption1:
    TextStyle, // Descriptive text accompanying an image or graphic, often placed below the visual
    // content.
    val caption1Emphasized:
    TextStyle, // Descriptive text accompanying an image or graphic, often placed below the visual
    // content.
    val caption2:
    TextStyle, // Smaller caption text, used for additional details or metadata related to an image
    // or graphic.
    val caption2Emphasized:
    TextStyle, // Smaller caption text, used for additional details or metadata related to an image
    // or graphic.
)
*/

/*
val AppTypography =
    MedTrackerTypography(
        largeTitle = // display large
            TextStyle(
                fontSize = 57.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 64.sp,
            ), // Used for titles and headings that need to make a strong visual impact.
        largeTitleEmphasized =
            TextStyle(
                fontSize = 57.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Default,
                lineHeight = 64.sp,
            ), // Used for titles and headings that need to make a strong visual impact.
        title1 =
            // Display Medium
            TextStyle(
                fontSize = 45.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 52.sp,
                // color = Color.Black
            ),
        title1Emphasized =
            // Display Medium
            TextStyle(
                fontSize = 45.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Default,
                lineHeight = 52.sp,
                // color = Color.Black
            ),
        title2 =
            TextStyle(
                fontSize = 36.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 44.sp,
                // color = Color.Black
            ),
        title2Emphasized =
            TextStyle(
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Default,
                lineHeight = 28.sp,
                // color = Color.Black
            ),
        title3 =
            TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 25.sp,
                // color = Color.Black
            ),
        title3Emphasized =
            TextStyle(
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 25.sp,
                // color = Color.Black
            ),
        headline =
            TextStyle(
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 36.sp,
                // color = Color.Black
            ),
        headlineItalic =
            TextStyle(
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
                fontStyle = FontStyle.Italic,
                fontFamily = FontFamily.Default,
                lineHeight = 36.sp,
                // color = Color.Black
            ),
        body =
            TextStyle(
                fontSize = 17.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 22.sp,
                // color = Color.Black
            ),
        bodyEmphasized =
            TextStyle(
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 22.sp,
                // color = Color.Black
            ),
        callout =
            TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 21.sp,
                // color = Color.Black
            ),
        calloutEmphasized =
            TextStyle(
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 21.sp,
                // color = Color.Black
            ),
        subhead =
            TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 20.sp,
                // color = Color.Black
            ),
        subheadEmphasized =
            TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 20.sp,
                // color = Color.Black
            ),
        footnote =
            TextStyle(
                fontSize = 13.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 18.sp,
                // color = Color.Black
            ),
        footnoteEmphasized =
            TextStyle(
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 18.sp,
                // color = Color.Black
            ),
        caption1 =
            TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 16.sp,
                // color = Color.Black
            ),
        caption1Emphasized =
            TextStyle(
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.Default,
                lineHeight = 16.sp,
                // color = Color.Black
            ),
        caption2 =
            TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.Normal,
                fontFamily = FontFamily.Default,
                lineHeight = 13.sp,
                // color = Color.Black
            ),
        caption2Emphasized =
            TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.Default,
                lineHeight = 13.sp,
                // color = Color.Black
            ),
    )
*/

