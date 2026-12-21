package com.minjun.englishquest.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.engine.QuestQuizEngine
import com.minjun.englishquest.model.DayProgress
import com.minjun.englishquest.model.DialogueLine
import com.minjun.englishquest.model.HintLevel
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.model.ScrambleWordToken
import com.minjun.englishquest.model.VoicePreset
import com.minjun.englishquest.ui.QuestSessionState
import com.minjun.englishquest.ui.components.StarburstEffectOverlay
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestCoral
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestElectric
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange
import com.minjun.englishquest.ui.theme.QuestPurple

@Composable
fun QuestScreen(
    quest: QuestSessionState,
    dayProgress: DayProgress?,
    voicePreset: VoicePreset,
    hintLevel: HintLevel,
    onBack: () -> Unit,
    onJumpToStage: (QuestStage) -> Unit,
    onCompleteStage1: () -> Unit,
    onSwapRole: () -> Unit,
    onCycleVoicePreset: () -> Unit,
    onCycleHint: () -> Unit,
    onSpeakText: (String) -> Unit,
    onMicClick: () -> Unit,
    onSkipSpeakingTurn: () -> Unit,
    onTypingInputChange: (String) -> Unit,
    onTypingHintClick: () -> Unit,
    onTypingSubmit: () -> Unit,
    onTypingSkip: () -> Unit,
    onTapPoolToken: (ScrambleWordToken) -> Unit,
    onTapSelectedToken: (ScrambleWordToken) -> Unit,
    onClearScramble: () -> Unit,
    onSubmitScramble: () -> Unit,
    onSkipScramble: () -> Unit
) {
    val shakeOffset = remember { Animatable(0f) }
    LaunchedEffect(quest.shakeTrigger) {
        if (quest.shakeTrigger > 0) {
            listOf(-18f, 18f, -14f, 14f, -8f, 8f, 0f).forEach { target ->
                shakeOffset.animateTo(target, animationSpec = tween(42))
            }
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // 게임 아케이드 상단 HUD + 4단계 스테이지 바 (상단 상태바·카메라 홀 안전 여백 적용)
            Surface(shadowElevation = 6.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(listOf(QuestDeepBlue, QuestBlue, QuestPurple))
                        )
                        .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top + WindowInsetsSides.Horizontal))
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "홈으로",
                                tint = Color.White
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = QuestGold
                                ) {
                                    Text(
                                        text = "${quest.lesson.badgeEmoji} ${quest.lesson.gameTag}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF1A1200),
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "DAY ${quest.lesson.day}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFFFF59D)
                                )
                            }
                            Text(
                                text = quest.lesson.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                maxLines = 1
                            )
                        }
                        if (quest.comboCount >= 2) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = QuestOrange
                            ) {
                                Text(
                                    text = "🔥 ${quest.comboCount} COMBO",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // 4단계 스테이지 선택/진행 바
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        QuestStage.entries.forEach { st ->
                            val isActive = quest.currentStage == st
                            val isDone = when (st) {
                                QuestStage.STAGE_1_BRIEFING -> dayProgress?.stage1Done == true
                                QuestStage.STAGE_2_SPEAKING -> dayProgress?.stage2Done == true
                                QuestStage.STAGE_3_TYPING -> dayProgress?.stage3TypingDone == true
                                QuestStage.STAGE_4_SCRAMBLE -> dayProgress?.stage4ScrambleDone == true
                            }
                            Surface(
                                onClick = { onJumpToStage(st) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp),
                                color = when {
                                    isActive -> QuestGold
                                    isDone -> QuestGreen
                                    else -> Color.White.copy(alpha = 0.18f)
                                }
                            ) {
                                Column(
                                    modifier = Modifier.padding(vertical = 5.dp, horizontal = 2.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = if (isDone && !isActive) "✅" else st.emoji,
                                        fontSize = 13.sp
                                    )
                                    Text(
                                        text = "${st.number}.${st.shortTitle}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isActive) Color(0xFF1A1200) else Color.White,
                                        maxLines = 1
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 현재 스테이지 본문
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .graphicsLayer { translationX = shakeOffset.value }
            ) {
                when (quest.currentStage) {
                    QuestStage.STAGE_1_BRIEFING -> Stage1BriefingContent(
                        quest = quest,
                        onSpeakText = onSpeakText,
                        onCompleteStage1 = onCompleteStage1
                    )
                    QuestStage.STAGE_2_SPEAKING -> Stage2SpeakingContent(
                        quest = quest,
                        voicePreset = voicePreset,
                        hintLevel = hintLevel,
                        onSwapRole = onSwapRole,
                        onCycleVoicePreset = onCycleVoicePreset,
                        onCycleHint = onCycleHint,
                        onSpeakText = onSpeakText,
                        onMicClick = onMicClick,
                        onSkipTurn = onSkipSpeakingTurn,
                        onGoToStage3 = { onJumpToStage(QuestStage.STAGE_3_TYPING) }
                    )
                    QuestStage.STAGE_3_TYPING -> Stage3TypingQuizContent(
                        quest = quest,
                        onSpeakText = onSpeakText,
                        onInputChange = onTypingInputChange,
                        onHintClick = onTypingHintClick,
                        onSubmit = onTypingSubmit,
                        onSkip = onTypingSkip
                    )
                    QuestStage.STAGE_4_SCRAMBLE -> Stage4ScrambleContent(
                        quest = quest,
                        onSpeakText = onSpeakText,
                        onTapPoolToken = onTapPoolToken,
                        onTapSelectedToken = onTapSelectedToken,
                        onClear = onClearScramble,
                        onSubmit = onSubmitScramble,
                        onSkip = onSkipScramble
                    )
                }
            }
        }

        // 정답·콤보 시 별빛 폭발 파티클 오버레이!
        StarburstEffectOverlay(
            triggerKey = quest.burstTrigger,
            bannerText = quest.burstText
        )
    }
}

// ==================== 1단계: 전체 다이얼로그 + 단어 + 문법 브리핑 ====================

@Composable
private fun Stage1BriefingContent(
    quest: QuestSessionState,
    onSpeakText: (String) -> Unit,
    onCompleteStage1: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFFE3F2FD),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "📖 1단계 미션: 전체 대화 · 단어 · 문법 익히기",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${quest.lesson.badgeEmoji} ${quest.lesson.scene}",
                            fontSize = 13.sp,
                            color = Color(0xFF37474F)
                        )
                    }
                }
            }

            // 전체 다이얼로그
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "💬 전체 다이얼로그 (문장을 누르면 소리가 나요!)",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        quest.lesson.lines.forEach { line ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (line.speaker == "A") Color(0xFFF0F6FF) else Color(0xFFEFFBF7),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { onSpeakText(line.english) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (line.speaker == "A") QuestBlue else QuestMint
                                    ) {
                                        Text(
                                            text = line.speaker,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 12.sp,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = line.english,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                        Text(
                                            text = line.korean,
                                            fontSize = 13.sp,
                                            color = Color(0xFF455A64)
                                        )
                                        Text(
                                            text = "발음: ${line.pronunciationHint}",
                                            fontSize = 11.sp,
                                            color = QuestBlue
                                        )
                                    }
                                    Icon(
                                        Icons.AutoMirrored.Rounded.VolumeUp,
                                        contentDescription = "듣기",
                                        tint = QuestBlue
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 핵심 단어장 (3단계 타이핑 시험에 출제됨!)
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "🔑 핵심 단어 (3단계 타이핑 시험에 나와요!)",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        quest.studyGuide.keyWords.forEachIndexed { i, v ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { onSpeakText(v.word) }
                                    .padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = v.word,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = QuestBlue
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "[${v.pronunciation}]",
                                            fontSize = 12.sp,
                                            color = Color(0xFF607D8B)
                                        )
                                    }
                                    Text(
                                        text = v.meaning,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                                Icon(
                                    Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = "발음 듣기",
                                    tint = QuestMint
                                )
                            }
                            if (i < quest.studyGuide.keyWords.lastIndex) {
                                HorizontalDivider(color = Color(0xFFEDF2F7))
                            }
                        }
                    }
                }
            }

            // 핵심 문법 설명
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "🧩 쉬운 문법 · 패턴 공략",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        quest.studyGuide.grammarPoints.forEach { gp ->
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFFF6F9FF),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .clickable { onSpeakText(gp.exampleEn) }
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "⚡ ${gp.pattern}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = QuestPurple
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = gp.explanation,
                                        fontSize = 13.sp,
                                        lineHeight = 19.sp
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "🔊 ${gp.exampleEn} (${gp.exampleKo})",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = QuestGreen
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFFFF8E1),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "💡 꿀팁: ${quest.studyGuide.studyTip}",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF5D4037),
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }

        // 하단 2단계 출격 버튼 (안드로이드 하단 내비게이션 바 겹침 방지)
        Surface(color = Color.White, shadowElevation = 8.dp) {
            Button(
                onClick = onCompleteStage1,
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(14.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
            ) {
                Text(
                    text = "1단계 완료! 2단계 말하기 배틀 출격 ⚔️",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

// ==================== 2단계: A와 B 역할 나누어 발음하기 (+ 다음으로 넘어가기 버튼) ====================

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Stage2SpeakingContent(
    quest: QuestSessionState,
    voicePreset: VoicePreset,
    hintLevel: HintLevel,
    onSwapRole: () -> Unit,
    onCycleVoicePreset: () -> Unit,
    onCycleHint: () -> Unit,
    onSpeakText: (String) -> Unit,
    onMicClick: () -> Unit,
    onSkipTurn: () -> Unit,
    onGoToStage3: () -> Unit
) {
    val listState = rememberLazyListState()
    val visibleLines = quest.lesson.lines.take((quest.currentLineIndex + 1).coerceAtMost(quest.lesson.lines.size))

    LaunchedEffect(quest.currentLineIndex) {
        if (visibleLines.isNotEmpty()) {
            listState.animateScrollToItem(visibleLines.lastIndex)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // 옵션 칩 바 (역할 체인지 / 캐릭터 음성 / 힌트)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AssistChip(
                onClick = onSwapRole,
                leadingIcon = {
                    Icon(Icons.Rounded.SwapHoriz, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                label = {
                    Text(quest.speakingRole.shortLabel, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                }
            )
            AssistChip(
                onClick = onCycleVoicePreset,
                label = {
                    Text("${voicePreset.emoji} ${voicePreset.labelKo}", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            )
            AssistChip(
                onClick = onCycleHint,
                label = {
                    Text(
                        when (hintLevel) {
                            HintLevel.EASY -> "💡 쉬움"
                            HintLevel.MEDIUM -> "📘 보통"
                            HintLevel.CHALLENGE -> "🔥 도전"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }

        // 대화 말풍선 영역
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            itemsIndexed(visibleLines) { idx, line ->
                val isUserLine = quest.isUsersTurn(line.speaker)
                val isActive = idx == quest.currentLineIndex && !quest.stage2RoundFinished
                GameDialogueBubble(
                    line = line,
                    isUserLine = isUserLine,
                    isActive = isActive,
                    isAppSpeaking = isActive && quest.isAppSpeaking,
                    hintLevel = hintLevel,
                    onReplay = { onSpeakText(line.english) }
                )
            }
        }

        // 하단 조작 패널 (안드로이드 하단 홈/뒤로가기 바 겹침 방지)
        Surface(
            color = Color.White,
            shadowElevation = 10.dp,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (quest.stage2RoundFinished) {
                    Text(
                        text = "🎉 2단계 (${quest.speakingRole.shortLabel}) 클리어!",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestGreen
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onSwapRole,
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Text("🔄 역할 바꿔 말하기", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Button(
                            onClick = onGoToStage3,
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
                        ) {
                            Text("⌨️ 3단계 단어시험!", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                        }
                    }
                } else {
                    val activeLine = quest.currentLine
                    if (quest.isAppSpeaking) {
                        Text(
                            text = "🔊 상대 캐릭터가 말하고 있어요... 잘 들어보세요!",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = QuestBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextButton(onClick = onSkipTurn) {
                            Text("바로 다음으로 넘어가기 ⏭️", fontWeight = FontWeight.Bold)
                        }
                    } else if (activeLine != null && quest.isCurrentTurnUser) {
                        val eval = quest.lastEvaluation
                        if (eval != null) {
                            FlowRow(
                                horizontalArrangement = Arrangement.Center,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                eval.wordResults.forEach { wr ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (wr.matched) Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                                        modifier = Modifier.padding(horizontal = 2.dp)
                                    ) {
                                        Text(
                                            text = wr.originalWord,
                                            color = if (wr.matched) QuestGreen else QuestOrange,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${eval.score}점 · ${eval.feedbackKo}",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (eval.passed) QuestGreen else QuestOrange,
                                textAlign = TextAlign.Center
                            )
                        } else if (quest.isListening) {
                            Text(
                                text = if (quest.partialSpeechText.isNotBlank()) {
                                    "🎙️ \"${quest.partialSpeechText}\""
                                } else {
                                    "🎙️ 듣고 있어요! 영어로 멋지게 말해 보세요!"
                                },
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestCoral
                            )
                        } else if (quest.speakingErrorMessage != null) {
                            Text(
                                text = quest.speakingErrorMessage,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestOrange,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            Text(
                                text = "민준이 차례(${activeLine.speaker})! 마이크를 누르고 말해보세요 👇",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestDeepBlue
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedButton(
                                onClick = { onSpeakText(activeLine.english) },
                                shape = RoundedCornerShape(14.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("발음", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                            }

                            GamePulsingMicButton(
                                isListening = quest.isListening,
                                onClick = onMicClick
                            )

                            // 요청사항: 마이크 인식 안 될 때 언제든 편하게 넘길 수 있는 다음으로 버튼!
                            OutlinedButton(
                                onClick = onSkipTurn,
                                shape = RoundedCornerShape(14.dp),
                                border = BorderStroke(1.5.dp, QuestMint),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp)
                            ) {
                                Text("다음으로", fontWeight = FontWeight.ExtraBold, fontSize = 13.sp, color = QuestMint)
                                Icon(Icons.Rounded.SkipNext, contentDescription = null, tint = QuestMint, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// ==================== 3단계: 한글 뜻 보고 영어 단어 타이핑 시험 ====================

@Composable
private fun Stage3TypingQuizContent(
    quest: QuestSessionState,
    onSpeakText: (String) -> Unit,
    onInputChange: (String) -> Unit,
    onHintClick: () -> Unit,
    onSubmit: () -> Unit,
    onSkip: () -> Unit
) {
    val vocab = quest.currentVocab ?: return
    val total = quest.studyGuide.keyWords.size.coerceAtLeast(1)
    val maskHint = QuestQuizEngine.buildWordMaskHint(vocab.word, quest.typingHintLevel)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "⌨️ 3단계: 영단어 타이핑 보스전",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestDeepBlue
            )
            Text(
                text = "${quest.typingIndex + 1} / $total",
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestPurple
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { ((quest.typingIndex + 1).toFloat() / total.toFloat()).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(9.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = QuestPurple,
            trackColor = Color(0xFFE0E7FF)
        )

        Spacer(modifier = Modifier.height(18.dp))

        // 문제 카드
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFFFF3C4)
                ) {
                    Text(
                        text = "한글 뜻을 보고 영어 스펠링을 입력해요!",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF5D4037),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = vocab.meaning,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = QuestDeepBlue,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = maskHint,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = QuestBlue,
                    letterSpacing = 2.sp
                )
                if (quest.typingHintLevel >= 1) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "발음 힌트: [${vocab.pronunciation}]",
                        fontSize = 13.sp,
                        color = QuestMint,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = { onSpeakText(vocab.word) },
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("발음 듣기", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onHintClick,
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("💡 글자 힌트", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = quest.typingInput,
            onValueChange = onInputChange,
            label = { Text("영어 단어 직접 입력하기") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Ascii,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(onDone = { onSubmit() }),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        )

        if (quest.typingFeedback != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = quest.typingFeedback,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (quest.typingFeedback.startsWith("정답!")) QuestGreen else QuestOrange,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = onSubmit,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = QuestPurple)
        ) {
            Text(
                text = "정답 공격! ⚡",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(onClick = onSkip) {
            Text(
                text = "잘 모르겠어요 · 정답 보고 다음으로 넘어가기 ⏭️",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF607D8B)
            )
        }
    }
}

// ==================== 4단계: 뒤섞인 단어 블록 올바른 문장 배열하기 ====================

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Stage4ScrambleContent(
    quest: QuestSessionState,
    onSpeakText: (String) -> Unit,
    onTapPoolToken: (ScrambleWordToken) -> Unit,
    onTapSelectedToken: (ScrambleWordToken) -> Unit,
    onClear: () -> Unit,
    onSubmit: () -> Unit,
    onSkip: () -> Unit
) {
    val question = quest.currentScramble ?: return
    val total = quest.scrambleQuestions.size.coerceAtLeast(1)
    val selectedIds = quest.selectedScrambleTokens.map { it.id }.toSet()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "🧩 4단계: 문장 블록 조립 미션!",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestDeepBlue
            )
            Text(
                text = "${quest.scrambleIndex + 1} / $total",
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = QuestMint
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { ((quest.scrambleIndex + 1).toFloat() / total.toFloat()).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(9.dp)
                .clip(RoundedCornerShape(6.dp)),
            color = QuestMint,
            trackColor = Color(0xFFD6F5EF)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 한글 뜻 & 듣기 힌트 카드
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFEBF5FF))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "뜻에 맞게 영어 단어 블록을 순서대로 눌러 조립하세요!",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = QuestBlue
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = question.korean,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = QuestDeepBlue,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = { onSpeakText(question.originalEnglish) },
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("🔊 문장 소리 힌트 듣기", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // 조립 영역 (내가 고른 단어 블록들)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            border = BorderStroke(2.dp, QuestBlue.copy(alpha = 0.45f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "내 문장 조립판 (누르면 취소)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF607D8B)
                    )
                    if (quest.selectedScrambleTokens.isNotEmpty()) {
                        TextButton(onClick = onClear) {
                            Text("초기화 ↺", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                if (quest.selectedScrambleTokens.isEmpty()) {
                    Text(
                        text = "아래 단어 블록을 순서대로 눌러 채워보세요 👇",
                        fontSize = 14.sp,
                        color = Color(0xFF90A4AE),
                        modifier = Modifier.padding(vertical = 12.dp)
                    )
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        quest.selectedScrambleTokens.forEach { token ->
                            Surface(
                                onClick = { onTapSelectedToken(token) },
                                shape = RoundedCornerShape(14.dp),
                                color = QuestBlue,
                                shadowElevation = 3.dp
                            ) {
                                Text(
                                    text = token.text,
                                    color = Color.White,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 뒤섞인 단어 블록 풀
        Text(
            text = "뒤섞인 단어 블록",
            fontSize = 13.sp,
            fontWeight = FontWeight.ExtraBold,
            color = QuestDeepBlue,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            question.shuffledTokens.forEach { token ->
                val used = token.id in selectedIds
                Surface(
                    onClick = { if (!used) onTapPoolToken(token) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (used) Color(0xFFE0E5EC) else QuestGold,
                    shadowElevation = if (used) 0.dp else 4.dp
                ) {
                    Text(
                        text = token.text,
                        color = if (used) Color(0xFF9EA7B3) else Color(0xFF1A1200),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                    )
                }
            }
        }

        if (quest.scrambleFeedback != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = quest.scrambleFeedback,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = if (quest.scrambleFeedback.startsWith("완벽")) QuestGreen else QuestOrange,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        val allPlaced = quest.selectedScrambleTokens.size == question.shuffledTokens.size
        Button(
            onClick = onSubmit,
            enabled = allPlaced,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = QuestMint)
        ) {
            Text(
                text = if (allPlaced) "조립 완료! 확인하기 ⚡" else "단어를 모두 배치해 주세요 (${quest.selectedScrambleTokens.size}/${question.shuffledTokens.size})",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(modifier = Modifier.height(8.dp))
        TextButton(onClick = onSkip) {
            Text(
                text = "정답 보고 다음 문장으로 넘어가기 ⏭️",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF607D8B)
            )
        }
    }
}

// ==================== 공용 대화 말풍선 & 펄스 마이크 버튼 ====================

@Composable
private fun GameDialogueBubble(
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
        isAppSpeaking -> Color(0xFFD6E4FF)
        else -> Color.White
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = alignment
    ) {
        Text(
            text = if (isUserLine) "🎮 민준 (${line.speaker})" else "🐉 스피키 (${line.speaker})",
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            color = if (isUserLine) QuestMint else QuestBlue,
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
            elevation = CardDefaults.cardElevation(defaultElevation = if (isActive) 5.dp else 1.dp),
            border = if (isActive) BorderStroke(2.dp, if (isUserLine) QuestGold else QuestElectric) else null,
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
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = if (hideEnglish) QuestOrange else Color(0xFF101830),
                        lineHeight = 24.sp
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
                            text = "발음: ${line.pronunciationHint}",
                            fontSize = 12.sp,
                            color = QuestBlue,
                            fontWeight = FontWeight.SemiBold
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
private fun GamePulsingMicButton(
    isListening: Boolean,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isListening) 1.15f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(500),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(contentAlignment = Alignment.Center) {
        if (isListening) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .scale(pulseScale)
                    .clip(CircleShape)
                    .background(QuestCoral.copy(alpha = 0.25f))
            )
        }
        Surface(
            onClick = onClick,
            shape = CircleShape,
            color = if (isListening) QuestCoral else QuestBlue,
            shadowElevation = 6.dp,
            modifier = Modifier.size(68.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                    contentDescription = if (isListening) "듣기 중지" else "말하기",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}
