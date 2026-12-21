package com.minjun.englishquest.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.minjun.englishquest.model.RewardSummary
import com.minjun.englishquest.ui.components.BouncingGameEmoji
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestPurple
import kotlin.math.sin

@Composable
fun RewardCelebrationDialog(
    summary: RewardSummary,
    onNextDayOrContinue: () -> Unit,
    onCloseToHome: () -> Unit
) {
    Dialog(
        onDismissRequest = onCloseToHome,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        if (summary.isPerfectClear) {
                            listOf(QuestDeepBlue, QuestPurple, Color(0xFFFF8F00))
                        } else {
                            listOf(QuestDeepBlue, QuestBlue, Color(0xFF00BFA5))
                        }
                    )
                )
        ) {
            ConfettiOverlay()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                BouncingGameEmoji(
                    emoji = if (summary.isPerfectClear) "👑🏆👑" else "🎉⭐🎉",
                    fontSizeSp = 54
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (summary.isPerfectClear) {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = QuestGold
                    ) {
                        Text(
                            text = "★ PERFECT CLEAR! ★",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1A1200),
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 6.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                Text(
                    text = when {
                        summary.is30DayGraduated -> "30일 올 클리어!\n민준이는 그랜드 챔피언!"
                        summary.isPerfectClear -> "4단계 모두 격파!\n퍼펙트야 민준아! 🔥"
                        else -> "스테이지 클리어!\n정말 멋져 민준아!"
                    },
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 34.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (summary.isPerfectClear) {
                                "DAY ${summary.day} · 1~4단계 PERFECT 달성!"
                            } else {
                                "DAY ${summary.day} · ${summary.stageCompleted.number}단계 (${summary.stageCompleted.shortTitle}) 클리어!"
                            },
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestBlue
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "⭐".repeat(summary.starsAfter) + "☆".repeat(3 - summary.starsAfter),
                            fontSize = 36.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xFFFFF8E1)
                        ) {
                            Text(
                                text = "⚡ +${summary.earnedXp} XP   ·   🪙 +${summary.earnedCoins} 코인",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFE65100),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                if (summary.evolvedTo != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3C4))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "✨ LEVEL UP! 파트너 진화 성공! ✨",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFBF360C)
                            )
                            BouncingGameEmoji(emoji = summary.evolvedTo.emoji, fontSizeSp = 54)
                            Text(
                                text = summary.evolvedTo.stageName,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestDeepBlue
                            )
                            Text(
                                text = summary.evolvedTo.description,
                                fontSize = 13.sp,
                                color = Color(0xFF4E342E),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                if (summary.newBadges.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🏅 새 트로피 배지 획득!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestGreen
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            summary.newBadges.forEach { badge ->
                                Text(
                                    text = "${badge.emoji} ${badge.title} - ${badge.description}",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF1B5E20),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                if (summary.unlockedCoupons.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = QuestGold)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "🎟️ 부모님 스페셜 보상 쿠폰 해금!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF3E2723)
                            )
                            summary.unlockedCoupons.forEach { coupon ->
                                Text(
                                    text = "🎁 ${coupon.title}",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = QuestDeepBlue
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                if (summary.day < 30 && summary.isPerfectClear) {
                    Button(
                        onClick = onNextDayOrContinue,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuestGold)
                    ) {
                        Text(
                            text = "다음 스테이지 DAY ${summary.day + 1} 도전! 🚀",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1A1200)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }

                OutlinedButton(
                    onClick = onCloseToHome,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(
                        text = "홈 월드 맵으로 돌아가기 🏠",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun ConfettiOverlay() {
    val transition = rememberInfiniteTransition(label = "confetti")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "fall"
    )

    val colors = listOf(
        Color(0xFFFFD54F), Color(0xFFFF6E40), Color(0xFF69F0AE),
        Color(0xFF40C4FF), Color(0xFFE040FB), Color(0xFFFFFFFF)
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val count = 42
        for (i in 0 until count) {
            val seedX = ((i * 73 + 19) % 100) / 100f
            val seedOffset = ((i * 37) % 100) / 100f
            val yRatio = (progress + seedOffset) % 1f
            val x = size.width * seedX + sin((yRatio * 6.28f + i).toDouble()).toFloat() * 20f
            val y = size.height * yRatio
            drawCircle(
                color = colors[i % colors.size].copy(alpha = 0.85f),
                radius = 6f + (i % 4) * 3f,
                center = Offset(x, y)
            )
        }
    }
}
