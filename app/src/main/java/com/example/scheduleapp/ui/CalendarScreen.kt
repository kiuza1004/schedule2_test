package com.example.scheduleapp.ui

import androidx.compose.foundation.BorderStroke // 필수 추가: BorderStroke 에러 해결
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.scheduleapp.data.AnniversaryEntity
import com.example.scheduleapp.data.ScheduleEntity
import com.example.scheduleapp.ui.theme.*
import com.example.scheduleapp.util.DateUtils
import com.example.scheduleapp.util.LunarCalendarHelper
import java.util.*
import java.time.LocalDate // 필수 추가: LocalDate 사용

@Composable
fun CalendarScreen(viewModel: MainViewModel) {
    val viewYear by viewModel.viewYear.collectAsState()
    val viewMonth by viewModel.viewMonth.collectAsState()
    val selectedKey by viewModel.selectedKey.collectAsState()
    val schedules by viewModel.schedulesForSelectedDate.collectAsState()
    val anniversaries by viewModel.anniversariesForSelectedDate.collectAsState()

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var showScheduleForm by remember { mutableStateOf(false) }
    var showAnniversaryForm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            HeaderSection()
        },
        containerColor = Bg
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                CalendarCard(
                    year = viewYear,
                    month = viewMonth,
                    selectedKey = selectedKey,
                    onNavigate = viewModel::navigateMonth,
                    onDateSelect = viewModel::selectDate
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                ExpandableCard(
                    title = "일정 · 메모",
                    isExpanded = true,
                    content = {
                        ScheduleSection(
                            selectedKey = selectedKey,
                            schedules = schedules,
                            anniversaries = anniversaries,
                            onSave = { viewModel.saveSchedule(it) },
                            onDelete = { viewModel.deleteSchedule(it) }
                        )
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
                ExpandableCard(
                    title = "기념일",
                    isExpanded = false,
                    content = {
                        AnniversarySection(
                            onSave = { viewModel.saveAnniversary(it) }
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "일정 관리",
            style = Typography.titleLarge,
            color = Text
        )
    }
}

@Composable
fun CalendarCard(
    year: Int,
    month: Int,
    selectedKey: String,
    onNavigate: (Int) -> Unit,
    onDateSelect: (String) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Surface),
        border = BorderStroke(1.dp, Border), // BorderStroke를 위해 foundation 임포트 필요
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { onNavigate(-1) }) {
                    Icon(Icons.Default.ChevronLeft, "Previous", tint = Text)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "${year}년 ${month}월",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = Text
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = { onDateSelect(DateUtils.toDateKey(Date())) },
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Bg),
                        border = BorderStroke(1.dp, Border),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("당일", fontSize = 12.sp, color = Accent)
                    }
                }
                IconButton(onClick = { onNavigate(1) }) {
                    Icon(Icons.Default.ChevronRight, "Next", tint = Text)
                }
            }

            Row(modifier = Modifier.fillMaxWidth()) {
                val days = listOf("일", "월", "화", "수", "목", "금", "토")
                days.forEach { day ->
                    Text(
                        text = day,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp,
                        color = Muted
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            val startWeekday = DateUtils.getStartWeekday(year, month - 1)
            val daysInMonth = DateUtils.getDaysInMonth(year, month - 1)
            val totalCells = ((startWeekday + daysInMonth + 6) / 7) * 7

            for (row in 0 until (totalCells / 7)) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    for (col in 0 until 7) {
                        val dayIndex = row * 7 + col
                        val dayNum = dayIndex - startWeekday + 1
                        val modifier = Modifier.weight(1f).aspectRatio(1f)

                        if (dayNum in 1..daysInMonth) {
                            val dateKey = String.format("%04d-%02d-%02d", year, month, dayNum)
                            val isSelected = dateKey == selectedKey
                            val isToday = dateKey == DateUtils.toDateKey(Date())

                            CalendarCell(
                                day = dayNum,
                                lunar = LunarCalendarHelper.getLunarDayLabel(
                                    DateUtils.parseDateKey(dateKey) ?: Date()
                                ),
                                isSelected = isSelected,
                                isToday = isToday,
                                onClick = { onDateSelect(dateKey) },
                                modifier = modifier
                            )
                        } else {
                            Box(modifier = modifier)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CalendarCell(
    day: Int,
    lunar: String,
    isSelected: Boolean,
    isToday: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(2.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (isToday) TodayBg else Surface2)
            .border(
                width = if (isSelected) 2.dp else if (isToday) 1.dp else 0.dp,
                color = if (isSelected) Accent2 else if (isToday) Accent else Color.Transparent,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 2.dp)
        ) {
            Text(
                text = day.toString(),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Text
            )
            Text(
                text = lunar,
                fontSize = 10.sp,
                color = Muted
            )
        }
    }
}

@Composable
fun ExpandableCard(
    title: String,
    isExpanded: Boolean,
    content: @Composable () -> Unit
) {
    var expanded by remember { mutableStateOf(isExpanded) }
    Card(
        colors = CardDefaults.cardColors(containerColor = Surface),
        border = BorderStroke(1.dp, Border),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Surface2)
                    .clickable { expanded = !expanded }
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(title, fontWeight = FontWeight.SemiBold, color = Text)
                Icon(
                    if (expanded) Icons.Default.ArrowDropDown else Icons.Default.ArrowRight,
                    contentDescription = null,
                    tint = Muted
                )
            }
            if (expanded) {
                Box(modifier = Modifier.padding(12.dp)) {
                    content()
                }
            }
        }
    }
}

@Composable
fun ScheduleSection(
    selectedKey: String,
    schedules: List<ScheduleEntity>,
    anniversaries: List<AnniversaryEntity>,
    onSave: (ScheduleEntity) -> Unit,
    onDelete: (ScheduleEntity) -> Unit
) {
    Column {
        Text("선택한 날짜: $selectedKey", fontSize = 12.sp, color = Accent, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))

        var memo by remember { mutableStateOf("") }
        TextField(
            value = memo,
            onValueChange = { memo = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("내용을 입력하세요") },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Bg,
                unfocusedContainerColor = Bg,
                focusedTextColor = Text,
                unfocusedTextColor = Text
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = {
                if (memo.isNotBlank()) {
                    onSave(ScheduleEntity(dateKey = selectedKey, memo = memo))
                    memo = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Accent)
        ) {
            Text("일정 저장")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Text("등록된 일정 내역", style = Typography.labelSmall, color = Muted)

        schedules.forEach { s ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(s.memo, color = Text)
                IconButton(onClick = { onDelete(s) }) {
                    Icon(Icons.Default.Delete, null, tint = Danger)
                }
            }
        }
    }
}

@Composable
fun AnniversarySection(onSave: (AnniversaryEntity) -> Unit) {
    Text("기념일 관리 UI (추후 구현)", color = Muted)
}
