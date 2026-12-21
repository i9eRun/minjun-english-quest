package com.minjun.englishquest.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.BuildConfig
import com.minjun.englishquest.alarm.MorningAlarmActivity
import com.minjun.englishquest.model.DeviceVoiceOption
import com.minjun.englishquest.model.UserProgressState
import com.minjun.englishquest.model.VoiceAccent
import com.minjun.englishquest.model.VoicePreset
import com.minjun.englishquest.ui.UpdateUiState
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange
import com.minjun.englishquest.update.UpdateInfo
import java.io.File
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    state: UserProgressState,
    updateState: UpdateUiState,
    englishVoices: List<DeviceVoiceOption>,
    koreanVoices: List<DeviceVoiceOption>,
    onApplyVoicePreset: (VoicePreset) -> Unit,
    onSelectVoiceAccent: (VoiceAccent) -> Unit,
    onChangeSpeechRate: (Float) -> Unit,
    onChangeSpeechPitch: (Float) -> Unit,
    onSelectEnglishVoice: (String) -> Unit,
    onSelectKoreanVoice: (String) -> Unit,
    onChangeKoreanAlarmTone: (rate: Float, pitch: Float) -> Unit,
    onRefreshVoices: () -> Unit,
    onPreviewEnglishVoice: () -> Unit,
    onToggleSfx: (Boolean) -> Unit,
    onToggleAlarm: (Boolean) -> Unit,
    onChangeAlarmTime: (hour: Int, minute: Int) -> Unit,
    onToggleSkipIfStudied: (Boolean) -> Unit,
    onPreviewAlarmVoice: () -> Unit,
    onCheckUpdates: () -> Unit,
    onDownloadUpdate: (UpdateInfo) -> Unit,
    onInstallApk: (File) -> Unit,
    onSaveGitHubRepo: (owner: String, repo: String) -> Unit,
    onSaveCouponTitle: (milestoneDay: Int, title: String) -> Unit
) {
    val context = LocalContext.current
    val settings = state.settings

    var ownerInput by remember(settings.githubOwner) { mutableStateOf(settings.githubOwner) }
    var repoInput by remember(settings.githubRepo) { mutableStateOf(settings.githubRepo) }

    var pinInput by remember { mutableStateOf("") }
    var parentUnlocked by remember { mutableStateOf(false) }
    var showAllDeviceEnglishVoices by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. 다양한 영어 음성(목소리·억양·속도·높낮이) 설정
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "🎙️ 영어 음성 스타일 설정",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestDeepBlue
                        )
                        TextButton(onClick = onRefreshVoices) {
                            Text("목록 새로고침", fontSize = 12.sp)
                        }
                    }
                    Text(
                        text = "캐릭터 목소리, 나라별 억양, 속도·높낮이, 기기 내 TTS 보이스를 자유롭게 바꿔보세요!",
                        fontSize = 12.sp,
                        color = Color(0xFF607D8B)
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "1) 캐릭터 목소리 프리셋",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF263238)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        VoicePreset.entries.forEach { preset ->
                            FilterChip(
                                selected = settings.voicePreset == preset,
                                onClick = {
                                    onApplyVoicePreset(preset)
                                    onPreviewEnglishVoice()
                                },
                                label = {
                                    Text(
                                        text = "${preset.emoji} ${preset.labelKo}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            )
                        }
                    }
                    Text(
                        text = settings.voicePreset.description,
                        fontSize = 12.sp,
                        color = QuestBlue,
                        modifier = Modifier.padding(top = 2.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "2) 나라별 영어 억양",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF263238)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        VoiceAccent.entries.forEach { accent ->
                            FilterChip(
                                selected = settings.voiceAccent == accent && settings.englishVoiceName.isBlank(),
                                onClick = {
                                    onSelectVoiceAccent(accent)
                                    onPreviewEnglishVoice()
                                },
                                label = {
                                    Text(
                                        text = "${accent.flag} ${accent.labelKo}",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "3) 말하기 속도: ${String.format(Locale.US, "%.2fx", settings.speechRate)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Slider(
                        value = settings.speechRate,
                        onValueChange = onChangeSpeechRate,
                        valueRange = 0.60f..1.25f
                    )

                    Text(
                        text = "4) 목소리 높낮이(톤): ${String.format(Locale.US, "%.2fx", settings.speechPitch)}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Slider(
                        value = settings.speechPitch,
                        onValueChange = onChangeSpeechPitch,
                        valueRange = 0.70f..1.35f
                    )

                    if (englishVoices.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "5) 기기 내장 영어 보이스 (${englishVoices.size}개 발견)",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                            if (englishVoices.size > 6) {
                                TextButton(onClick = { showAllDeviceEnglishVoices = !showAllDeviceEnglishVoices }) {
                                    Text(if (showAllDeviceEnglishVoices) "접기" else "전체 보기", fontSize = 12.sp)
                                }
                            }
                        }

                        val shownVoices = if (showAllDeviceEnglishVoices) englishVoices else englishVoices.take(6)
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = settings.englishVoiceName.isBlank(),
                                onClick = {
                                    onSelectEnglishVoice("")
                                    onPreviewEnglishVoice()
                                },
                                label = { Text("✨ 자동 추천", fontSize = 12.sp) }
                            )
                            shownVoices.forEach { voiceOpt ->
                                FilterChip(
                                    selected = settings.englishVoiceName == voiceOpt.name,
                                    onClick = {
                                        onSelectEnglishVoice(voiceOpt.name)
                                        onPreviewEnglishVoice()
                                    },
                                    label = { Text(voiceOpt.displayLabel, fontSize = 11.sp) }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = onPreviewEnglishVoice,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuestMint)
                    ) {
                        Text("🔊 선택한 영어 목소리 미리 듣기", fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "🎵 게임 효과음(SFX) 켜기",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "정답·콤보·코인·PERFECT 팡파레 사운드",
                                fontSize = 12.sp,
                                color = Color(0xFF78909C)
                            )
                        }
                        Switch(
                            checked = settings.sfxEnabled,
                            onCheckedChange = onToggleSfx
                        )
                    }
                }
            }
        }

        // 2. 아침 9시 음성 알람 설정 (한국어 음성 스타일 포함)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "⏰ 아침 음성 알람",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Text(
                        text = "매일 정해진 시간에 \"민준아, 영어공부하자!\" 소리가 울려요.",
                        fontSize = 13.sp,
                        color = Color(0xFF607D8B)
                    )
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "매일 아침 알람 켜기",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Switch(
                            checked = settings.alarmEnabled,
                            onCheckedChange = onToggleAlarm
                        )
                    }

                    if (settings.alarmEnabled) {
                        Spacer(modifier = Modifier.height(8.dp))
                        val formattedTime = String.format(
                            Locale.KOREA,
                            "%02d:%02d",
                            settings.alarmHour,
                            settings.alarmMinute
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "알람 시간: $formattedTime",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestBlue
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                OutlinedButton(
                                    onClick = {
                                        val prevHour = (settings.alarmHour + 23) % 24
                                        onChangeAlarmTime(prevHour, settings.alarmMinute)
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) { Text("-1시") }
                                OutlinedButton(
                                    onClick = {
                                        val nextHour = (settings.alarmHour + 1) % 24
                                        onChangeAlarmTime(nextHour, settings.alarmMinute)
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) { Text("+1시") }
                                OutlinedButton(
                                    onClick = {
                                        val nextMin = (settings.alarmMinute + 10) % 60
                                        onChangeAlarmTime(settings.alarmHour, nextMin)
                                    },
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) { Text("+10분") }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "이미 공부한 날은 알람 생략",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "9시 전에 일찍 공부했으면 울리지 않아요",
                                    fontSize = 12.sp,
                                    color = Color(0xFF78909C)
                                )
                            }
                            Switch(
                                checked = settings.skipAlarmIfStudiedToday,
                                onCheckedChange = onToggleSkipIfStudied
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "알람 한국어 목소리 스타일",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF455A64)
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val tones = listOf(
                            Triple("😊 다정하게", 0.95f, 1.08f),
                            Triple("⚡ 활기차게", 1.05f, 1.22f),
                            Triple("🧘 차분하게", 0.88f, 0.92f)
                        )
                        tones.forEach { (label, rate, pitch) ->
                            val selected = kotlin.math.abs(settings.koreanAlarmPitch - pitch) < 0.04f
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    onChangeKoreanAlarmTone(rate, pitch)
                                    onPreviewAlarmVoice()
                                },
                                label = { Text(label, fontSize = 12.sp, fontWeight = FontWeight.Bold) }
                            )
                        }
                    }

                    if (koreanVoices.size > 1) {
                        Spacer(modifier = Modifier.height(6.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            FilterChip(
                                selected = settings.koreanVoiceName.isBlank(),
                                onClick = {
                                    onSelectKoreanVoice("")
                                    onPreviewAlarmVoice()
                                },
                                label = { Text("기본 한국어", fontSize = 11.sp) }
                            )
                            koreanVoices.forEach { kv ->
                                FilterChip(
                                    selected = settings.koreanVoiceName == kv.name,
                                    onClick = {
                                        onSelectKoreanVoice(kv.name)
                                        onPreviewAlarmVoice()
                                    },
                                    label = { Text(kv.displayLabel, fontSize = 11.sp) }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onPreviewAlarmVoice,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
                        ) {
                            Text("🔊 알람 미리 듣기", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        OutlinedButton(
                            onClick = {
                                context.startActivity(Intent(context, MorningAlarmActivity::class.java))
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text("⏰ 알람 화면 테스트", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                    }
                }
            }
        }

        // 3. GitHub 인앱 APK 자동 업데이트
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔄 앱 업데이트 (공용 다운로드 허브 연동)",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Text(
                        text = "현재 버전: v${BuildConfig.VERSION_NAME} · 허브: ${settings.githubOwner}/${settings.githubRepo} (${BuildConfig.UPDATE_APP_ID})",
                        fontSize = 12.sp,
                        color = Color(0xFF607D8B)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    when (updateState) {
                        UpdateUiState.Idle -> Unit
                        UpdateUiState.Checking -> {
                            Text("GitHub에서 최신 버전을 확인 중이에요...", fontSize = 14.sp, color = QuestBlue)
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                        }
                        is UpdateUiState.UpToDate -> {
                            Text(
                                text = "✅ 이미 최신 버전(v${updateState.currentVersion})을 사용 중이에요!",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestGreen
                            )
                        }
                        is UpdateUiState.Available -> {
                            Text(
                                text = "🎉 새 버전 v${updateState.info.latestVersion}이 나왔어요!",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestOrange
                            )
                            Text(
                                text = updateState.info.releaseNotes,
                                fontSize = 13.sp,
                                color = Color(0xFF455A64)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { onDownloadUpdate(updateState.info) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = QuestMint)
                            ) {
                                Text("⬇️ GitHub에서 최신 APK 내려받기", fontWeight = FontWeight.Bold)
                            }
                        }
                        is UpdateUiState.Downloading -> {
                            val pct = (updateState.progress * 100).toInt()
                            Text(
                                text = "APK 다운로드 중... $pct%",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestBlue
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            LinearProgressIndicator(
                                progress = { updateState.progress },
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        is UpdateUiState.ReadyToInstall -> {
                            Text(
                                text = "✅ v${updateState.info.latestVersion} 다운로드 완료!",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = QuestGreen
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = { onInstallApk(updateState.apkFile) },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = QuestGold)
                            ) {
                                Text(
                                    text = "📲 지금 바로 업데이트 설치하기",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF1A237E)
                                )
                            }
                        }
                        is UpdateUiState.Error -> {
                            Text(
                                text = "⚠️ ${updateState.message}",
                                fontSize = 13.sp,
                                color = QuestOrange
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = onCheckUpdates,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
                    ) {
                        Text("최신 버전 확인하기", fontWeight = FontWeight.Bold)
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider()
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "공용 다운로드 허브 저장소 주소 (기본: i9eRun / app-releases)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF455A64)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(
                            value = ownerInput,
                            onValueChange = { ownerInput = it },
                            label = { Text("GitHub 계정명") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedTextField(
                            value = repoInput,
                            onValueChange = { repoInput = it },
                            label = { Text("저장소명") },
                            singleLine = true,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    OutlinedButton(
                        onClick = { onSaveGitHubRepo(ownerInput, repoInput) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("저장소 주소 저장")
                    }
                }
            }
        }

        // 4. 포켓몬 키즈폰(ZEM) 설정 가이드
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEBF5FF))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "📱 포켓몬 키즈폰(ZEM) 추천 설정 체크리스트",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "1. 부모님 ZEM 앱에서 '민준이의 영어모험'을 자유 앱(시간 제한 예외)으로 허용해 주세요.\n" +
                            "2. 아침 9시 알람이 정확히 울리도록 기기 설정 > 배터리 최적화에서 이 앱을 '제한 없음'으로 두세요.\n" +
                            "3. 기기 설정 > 일반 > 글자 읽어주기(TTS)에서 영어/한국어 음성 데이터를 추가 다운로드하면 더 다양한 목소리가 나타나요!",
                        fontSize = 13.sp,
                        color = Color(0xFF263238),
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // 5. 부모님 보상 쿠폰 관리 (PIN 보호)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔐 부모님 보상 쿠폰 관리",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    if (!parentUnlocked) {
                        Text(
                            text = "부모님 PIN(기본값: 1234)을 입력하면 미션 보상 쿠폰 문구를 바꿀 수 있어요.",
                            fontSize = 12.sp,
                            color = Color(0xFF607D8B)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = pinInput,
                                onValueChange = { if (it.length <= 4) pinInput = it },
                                label = { Text("PIN 4자리") },
                                visualTransformation = PasswordVisualTransformation(),
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = {
                                    if (pinInput == settings.parentPin) {
                                        parentUnlocked = true
                                    }
                                }
                            ) {
                                Text("열기")
                            }
                        }
                    } else {
                        Spacer(modifier = Modifier.height(8.dp))
                        state.coupons.forEach { coupon ->
                            var titleText by remember(coupon.milestoneDay, coupon.title) {
                                mutableStateOf(coupon.title)
                            }
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                            ) {
                                OutlinedTextField(
                                    value = titleText,
                                    onValueChange = { titleText = it },
                                    label = { Text("${coupon.milestoneDay}일 달성 보상") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                OutlinedButton(
                                    onClick = { onSaveCouponTitle(coupon.milestoneDay, titleText) }
                                ) {
                                    Text("저장")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
