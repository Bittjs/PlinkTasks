package com.example.plinktasks.ui.theme

import androidx.compose.ui.graphics.Color

data class AppThemeColors(
    val bgStart: Color,
    val bgEnd: Color,
    val taskBg: Color,
    val actionElement: Color,
    val buttonBg: Color,
    val completedBg: Color,
    val menuActive: Color
)

val DefaultTheme = AppThemeColors(
    bgStart = Color(0xCC27058E), bgEnd = Color(0xFF042567),
    taskBg = Color(0xD99AA3FF), actionElement = Color(0xA19506A2),
    buttonBg = Color(0xD99AA3FF), completedBg = Color(0xFF9000FF),
    menuActive = Color(0xFFE91E63)
)

val DarkTheme = DefaultTheme.copy(
    bgStart = Color(0xFF121212),
    bgEnd = Color(0xFF000000),
    taskBg = Color(0xFF333333),
    actionElement = Color(0xFF555555),
    buttonBg = Color(0xFF333333),     // Исправлено: теперь не фиолетовый
    completedBg = Color(0xFF222222)   // Исправлено: теперь не фиолетовый
)

val GreenTheme = DefaultTheme.copy(
    bgStart = Color(0xFF004D40),
    bgEnd = Color(0xFF00251A),
    taskBg = Color(0xFF80CBC4),
    actionElement = Color(0xFF00897B),
    buttonBg = Color(0xFF80CBC4),     // Исправлено: теперь не фиолетовый
    completedBg = Color(0xFF004D40)   // Исправлено: теперь не фиолетовый
)

val availableThemes = listOf(DefaultTheme, DarkTheme, GreenTheme)