package com.minjun.englishquest.ui.screens

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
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
import com.minjun.englishquest.model.UserProgressState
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

@Composable
fun SettingsScreen(
    state: UserProgressState,
    updateState: UpdateUiState,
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

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. 아침 9시 음성 알람 설정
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
                            Text("🔊 소리 미리 듣기", fontWeight = FontWeight.Bold, fontSize = 13.sp)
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

        // 2. GitHub 인앱 APK 자동 업데이트
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🔄 앱 업데이트 (GitHub 자동 연동)",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Text(
                        text = "현재 버전: v${BuildConfig.VERSION_NAME} (코드 ${BuildConfig.VERSION_CODE})",
                        fontSize = 13.sp,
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
                        text = "GitHub 저장소 연결 주소",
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

        // 3. 포켓몬 키즈폰(ZEM) 설정 가이드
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
                            "3. 인앱 자동 업데이트 시 최초 1회 '출처를 알 수 없는 앱 설치 허용'을 켜 주세요.",
                        fontSize = 13.sp,
                        color = Color(0xFF263238),
                        lineHeight = 20.sp
                    )
                }
            }
        }

        // 4. 부모님 보상 쿠폰 관리 (PIN 보호)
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
