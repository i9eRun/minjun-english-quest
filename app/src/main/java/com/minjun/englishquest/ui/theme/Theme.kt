package com.minjun.englishquest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val QuestBlue = Color(0xFF1E88E5)
val QuestDeepBlue = Color(0xFF1565C0)
val QuestGold = Color(0xFFFFB300)
val QuestMint = Color(0xFF26A69A)
val QuestGreen = Color(0xFF2E7D32)
val QuestOrange = Color(0xFFFB8C00)
val QuestCoral = Color(0xFFE53935)
val QuestSurface = Color(0xFFF5F9FF)
val QuestCard = Color(0xFFFFFFFF)

private val LightColors = lightColorScheme(
    primary = QuestBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6EAFF),
    onPrimaryContainer = Color(0xFF0D47A1),
    secondary = QuestGold,
    onSecondary = Color(0xFF263238),
    secondaryContainer = Color(0xFFFFF3C4),
    onSecondaryContainer = Color(0xFF5D4037),
    tertiary = QuestMint,
    onTertiary = Color.White,
    background = QuestSurface,
    onBackground = Color(0xFF1A233A),
    surface = QuestCard,
    onSurface = Color(0xFF1A233A),
    surfaceVariant = Color(0xFFE9F1FC),
    onSurfaceVariant = Color(0xFF455A64)
)

@Composable
fun MinjunEnglishQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
