package com.example.todolistproject.presentation.state

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.material3.Typography as MaterialTypography
enum class ErrorMessageSize(val headerTextStyle: @Composable (MaterialTypography) -> TextStyle, val bodyTextStyle: @Composable (MaterialTypography) -> TextStyle) {
    Small({ it.bodyMedium}, {it.bodySmall}),
    Medium({ it.titleMedium}, {it.bodyMedium}),
    Large({ it.headlineMedium}, {it.titleLarge})
}