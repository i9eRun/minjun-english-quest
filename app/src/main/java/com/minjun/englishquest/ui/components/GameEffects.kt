package com.minjun.englishquest.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.ui.theme.QuestElectric
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestOrange
import com.minjun.englishquest.ui.theme.QuestPurple
import kotlin.math.cos
import kotlin.math.sin

/**
 * 정답을 맞췄을 때 화면 중앙에서 터지는 별빛/코인 파티클 + 플로팅 보너스 팝업 이펙트!
 */
@Composable
fun StarburstEffectOverlay(
    triggerKey: Int,
    bannerText: String,
    modifier: Modifier = Modifier
) {
    if (triggerKey <= 0) return

    val anim = remember(triggerKey) { Animatable(0f) }
    LaunchedEffect(triggerKey) {
        anim.snapTo(0f)
        anim.animateTo(1f, animationSpec = tween(durationMillis = 820, easing = FastOutSlowInEasing))
    }

    val p = anim.value
    if (p >= 0.99f) return

    val colors = listOf(QuestGold, QuestGreen, QuestElectric, QuestOrange, QuestPurple, Color.White)

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width / 2f, size.height * 0.42f)
            val maxRadius = size.minDimension * 0.42f
            val count = 24
            for (i in 0 until count) {
                val angle = (i * (360.0 / count)) * Math.PI / 180.0
                val speed = 0.65f + (i % 4) * 0.14f
                val dist = maxRadius * p * speed
                val x = center.x + (cos(angle) * dist).toFloat()
                val y = center.y + (sin(angle) * dist).toFloat()
                val alpha = (1f - p).coerceIn(0f, 1f)
                drawCircle(
                    color = colors[i % colors.size].copy(alpha = alpha),
                    radius = (11f - p * 6f).coerceAtLeast(2f),
                    center = Offset(x, y)
                )
            }
        }

        if (bannerText.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = QuestGold,
                shadowElevation = 8.dp,
                modifier = Modifier.graphicsLayer {
                    translationY = -p * 110f
                    alpha = (1f - (p * p)).coerceIn(0f, 1f)
                    val s = 0.85f + (1f - p) * 0.3f
                    scaleX = s
                    scaleY = s
                }
            ) {
                Text(
                    text = bannerText,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1A1200),
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                )
            }
        }
    }
}

/**
 * 게임 캐릭터(스피키)가 살아서 숨 쉬듯 통통 튀는 애니메이션 래퍼.
 */
@Composable
fun BouncingGameEmoji(
    emoji: String,
    fontSizeSp: Int = 44,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "bounce")
    val offsetY by transition.animateFloat(
        initialValue = 0f,
        targetValue = -10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "y"
    )
    Text(
        text = emoji,
        fontSize = fontSizeSp.sp,
        modifier = modifier.graphicsLayer { translationY = offsetY }
    )
}
