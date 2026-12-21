package com.minjun.englishquest.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.model.DayProgress
import com.minjun.englishquest.model.LessonDay
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.model.UserProgressState
import com.minjun.englishquest.ui.components.BouncingGameEmoji
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestElectric
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange
import com.minjun.englishquest.ui.theme.QuestPurple

@Composable
fun HomeScreen(
    state: UserProgressState,
    onStartQuest: (day: Int, stage: QuestStage) -> Unit,
    onTapPartner: () -> Unit
) {
    val stage = ProgressionEngine.partnerStageForXp(state.totalXp)
    val nextXp = ProgressionEngine.nextStageXp(state.totalXp)
    val recommendedDayNum = ProgressionEngine.nextRecommendedDay(state)
    val recommendedDay = CurriculumData.getDay(recommendedDayNum)
    val recommendedProgress = state.dayProgressMap[recommendedDayNum]

    val weekGroups = CurriculumData.allDays.groupBy { it.week }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. 아케이드 게임 스타일 상단 플레이어 HUD 카드
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(QuestDeepBlue, QuestBlue, QuestPurple))
                        )
                        .padding(16.dp)
                ) {
                    Column {
                        // 레벨 / 코인 / PERFECT 트로피 HUD 바
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            HudPill("Lv.${state.playerLevel}", Color(0xFF00E5FF), Color(0xFF0D1B2A))
                            HudPill("🪙 ${state.totalCoins}", QuestGold, Color(0xFF261C00))
                            HudPill("🔥 ${state.currentStreak}일", QuestOrange, Color.White)
                            Spacer(modifier = Modifier.weight(1f))
                            HudPill("👑 ${state.perfectDaysCount}/30", QuestGreen, Color.White)
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(76.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.2f))
                                    .clickable(onClick = onTapPartner),
                                contentAlignment = Alignment.Center
                            ) {
                                BouncingGameEmoji(emoji = stage.emoji, fontSizeSp = 42)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "민준이의 게임 파트너 (터치해 봐요!)",
                                    fontSize = 11.sp,
                                    color = Color(0xFFB3E5FC),
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = stage.stageName,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    text = stage.description,
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.9f),
                                    maxLines = 2
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        val progressFraction = if (nextXp != null) {
                            val base = stage.minXp
                            ((state.totalXp - base).toFloat() / (nextXp - base).coerceAtLeast(1).toFloat())
                                .coerceIn(0f, 1f)
                        } else {
                            1f
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "⚡ XP ${state.totalXp}",
                                color = QuestGold,
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp
                            )
                            Text(
                                text = if (nextXp != null) "다음 진화까지 ${nextXp - state.totalXp} XP" else "전설 최종 진화 완료! 👑",
                                color = Color.White.copy(alpha = 0.92f),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { progressFraction },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(10.dp)
                                .clip(RoundedCornerShape(6.dp)),
                            color = QuestGold,
                            trackColor = Color.White.copy(alpha = 0.25f)
                        )
                    }
                }
            }
        }

        // 2. 오늘의 4단계 퀘스트 배틀 카드
        item {
            TodayQuestArcadeCard(
                lesson = recommendedDay,
                progress = recommendedProgress,
                onStartStage = { st -> onStartQuest(recommendedDay.day, st) }
            )
        }

        // 3. 30일 게임 월드 스테이지 맵
        item {
            Text(
                text = "🗺️ 30일 게임 영어 월드 맵 (4단계 올클리어 = PERFECT!)",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestDeepBlue,
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        weekGroups.forEach { (week, days) ->
            val weekTitle = when (week) {
                1 -> "🧱 WORLD 1 · 로블록스 & 폴가이즈 어드벤처"
                2 -> "⭐ WORLD 2 · 브롤스타즈 배틀 아레나"
                3 -> "👑 WORLD 3 · 폴가이즈 파티 & 아이템 상점"
                else -> "🚀 WORLD 4 & FINAL · 펫 시뮬 · 게임 개발자 · 그랜드 파이널"
            }
            item {
                Text(
                    text = weekTitle,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = QuestPurple,
                    modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                )
            }
            items(days, key = { it.day }) { lesson ->
                val dayProg = state.dayProgressMap[lesson.day]
                DayArcadeRowCard(
                    lesson = lesson,
                    progress = dayProg,
                    isRecommended = lesson.day == recommendedDayNum,
                    onClick = {
                        val nextStage = when {
                            dayProg == null || !dayProg.stage1Done -> QuestStage.STAGE_1_BRIEFING
                            !dayProg.stage2Done -> QuestStage.STAGE_2_SPEAKING
                            !dayProg.stage3TypingDone -> QuestStage.STAGE_3_TYPING
                            !dayProg.stage4ScrambleDone -> QuestStage.STAGE_4_SCRAMBLE
                            else -> QuestStage.STAGE_1_BRIEFING
                        }
                        onStartQuest(lesson.day, nextStage)
                    }
                )
            }
        }
    }
}

@Composable
private fun HudPill(text: String, bg: Color, fg: Color) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = bg
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            color = fg,
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun TodayQuestArcadeCard(
    lesson: LessonDay,
    progress: DayProgress?,
    onStartStage: (QuestStage) -> Unit
) {
    val nextStage = when {
        progress == null || !progress.stage1Done -> QuestStage.STAGE_1_BRIEFING
        !progress.stage2Done -> QuestStage.STAGE_2_SPEAKING
        !progress.stage3TypingDone -> QuestStage.STAGE_3_TYPING
        !progress.stage4ScrambleDone -> QuestStage.STAGE_4_SCRAMBLE
        else -> QuestStage.STAGE_1_BRIEFING
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(2.dp, QuestGold),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(shape = RoundedCornerShape(10.dp), color = QuestGold) {
                    Text(
                        text = "⚡ 오늘의 퀘스트 · DAY ${lesson.day}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF261C00),
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Surface(shape = RoundedCornerShape(10.dp), color = Color(0xFFE8EAF6)) {
                    Text(
                        text = "${lesson.badgeEmoji} ${lesson.gameTag}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestPurple,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                if (progress?.isPerfect == true) {
                    Text("👑 PERFECT", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = QuestOrange)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = lesson.title,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestDeepBlue
            )
            Text(
                text = lesson.subtitle,
                fontSize = 13.sp,
                color = Color(0xFF546E7A)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 4단계 원터치 미니 스테이지 칩
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                QuestStage.entries.forEach { st ->
                    val done = when (st) {
                        QuestStage.STAGE_1_BRIEFING -> progress?.stage1Done == true
                        QuestStage.STAGE_2_SPEAKING -> progress?.stage2Done == true
                        QuestStage.STAGE_3_TYPING -> progress?.stage3TypingDone == true
                        QuestStage.STAGE_4_SCRAMBLE -> progress?.stage4ScrambleDone == true
                    }
                    Surface(
                        onClick = { onStartStage(st) },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        color = if (done) Color(0xFFE8F5E9) else Color(0xFFF1F5FF),
                        border = if (st == nextStage) BorderStroke(1.5.dp, QuestBlue) else null
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 7.dp, horizontal = 2.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = if (done) "✅" else st.emoji, fontSize = 15.sp)
                            Text(
                                text = "${st.number}단계",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (done) QuestGreen else QuestDeepBlue
                            )
                            Text(
                                text = st.shortTitle,
                                fontSize = 9.sp,
                                color = Color(0xFF607D8B),
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { onStartStage(nextStage) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "${nextStage.number}단계 (${nextStage.shortTitle}) 플레이 시작! 🚀",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

@Composable
private fun DayArcadeRowCard(
    lesson: LessonDay,
    progress: DayProgress?,
    isRecommended: Boolean,
    onClick: () -> Unit
) {
    val stageCount = progress?.completedStageCount ?: 0
    val isPerfect = progress?.isPerfect == true

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                isPerfect -> Color(0xFFFFFBE6)
                isRecommended -> Color(0xFFEBF3FF)
                else -> Color.White
            }
        ),
        border = when {
            isPerfect -> BorderStroke(1.5.dp, QuestGold)
            isRecommended -> BorderStroke(1.5.dp, QuestElectric)
            else -> null
        },
        elevation = CardDefaults.cardElevation(defaultElevation = if (isRecommended || isPerfect) 3.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 11.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when {
                            isPerfect -> QuestGold.copy(alpha = 0.25f)
                            isRecommended -> Color(0xFFD6E4FF)
                            else -> Color(0xFFF3F6FA)
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(text = lesson.badgeEmoji, fontSize = 24.sp)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "DAY ${lesson.day}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestBlue
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = Color(0xFFEDE7F6)
                    ) {
                        Text(
                            text = lesson.gameTag,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestPurple,
                            modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                        )
                    }
                    if (isPerfect) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "👑 PERFECT",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestOrange
                        )
                    }
                }
                Text(
                    text = lesson.title,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = lesson.subtitle,
                    fontSize = 12.sp,
                    color = Color(0xFF607D8B),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$stageCount/4 단계",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isPerfect) QuestGreen else QuestBlue
                )
                Text(
                    text = "⭐".repeat(progress?.stars ?: 0) + "☆".repeat(3 - (progress?.stars ?: 0)),
                    fontSize = 12.sp
                )
            }
        }
    }
}
