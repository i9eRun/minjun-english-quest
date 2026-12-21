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
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import kotlin.math.sin

@Composable
fun RewardCelebrationDialog(
    summary: RewardSummary,
    onSwapRoleNext: () -> Unit,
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
                        listOf(Color(0xFF1A237E), Color(0xFF1E88E5), Color(0xFF26A69A))
                    )
                )
        ) {
            // 배경 폭죽/컨페티 파티클 애니메이션
            ConfettiOverlay()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = if (summary.is30DayGraduated) "👑🎉🏆" else "🎉⭐🎉",
                    fontSize = 54.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (summary.is30DayGraduated) {
                        "30일 방학 완주!\n민준이는 영어 챔피언!"
                    } else {
                        "미션 성공!\n정말 멋져 민준아!"
                    },
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 36.sp
                )

                Spacer(modifier = Modifier.height(14.dp))

                // 별점 & 획득 XP 카드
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
                            text = "DAY ${summary.day} · ${summary.roleCompleted.shortLabel} 클리어!",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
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
                                text = "✨ 획득 경험치 +${summary.earnedXp} XP · 출석 도장 쾅! ✅",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFE65100),
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                // 파트너 진화 연출 카드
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
                                text = "✨ 파트너 진화 성공! ✨",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFFBF360C)
                            )
                            Text(text = summary.evolvedTo.emoji, fontSize = 56.sp)
                            Text(
                                text = summary.evolvedTo.stageName,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF1A237E)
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

                // 새로 획득한 배지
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
                                text = "🏅 새 배지를 획득했어요!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestGreen
                            )
                            Spacer(modifier = Modifier.height(6.dp))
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

                // 부모님 황금 보상 쿠폰 해금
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
                                text = "🎟️ 부모님 스페셜 보상 쿠폰 도착!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF3E2723)
                            )
                            summary.unlockedCoupons.forEach { coupon ->
                                Text(
                                    text = "🎁 ${coupon.title}",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF1A237E)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                // 아직 A/B 반대쪽 역할을 안 했다면 바로 역할 교대 유도!
                if (!summary.isDayFullyComplete) {
                    val nextRoleLabel = if (summary.roleCompleted == SpeakingRole.APP_A_USER_B) {
                        "역할 바꿔서 민준=A 도전하기! 🔄"
                    } else {
                        "역할 바꿔서 민준=B 도전하기! 🔄"
                    }
                    Button(
                        onClick = onSwapRoleNext,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuestGold)
                    ) {
                        Text(
                            text = nextRoleLabel,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1A237E)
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
                        text = if (summary.isDayFullyComplete) "멋지게 완료! 홈으로 돌아가기 🏠" else "홈으로 돌아가기",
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
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "fall"
    )

    val colors = listOf(
        Color(0xFFFFD54F), Color(0xFFFF8A65), Color(0xFF81C784),
        Color(0xFF4FC3F7), Color(0xFFBA68C8), Color(0xFFFFFFFF)
    )

    Canvas(modifier = Modifier.fillMaxSize()) {
        val count = 34
        for (i in 0 until count) {
            val seedX = ((i * 73 + 19) % 100) / 100f
            val seedOffset = ((i * 37) % 100) / 100f
            val yRatio = (progress + seedOffset) % 1f
            val x = size.width * seedX + sin((yRatio * 6.28f + i).toDouble()).toFloat() * 18f
            val y = size.height * yRatio
            drawCircle(
                color = colors[i % colors.size].copy(alpha = 0.8f),
                radius = 6f + (i % 4) * 3f,
                center = Offset(x, y)
            )
        }
    }
}
