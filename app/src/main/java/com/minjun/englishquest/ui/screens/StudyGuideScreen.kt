package com.minjun.englishquest.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.minjun.englishquest.data.CurriculumData
import com.minjun.englishquest.data.StudyGuideData
import com.minjun.englishquest.model.GrammarPoint
import com.minjun.englishquest.model.LessonDay
import com.minjun.englishquest.model.SpeakingRole
import com.minjun.englishquest.model.VocabItem
import com.minjun.englishquest.ui.theme.QuestBlue
import com.minjun.englishquest.ui.theme.QuestDeepBlue
import com.minjun.englishquest.ui.theme.QuestGold
import com.minjun.englishquest.ui.theme.QuestGreen
import com.minjun.englishquest.ui.theme.QuestMint
import com.minjun.englishquest.ui.theme.QuestOrange

@Composable
fun StudyGuideScreen(
    selectedDay: Int,
    onSelectDay: (Int) -> Unit,
    onSpeakEnglish: (String) -> Unit,
    onStartRoleplay: (day: Int, role: SpeakingRole) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedWeekFilter by remember { mutableIntStateOf(0) } // 0 = 전체, 1..4 = 주차

    val filteredDays = remember(searchQuery, selectedWeekFilter) {
        val q = searchQuery.trim().lowercase()
        CurriculumData.allDays.filter { day ->
            val weekMatch = selectedWeekFilter == 0 || day.week == selectedWeekFilter
            if (!weekMatch) return@filter false
            if (q.isEmpty()) return@filter true

            val guide = StudyGuideData.getGuide(day.day)
            day.title.lowercase().contains(q) ||
                day.subtitle.lowercase().contains(q) ||
                "day ${day.day}".contains(q) ||
                day.lines.any { it.english.lowercase().contains(q) || it.korean.lowercase().contains(q) } ||
                guide.keyWords.any { it.word.lowercase().contains(q) || it.meaning.lowercase().contains(q) } ||
                guide.grammarPoints.any {
                    it.pattern.lowercase().contains(q) || it.explanation.lowercase().contains(q)
                }
        }
    }

    val activeDay: LessonDay = filteredDays.firstOrNull { it.day == selectedDay }
        ?: filteredDays.firstOrNull()
        ?: CurriculumData.getDay(selectedDay)
    val guide = StudyGuideData.getGuide(activeDay.day)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. 헤더 + 검색바 + 주차 필터
        item {
            Column {
                Text(
                    text = "📖 전체 다이얼로그 단어·문법 사전",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = QuestDeepBlue
                )
                Text(
                    text = "30일 전체 대화의 단어와 쉬운 문법을 미리 보고 발음도 들어봐요!",
                    fontSize = 13.sp,
                    color = Color(0xFF607D8B)
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("단어·문법·주제 검색 (예: Can, 날씨, soccer)") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Rounded.Clear, contentDescription = "지우기")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                // 주차 필터 칩
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val filters = listOf(0 to "전체 30일", 1 to "1주차", 2 to "2주차", 3 to "3주차", 4 to "4주차·파이널")
                    items(filters) { (weekNum, label) ->
                        FilterChip(
                            selected = selectedWeekFilter == weekNum,
                            onClick = { selectedWeekFilter = weekNum },
                            label = { Text(label, fontWeight = FontWeight.Bold, fontSize = 12.sp) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Day 가로 선택 바
                if (filteredDays.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFFFF3E0),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "검색 결과가 없어요. 다른 단어(예: What, Can, 위치)로 찾아보세요!",
                            fontSize = 13.sp,
                            color = QuestOrange,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(filteredDays, key = { it.day }) { dayItem ->
                            val isSelected = dayItem.day == activeDay.day
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) QuestBlue else Color.White,
                                shadowElevation = if (isSelected) 3.dp else 1.dp,
                                modifier = Modifier.clickable { onSelectDay(dayItem.day) }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(text = dayItem.badgeEmoji, fontSize = 16.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Day ${dayItem.day}",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (isSelected) Color.White else QuestDeepBlue
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 2. 선택된 Day 요약 & 바로 연습하기 버튼
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFEBF5FF)),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = activeDay.badgeEmoji, fontSize = 30.sp)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "DAY ${activeDay.day} · ${activeDay.title}",
                                fontSize = 19.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = QuestDeepBlue
                            )
                            Text(
                                text = activeDay.subtitle,
                                fontSize = 13.sp,
                                color = Color(0xFF455A64)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Button(
                        onClick = { onStartRoleplay(activeDay.day, SpeakingRole.APP_A_USER_B) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = QuestBlue)
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "DAY ${activeDay.day} 대화 연습 시작하기",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // 3. 핵심 단어장 카드 (탭하면 발음 재생!)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "📚 오늘의 핵심 단어 (${guide.keyWords.size}개)",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Text(
                        text = "단어를 누르면 설정한 영어 목소리로 발음을 들려줘요!",
                        fontSize = 12.sp,
                        color = Color(0xFF78909C)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    guide.keyWords.forEachIndexed { idx, vocab ->
                        VocabRowItem(
                            vocab = vocab,
                            onSpeak = { onSpeakEnglish(vocab.word) }
                        )
                        if (idx < guide.keyWords.lastIndex) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 6.dp),
                                color = Color(0xFFEDF2F7)
                            )
                        }
                    }
                }
            }
        }

        // 4. 핵심 문법 & 표현 설명 카드
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "🧩 쉬운 문법 · 핵심 패턴 설명",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    guide.grammarPoints.forEachIndexed { index, gp ->
                        GrammarPointCard(
                            index = index + 1,
                            point = gp,
                            onSpeakExample = { onSpeakEnglish(gp.exampleEn) }
                        )
                        if (index < guide.grammarPoints.lastIndex) {
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = Color(0xFFFFF8E1),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "💡 민준이 꿀팁: ${guide.studyTip}",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5D4037),
                            modifier = Modifier.padding(12.dp),
                            lineHeight = 19.sp
                        )
                    }
                }
            }
        }

        // 5. 전체 다이얼로그 대본 미리보기 (각 문장 듣기 가능)
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "💬 DAY ${activeDay.day} 전체 대화문",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = QuestDeepBlue
                    )
                    Text(
                        text = "A와 B 전체 대화를 한눈에 보면서 발음을 들어보세요.",
                        fontSize = 12.sp,
                        color = Color(0xFF78909C)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    activeDay.lines.forEach { line ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (line.speaker == "A") Color(0xFFF3F8FF) else Color(0xFFF1F8F6),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { onSpeakEnglish(line.english) }
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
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
                                        fontSize = 13.sp,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = line.english,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF1A233A)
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
                                    tint = QuestBlue,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VocabRowItem(
    vocab: VocabItem,
    onSpeak: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onSpeak)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = vocab.word,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF1A233A)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFE3F2FD)
                ) {
                    Text(
                        text = vocab.pronunciation,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = QuestDeepBlue,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Text(
                text = vocab.meaning,
                fontSize = 13.sp,
                color = Color(0xFF455A64)
            )
        }
        IconButton(onClick = onSpeak) {
            Icon(
                Icons.AutoMirrored.Rounded.VolumeUp,
                contentDescription = "단어 발음 듣기",
                tint = QuestBlue
            )
        }
    }
}

@Composable
private fun GrammarPointCard(
    index: Int,
    point: GrammarPoint,
    onSpeakExample: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF8FAFF),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = QuestGold.copy(alpha = 0.28f)
            ) {
                Text(
                    text = "포인트 $index · ${point.pattern}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF3E2723),
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = point.explanation,
                fontSize = 13.sp,
                color = Color(0xFF263238),
                lineHeight = 20.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFE8F5E9),
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onSpeakExample)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "예문: ${point.exampleEn}",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = QuestGreen
                        )
                        Text(
                            text = point.exampleKo,
                            fontSize = 12.sp,
                            color = Color(0xFF2E7D32)
                        )
                    }
                    Icon(
                        Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = "예문 듣기",
                        tint = QuestGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
