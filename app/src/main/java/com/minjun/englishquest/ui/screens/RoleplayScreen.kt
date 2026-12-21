package com.minjun.englishquest.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.model.DialogueLine
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.VoicePreset
import com.minjun.englishquest.ui.RoleplaySessionState
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestCoral
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RoleplayScreen(
    session: RoleplaySessionState,
    voicePreset: VoicePreset,
    hintLevel: HintLevel,
    onBack: () -> Unit,
    onSwapRole: () -> Unit,
    onCycleVoicePreset: () -> Unit,
    onCycleHint: () -> Unit,
    onOpenStudyGuide: () -> Unit,
    onSpeakText: (String) -> Unit,
    onMicClick: () -> Unit,
    onPracticePass: () -> Unit
) {
    val listState = rememberLazyListState()
    val visibleLines = session.lesson.lines.take((session.currentLineIndex + 1).coerceAtMost(session.lesson.lines.size))

    LaunchedEffect(session.currentLineIndex) {
        if (visibleLines.isNotEmpty()) {
            listState.animateScrollToItem(visibleLines.lastIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // 상단 바
        Surface(
            color = QuestBlue,
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "뒤로",
                            tint = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "DAY ${session.lesson.day} · ${session.lesson.title}",
                            fontSize = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )
                        Text(
                            text = session.role.labelKo,
                            fontSize = 12.sp,
                            color = Color(0xFFFFF59D),
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Surface(
                        onClick = onSwapRole,
                        shape = RoundedCornerShape(14.dp),
                        color = Color.White.copy(alpha = 0.2f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Rounded.SwapHoriz,
                                contentDescription = "역할 바꾸기",
                                tint = Color.White,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "A↔B 바꾸기",
                                color = Color.White,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                val progress = ((session.currentLineIndex + if (session.isFinished) 1 else 0).toFloat() /
                    session.lesson.lines.size.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .height(7.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = QuestGold,
                    trackColor = Color.White.copy(alpha = 0.3f)
                )
            }
        }

        // 상황 안내 + 음성 프리셋 / 힌트 / 단어·문법 옵션 바
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AssistChip(
                onClick = onCycleVoicePreset,
                label = {
                    Text(
                        text = "${voicePreset.emoji} ${voicePreset.labelKo}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
            AssistChip(
                onClick = onCycleHint,
                label = {
                    Text(
                        text = when (hintLevel) {
                            HintLevel.EASY -> "💡 쉬움"
                            HintLevel.MEDIUM -> "📘 보통"
                            HintLevel.CHALLENGE -> "🔥 도전"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
            AssistChip(
                onClick = onOpenStudyGuide,
                label = {
                    Text(
                        text = "📖 단어·문법",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "${(session.currentLineIndex + 1).coerceAtMost(session.lesson.lines.size)}/${session.lesson.lines.size}",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = QuestDeepBlue
            )
        }

        // 대화 말풍선 영역
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFE3F2FD),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${session.lesson.badgeEmoji} ${session.lesson.scene}",
                        fontSize = 13.sp,
                        color = QuestDeepBlue,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(10.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }

            itemsIndexed(visibleLines) { idx, line ->
                val isUserLine = session.isUsersTurn(line.speaker)
                val isActive = idx == session.currentLineIndex && !session.isFinished
                DialogueBubble(
                    line = line,
                    isUserLine = isUserLine,
                    isActive = isActive,
                    isAppSpeaking = isActive && session.isAppSpeaking,
                    hintLevel = hintLevel,
                    onReplay = { onSpeakText(line.english) }
                )
            }
        }

        // 하단 스피킹 조작 패널 (키즈폰 한 손 최적화)
        Surface(
            color = Color.White,
            shadowElevation = 10.dp,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val activeLine = session.currentLine

                if (session.isAppSpeaking) {
                    Text(
                        text = "🔊 스피키가 영어로 말하고 있어요... 잘 들어보세요!",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuestBlue,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                } else if (activeLine != null && session.isCurrentTurnUser && !session.isFinished) {
                    // 발음 평가 피드백 영역
                    val eval = session.lastEvaluation
                    if (eval != null) {
                        FlowRow(
                            horizontalArrangement = Arrangement.Center,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            eval.wordResults.forEach { wr ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (wr.matched) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                    modifier = Modifier.padding(horizontal = 3.dp)
                                ) {
                                    Text(
                                        text = wr.originalWord,
                                        color = if (wr.matched) QuestGreen else QuestOrange,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "${eval.score}점 · ${eval.feedbackKo}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (eval.passed) QuestGreen else QuestOrange,
                            textAlign = TextAlign.Center
                        )
                    } else if (session.isListening) {
                        Text(
                            text = if (session.partialSpeechText.isNotBlank()) {
                                "🎙️ \"${session.partialSpeechText}\""
                            } else {
                                "🎙️ 듣고 있어요! 지금 영어로 말해 보세요!"
                            },
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestCoral,
                            textAlign = TextAlign.Center
                        )
                    } else if (session.errorMessage != null) {
                        Text(
                            text = session.errorMessage,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = QuestOrange,
                            textAlign = TextAlign.Center
                        )
                    } else {
                        Text(
                            text = "민준이 차례! (${activeLine.speaker} 역할) 마이크를 누르고 말해보세요 👇",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestDeepBlue,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 마이크 + 미리 듣기 버튼 행
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        OutlinedButton(
                            onClick = { onSpeakText(activeLine.english) },
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Icon(
                                Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "발음 듣기",
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("발음 듣기", fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.width(18.dp))

                        PulsingMicButton(
                            isListening = session.isListening,
                            onClick = onMicClick
                        )
                    }

                    // 2회 이상 재시도 시 좌절 방지 보조 버튼
                    if (session.retriesOnCurrentLine >= 2) {
                        Spacer(modifier = Modifier.height(6.dp))
                        TextButton(onClick = onPracticePass) {
                            Text(
                                text = "소리 내어 따라 읽었어요! 다음 문장으로 넘어가기 →",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestMint
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogueBubble(
    line: DialogueLine,
    isUserLine: Boolean,
    isActive: Boolean,
    isAppSpeaking: Boolean,
    hintLevel: HintLevel,
    onReplay: () -> Unit
) {
    val alignment = if (isUserLine) Alignment.End else Alignment.Start
    val bubbleColor = when {
        isUserLine && isActive -> Color(0xFFFFF8E1)
        isUserLine -> Color(0xFFE8F5E9)
        isAppSpeaking -> Color(0xFFD6EAFF)
        else -> Color.White
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Text(
            text = if (isUserLine) "🧑 민준 (${line.speaker})" else "🐉 스피키 (${line.speaker})",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = if (isUserLine) QuestMint else QuestDeepBlue,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )

        Card(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUserLine) 18.dp else 4.dp,
                bottomEnd = if (isUserLine) 4.dp else 18.dp
            ),
            colors = CardDefaults.cardColors(containerColor = bubbleColor),
            elevation = CardDefaults.cardElevation(defaultElevation = if (isActive) 4.dp else 1.dp),
            modifier = Modifier.fillMaxWidth(0.9f)
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    val hideEnglish = isUserLine && isActive && hintLevel == HintLevel.CHALLENGE
                    Text(
                        text = if (hideEnglish) "❓ 뜻을 보고 영어로 말해 보세요!" else line.english,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (hideEnglish) QuestOrange else Color(0xFF1A233A),
                        lineHeight = 25.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = line.korean,
                        fontSize = 14.sp,
                        color = Color(0xFF455A64)
                    )
                    if (isUserLine && hintLevel == HintLevel.EASY) {
                        Spacer(modifier = Modifier.height(3.dp))
                        Text(
                            text = "발음 힌트: ${line.pronunciationHint}",
                            fontSize = 12.sp,
                            color = QuestBlue,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                IconButton(onClick = onReplay) {
                    Icon(
                        Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "다시 듣기",
                        tint = QuestBlue
                    )
                }
            }
        }
    }
}

@Composable
private fun PulsingMicButton(
    isListening: Boolean,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.12f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(contentAlignment = Alignment.Center) {
        if (isListening) {
            Box(
                modifier = Modifier
                    .size(86.dp)
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(QuestCoral.copy(alpha = 0.22f))
            )
        }
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = if (isListening) QuestCoral else QuestBlue,
            shadowElevation = 6.dp,
            modifier = Modifier.size(72.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                    contentDescription = if (isListening) "듣기 중지" else "말하기",
                    tint = Color.White,
                    modifier = Modifier.size(34.dp)
                )
            }
        }
    }
}
