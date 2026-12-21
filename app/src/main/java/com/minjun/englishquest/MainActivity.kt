package com.minjun.englishquest

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.Color as AndroidColor
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.minjun.englishquest.engine.GameSfx
import com.minjun.englishquest.engine.ProgressionEngine
import com.minjun.englishquest.model.QuestStage
import com.minjun.englishquest.ui.MainViewModel
import com.minjun.englishquest.ui.UpdateUiState
import com.minjun.englishquest.ui.screens.CalendarAndBadgesScreen
import com.minjun.englishquest.ui.screens.HomeScreen
import com.minjun.englishquest.ui.screens.QuestScreen
import com.minjun.englishquest.ui.screens.RewardCelebrationDialog
import com.minjun.englishquest.ui.screens.SettingsScreen
import com.minjun.englishquest.ui.screens.StudyGuideScreen
import com.minjun.englishquest.ui.theme.MinjunEnglishQuestTheme
import com.minjun.englishquest.ui.theme.QuestGold
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                AndroidColor.TRANSPARENT,
                AndroidColor.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                AndroidColor.WHITE,
                AndroidColor.WHITE
            )
        )
        setContent {
            MinjunEnglishQuestTheme {
                MinjunEnglishQuestApp()
            }
        }
    }
}

@Composable
fun MinjunEnglishQuestApp(vm: MainViewModel = viewModel()) {
    val context = LocalContext.current
    val progressState by vm.progressState.collectAsState()
    val quest by vm.quest.collectAsState()
    val pendingReward by vm.pendingReward.collectAsState()
    val updateState by vm.updateState.collectAsState()
    val englishVoices by vm.availableEnglishVoices.collectAsState()
    val koreanVoices by vm.availableKoreanVoices.collectAsState()

    var selectedTab by remember { mutableIntStateOf(0) }
    var studyGuideDay by remember { mutableIntStateOf(ProgressionEngine.nextRecommendedDay(progressState)) }
    var inQuest by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { }

    LaunchedEffect(Unit) {
        val needed = buildList {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED
            ) {
                add(Manifest.permission.RECORD_AUDIO)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                add(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
        if (needed.isNotEmpty()) {
            permissionLauncher.launch(needed.toTypedArray())
        }
        vm.checkForUpdates(silent = true)
    }

    val installApkAction: (File) -> Unit = { apkFile ->
        if (vm.updater.canInstallApk()) {
            vm.updater.launchApkInstaller(apkFile)
        } else {
            Toast.makeText(
                context,
                "업데이트 설치를 위해 '이 출처 허용'을 켜 주세요!",
                Toast.LENGTH_LONG
            ).show()
            context.startActivity(vm.updater.buildInstallPermissionIntent())
        }
    }

    if (inQuest) {
        QuestScreen(
            quest = quest,
            dayProgress = progressState.dayProgressMap[quest.lesson.day],
            voicePreset = progressState.settings.voicePreset,
            hintLevel = progressState.settings.hintLevel,
            onBack = {
                vm.playSfx(GameSfx.CLICK)
                vm.stopUserSpeaking()
                vm.speechController.stopSpeaking()
                inQuest = false
            },
            onJumpToStage = { stage -> vm.jumpToStage(stage) },
            onCompleteStage1 = { vm.completeStage1AndAdvance() },
            onSwapRole = { vm.swapSpeakingRole() },
            onCycleVoicePreset = {
                vm.cycleVoicePreset()
                Toast.makeText(
                    context,
                    "목소리 변경: ${vm.progressState.value.settings.voicePreset.labelKo}",
                    Toast.LENGTH_SHORT
                ).show()
            },
            onCycleHint = { vm.cycleHintLevel() },
            onSpeakText = { vm.speakLine(it) },
            onMicClick = {
                val hasAudio = ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.RECORD_AUDIO
                ) == PackageManager.PERMISSION_GRANTED

                if (!hasAudio) {
                    permissionLauncher.launch(arrayOf(Manifest.permission.RECORD_AUDIO))
                } else if (quest.isListening) {
                    vm.stopUserSpeaking()
                } else {
                    vm.startUserSpeaking()
                }
            },
            onSkipSpeakingTurn = { vm.skipOrNextSpeakingTurn() },
            onTypingInputChange = { vm.updateTypingInput(it) },
            onTypingHintClick = { vm.requestTypingHint() },
            onTypingSubmit = { vm.submitTypingAnswer() },
            onTypingSkip = { vm.revealAndSkipTypingWord() },
            onTapPoolToken = { vm.tapScramblePoolToken(it) },
            onTapSelectedToken = { vm.tapSelectedScrambleToken(it) },
            onClearScramble = { vm.clearSelectedScrambleTokens() },
            onSubmitScramble = { vm.submitScrambleAnswer() },
            onSkipScramble = { vm.revealAndSkipScrambleQuestion() }
        )
    } else {
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                NavigationBar(
                    containerColor = Color.White,
                    windowInsets = NavigationBarDefaults.windowInsets
                ) {
                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = {
                            vm.playSfx(GameSfx.CLICK)
                            selectedTab = 0
                        },
                        icon = { Icon(Icons.Rounded.SportsEsports, contentDescription = "퀘스트") },
                        label = { Text("게임 퀘스트", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = {
                            vm.playSfx(GameSfx.CLICK)
                            selectedTab = 1
                        },
                        icon = { Icon(Icons.AutoMirrored.Rounded.MenuBook, contentDescription = "단어와 문법") },
                        label = { Text("단어·문법", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = {
                            vm.playSfx(GameSfx.CLICK)
                            selectedTab = 2
                        },
                        icon = { Icon(Icons.Rounded.EmojiEvents, contentDescription = "출석과 보상") },
                        label = { Text("트로피·보상", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = {
                            vm.playSfx(GameSfx.CLICK)
                            selectedTab = 3
                        },
                        icon = { Icon(Icons.Rounded.Settings, contentDescription = "설정") },
                        label = { Text("음성·설정", fontSize = 11.sp, fontWeight = FontWeight.Bold) }
                    )
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                val availableUpdate = updateState as? UpdateUiState.Available
                if (availableUpdate != null && selectedTab != 3) {
                    Surface(
                        color = QuestGold,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "🎉 새 버전 v${availableUpdate.info.latestVersion} 업데이트 가능!",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF1A237E),
                                modifier = Modifier.weight(1f)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            TextButton(onClick = { selectedTab = 3 }) {
                                Text(
                                    text = "업데이트 →",
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFF1A237E)
                                )
                            }
                        }
                    }
                }

                Box(modifier = Modifier.weight(1f)) {
                    when (selectedTab) {
                        0 -> HomeScreen(
                            state = progressState,
                            onStartQuest = { day, stage ->
                                vm.startQuest(day, stage)
                                inQuest = true
                            },
                            onTapPartner = {
                                vm.playSfx(GameSfx.COIN)
                                vm.previewEnglishVoice("Let's play and learn English, Minjun!")
                            }
                        )
                        1 -> StudyGuideScreen(
                            selectedDay = studyGuideDay,
                            onSelectDay = {
                                vm.playSfx(GameSfx.CLICK)
                                studyGuideDay = it
                            },
                            onSpeakEnglish = { vm.speakLine(it) },
                            onStartRoleplay = { day, _ ->
                                vm.startQuest(day, QuestStage.STAGE_1_BRIEFING)
                                inQuest = true
                            }
                        )
                        2 -> CalendarAndBadgesScreen(
                            state = progressState,
                            onSelectDay = { day ->
                                vm.startQuest(day, QuestStage.STAGE_1_BRIEFING)
                                inQuest = true
                            },
                            onClaimCoupon = { milestone ->
                                vm.markCouponClaimed(milestone)
                                Toast.makeText(context, "쿠폰을 사용했어요! 🎁", Toast.LENGTH_SHORT).show()
                            }
                        )
                        else -> SettingsScreen(
                            state = progressState,
                            updateState = updateState,
                            englishVoices = englishVoices,
                            koreanVoices = koreanVoices,
                            onApplyVoicePreset = { vm.applyVoicePreset(it) },
                            onSelectVoiceAccent = { vm.setVoiceAccent(it) },
                            onChangeSpeechRate = { vm.setSpeechRate(it) },
                            onChangeSpeechPitch = { vm.setSpeechPitch(it) },
                            onSelectEnglishVoice = { vm.setEnglishVoiceName(it) },
                            onSelectKoreanVoice = { vm.setKoreanVoiceName(it) },
                            onChangeKoreanAlarmTone = { r, p -> vm.setKoreanAlarmTone(r, p) },
                            onRefreshVoices = { vm.refreshDeviceVoices() },
                            onPreviewEnglishVoice = { vm.previewEnglishVoice() },
                            onToggleSfx = { vm.setSfxEnabled(it) },
                            onToggleAlarm = { enabled -> vm.updateAlarmSettings(enabled = enabled) },
                            onChangeAlarmTime = { h, m -> vm.updateAlarmSettings(hour = h, minute = m) },
                            onToggleSkipIfStudied = { skip ->
                                vm.updateAlarmSettings(skipIfStudiedToday = skip)
                            },
                            onPreviewAlarmVoice = { vm.previewAlarmVoice() },
                            onCheckUpdates = { vm.checkForUpdates(silent = false) },
                            onDownloadUpdate = { info -> vm.downloadAndPrepareUpdate(info) },
                            onInstallApk = installApkAction,
                            onSaveGitHubRepo = { owner, repo ->
                                vm.updateGitHubRepo(owner, repo)
                                Toast.makeText(context, "저장소 주소를 저장했어요!", Toast.LENGTH_SHORT).show()
                            },
                            onSaveCouponTitle = { milestone, title ->
                                vm.updateParentCoupon(milestone, title)
                                Toast.makeText(context, "보상 쿠폰 문구를 저장했어요!", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }
        }
    }

    val reward = pendingReward
    if (reward != null) {
        RewardCelebrationDialog(
            summary = reward,
            onNextDayOrContinue = {
                vm.dismissRewardDialog()
                val nextDay = (reward.day + 1).coerceAtMost(30)
                vm.startQuest(nextDay, QuestStage.STAGE_1_BRIEFING)
                inQuest = true
            },
            onCloseToHome = {
                vm.dismissRewardDialog()
                inQuest = false
            }
        )
    }
}
