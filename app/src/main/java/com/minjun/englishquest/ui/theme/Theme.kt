package com.minjun.englishquest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brawl Stars / Roblox 느낌의 선명하고 역동적인 게임 아케이드 컬러 팔레트
val QuestBlue = Color(0xFF2962FF)
val QuestDeepBlue = Color(0xFF0F1B4C)
val QuestElectric = Color(0xFF00B0FF)
val QuestPurple = Color(0xFF7C4DFF)
val QuestGold = Color(0xFFFFCA28)
val QuestGoldDark = Color(0xFFFF8F00)
val QuestMint = Color(0xFF00BFA5)
val QuestGreen = Color(0xFF00C853)
val QuestOrange = Color(0xFFFF6D00)
val QuestCoral = Color(0xFFFF1744)
val QuestSurface = Color(0xFFF0F4FF)
val QuestCard = Color(0xFFFFFFFF)

private val GameLightColors = lightColorScheme(
    primary = QuestBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD6E4FF),
    onPrimaryContainer = QuestDeepBlue,
    secondary = QuestGold,
    onSecondary = Color(0xFF261C00),
    secondaryContainer = Color(0xFFFFF3C4),
    onSecondaryContainer = Color(0xFF4E342E),
    tertiary = QuestPurple,
    onTertiary = Color.White,
    background = QuestSurface,
    onBackground = Color(0xFF101830),
    surface = QuestCard,
    onSurface = Color(0xFF101830),
    surfaceVariant = Color(0xFFE4ECFF),
    onSurfaceVariant = Color(0xFF435370)
)

@Composable
fun MinjunEnglishQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GameLightColors,
        content = content
    )
}
