package com.minjun.englishquest.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.model.UserProgressState
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint

@Composable
fun CalendarAndBadgesScreen(
    state: UserProgressState,
    onSelectDay: (Int) -> Unit,
    onClaimCoupon: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. 30일 방학 출석 도장판
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "📅 30일 방학 출석 도장판",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Text(
                            text = "${state.attendedDaysCount} / 30일",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestBlue
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { (state.attendedDaysCount / 30f).coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(6.dp)),
                        color = QuestMint,
                        trackColor = Color(0xFFE3F2FD)
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    // 5열 x 6행 = 30일 스탬프 보드
                    for (row in 0 until 6) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            for (col in 0 until 5) {
                                val day = row * 5 + col + 1
                                val prog = state.dayProgressMap[day]
                                val attended = prog != null && (prog.completedRoleA || prog.completedRoleB)
                                val fullyCleared = prog?.isFullyCompleted == true

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(
                                            when {
                                                fullyCleared -> Color(0xFFFFF3C4)
                                                attended -> Color(0xFFE8F5E9)
                                                else -> Color(0xFFF3F6FA)
                                            }
                                        )
                                        .clickable { onSelectDay(day) },
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "$day",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (attended) QuestDeepBlue else Color(0xFF90A4AE)
                                        )
                                        Text(
                                            text = when {
                                                fullyCleared -> "👑"
                                                attended -> "✅"
                                                else -> "·"
                                            },
                                            fontSize = 16.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        text = "✅ 1회 완료   👑 A·B 역할 모두 완료 (날짜를 누르면 바로 학습해요!)",
                        fontSize = 12.sp,
                        color = Color(0xFF607D8B)
                    )
                }
            }
        }

        // 2. 부모님 보상 쿠폰함
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFBEB)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🎟️ 미션 보상 쿠폰함",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF4E342E)
                    )
                    Text(
                        text = "출석 목표를 달성하면 황금 쿠폰이 열려요! (설정에서 문구 변경 가능)",
                        fontSize = 12.sp,
                        color = Color(0xFF6D4C41)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    state.coupons.forEach { coupon ->
                        val unlocked = state.attendedDaysCount >= coupon.milestoneDay
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (unlocked) Color.White else Color(0xFFF5F5F5),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (coupon.claimed) "✅" else if (unlocked) "🎁" else "🔒",
                                    fontSize = 24.sp
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${coupon.milestoneDay}일 출석 미션",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = QuestBlue
                                    )
                                    Text(
                                        text = coupon.title,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (unlocked) Color(0xFF1A233A) else Color(0xFF9E9E9E)
                                    )
                                }
                                if (unlocked && !coupon.claimed) {
                                    Button(
                                        onClick = { onClaimCoupon(coupon.milestoneDay) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = QuestGold),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Text(
                                            text = "사용!",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = Color(0xFF3E2723)
                                        )
                                    }
                                } else if (coupon.claimed) {
                                    Text(
                                        text = "사용완료",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = QuestGreen
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 3. 배지 도감 (15종)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "🏅 민준이의 배지 도감",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Text(
                            text = "${state.unlockedBadges.size} / ${ProgressionEngine.allBadges.size}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestBlue
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    val badges = ProgressionEngine.allBadges
                    badges.chunked(3).forEach { rowBadges ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            rowBadges.forEach { badge ->
                                val unlocked = badge.id in state.unlockedBadges
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (unlocked) Color(0xFFEBF5FF) else Color(0xFFF5F5F5),
                                    modifier = Modifier
                                        .weight(1f)
                                        .alpha(if (unlocked) 1f else 0.45f)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = if (unlocked) badge.emoji else "❓",
                                            fontSize = 26.sp
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = badge.title,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            textAlign = TextAlign.Center,
                                            maxLines = 2
                                        )
                                    }
                                }
                            }
                            repeat(3 - rowBadges.size) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }
        }

        // 4. 30일 완주 명예 상장 카드
        item {
            val graduated = state.attendedDaysCount >= 30
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (graduated) {
                                Brush.linearGradient(listOf(Color(0xFFFFD54F), Color(0xFFFFB300)))
                            } else {
                                Brush.linearGradient(listOf(Color(0xFFECEFF1), Color(0xFFCFD8DC)))
                            }
                        )
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = if (graduated) "🏆" else "📜", fontSize = 42.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "방학 영어 말하기 마스터 상장",
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF1A237E)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (graduated) {
                                "위 어린이 '민준'은 겨울방학 30일 동안\n매일 영어로 당당히 말하며 4학년 준비를\n완벽하게 마쳤기에 이 상장을 수여합니다! 👑"
                            } else {
                                "30일 출석 도장을 모두 모으면\n민준이만의 황금 명예 상장이 완성돼요!\n(현재 ${state.attendedDaysCount}/30일 달성)"
                            },
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF263238),
                            textAlign = TextAlign.Center,
                            lineHeight = 20.sp
                        )
                    }
                }
            }
        }
    }
}
