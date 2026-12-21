package com.minjun.englishquest.ui.screens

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
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.UserProgressState
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange

@Composable
fun HomeScreen(
    state: UserProgressState,
    onStartLesson: (day: Int, role: SpeakingRole) -> Unit,
    onOpenStudyGuide: (day: Int) -> Unit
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
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. 파트너 드래곤 성장 헤더 카드
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(listOf(QuestDeepBlue, QuestBlue, Color(0xFF42A5F5)))
                        )
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.22f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = stage.emoji, fontSize = 40.sp)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "민준이의 파트너",
                                    fontSize = 13.sp,
                                    color = Color.White.copy(alpha = 0.85f)
                                )
                                Text(
                                    text = stage.stageName,
                                    fontSize = 21.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )
                                Text(
                                    text = stage.description,
                                    fontSize = 13.sp,
                                    color = Color.White.copy(alpha = 0.9f),
                                    maxLines = 2
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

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
                                text = "⭐ 경험치 ${state.totalXp} XP",
                                color = Color(0xFFFFF59D),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Text(
                                text = if (nextXp != null) "다음 진화까지 ${nextXp - state.totalXp} XP" else "최종 진화 달성! 👑",
                                color = Color.White.copy(alpha = 0.9f),
                                fontSize = 12.sp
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
                            trackColor = Color.White.copy(alpha = 0.28f)
                        )
                    }
                }
            }
        }

        // 2. 핵심 통계 스트립
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatMiniCard(
                    modifier = Modifier.weight(1f),
                    emoji = "🔥",
                    value = "${state.currentStreak}일",
                    label = "연속 출석"
                )
                StatMiniCard(
                    modifier = Modifier.weight(1f),
                    emoji = "📅",
                    value = "${state.attendedDaysCount}/30",
                    label = "방학 출석"
                )
                StatMiniCard(
                    modifier = Modifier.weight(1f),
                    emoji = "🗣️",
                    value = "${state.totalSentencesSpoken}",
                    label = "말한 문장"
                )
            }
        }

        // 3. 오늘의 추천 미션 대형 카드
        item {
            TodayMissionCard(
                lesson = recommendedDay,
                progress = recommendedProgress,
                onStartRoleB = { onStartLesson(recommendedDay.day, SpeakingRole.APP_A_USER_B) },
                onStartRoleA = { onStartLesson(recommendedDay.day, SpeakingRole.USER_A_APP_B) },
                onOpenStudyGuide = { onOpenStudyGuide(recommendedDay.day) }
            )
        }

        // 4. 30일 탐험 지도 (주차별)
        item {
            Text(
                text = "🗺️ 30일 방학 영어 탐험 지도",
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 6.dp)
            )
        }

        weekGroups.forEach { (week, days) ->
            val weekTitle = when (week) {
                1 -> "1주차 · 새 학년, 새 친구와 인사하기"
                2 -> "2주차 · 민준이의 신나는 하루와 취미"
                3 -> "3주차 · 우리 집과 동네 탐험"
                else -> "4주차 & 파이널 · 가족, 동물, 꿈 그리고 졸업전"
            }
            item {
                Text(
                    text = weekTitle,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = QuestDeepBlue,
                    modifier = Modifier.padding(top = 4.dp, bottom = 2.dp)
                )
            }
            items(days, key = { it.day }) { lesson ->
                val dayProg = state.dayProgressMap[lesson.day]
                DayQuestRowCard(
                    lesson = lesson,
                    progress = dayProg,
                    isRecommended = lesson.day == recommendedDayNum,
                    onClick = {
                        val nextRole = if (dayProg?.completedRoleB == true && !dayProg.completedRoleA) {
                            SpeakingRole.USER_A_APP_B
                        } else {
                            SpeakingRole.APP_A_USER_B
                        }
                        onStartLesson(lesson.day, nextRole)
                    }
                )
            }
        }
    }
}

@Composable
private fun StatMiniCard(
    modifier: Modifier,
    emoji: String,
    value: String,
    label: String
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 20.sp)
            Text(
                text = value,
                fontSize = 17.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun TodayMissionCard(
    lesson: LessonDay,
    progress: DayProgress?,
    onStartRoleB: () -> Unit,
    onStartRoleA: () -> Unit,
    onOpenStudyGuide: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = QuestGold
                ) {
                    Text(
                        text = "오늘의 미션 · DAY ${lesson.day}",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF3E2723),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(text = lesson.badgeEmoji, fontSize = 26.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = lesson.title,
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF1A233A)
            )
            Text(
                text = lesson.subtitle,
                fontSize = 14.sp,
                color = Color(0xFF546E7A)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RoleStatusChip(
                    label = "1차전 (민준=B)",
                    done = progress?.completedRoleB == true
                )
                RoleStatusChip(
                    label = "2차전 (역할바꿔 A)",
                    done = progress?.completedRoleA == true
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onStartRoleB,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "B역할 대화",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(
                    onClick = onStartRoleA,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = QuestMint)
                ) {
                    Icon(Icons.Rounded.SwapHoriz, contentDescription = null)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "A역할 체인지",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            OutlinedButton(
                onClick = onOpenStudyGuide,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text(
                    text = "📖 DAY ${lesson.day} 단어 · 문법 미리 보기",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = QuestDeepBlue
                )
            }
        }
    }
}

@Composable
private fun RoleStatusChip(label: String, done: Boolean) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = if (done) Color(0xFFE8F5E9) else Color(0xFFEFEFEF)
    ) {
        Text(
            text = if (done) "✅ $label" else "⬜ $label",
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (done) QuestGreen else Color(0xFF616161),
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        )
    }
}

@Composable
private fun DayQuestRowCard(
    lesson: LessonDay,
    progress: DayProgress?,
    isRecommended: Boolean,
    onClick: () -> Unit
) {
    val stars = progress?.stars ?: 0
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isRecommended) Color(0xFFEBF5FF) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isRecommended) 3.dp else 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when {
                            progress?.isFullyCompleted == true -> Color(0xFFE8F5E9)
                            isRecommended -> Color(0xFFD6EAFF)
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
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (isRecommended) QuestBlue else QuestOrange
                    )
                    if (progress?.isFullyCompleted == true) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "A·B 완료",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestGreen
                        )
                    }
                }
                Text(
                    text = lesson.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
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
                    text = "⭐".repeat(stars) + "☆".repeat(3 - stars),
                    fontSize = 14.sp
                )
            }
        }
    }
}
