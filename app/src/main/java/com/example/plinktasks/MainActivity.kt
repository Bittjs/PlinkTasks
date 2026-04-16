package com.example.plinktasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items as gridItems
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.plinktasks.ui.theme.AppThemeColors
import com.example.plinktasks.ui.theme.availableThemes

class MainActivity : ComponentActivity() {
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen(viewModel = viewModel)
        }
    }
}

@Composable
fun MainScreen(viewModel: TaskViewModel) {
    val theme = viewModel.currentTheme
    var showCompleted by remember { mutableStateOf(false) }
    val allTasks = viewModel.tasks

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(theme.bgStart, theme.bgEnd)))
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                IconButton(onClick = { viewModel.toggleMenu() }) {
                    Icon(
                        Icons.Default.Menu,
                        contentDescription = "Меню стилей",
                        tint = if (viewModel.isMenuOpen) theme.menuActive else Color.White
                    )
                }
            }

            if (viewModel.isMenuOpen) {
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = theme.taskBg)
                ) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(3),
                        modifier = Modifier.padding(16.dp)
                    ) {
                        gridItems(availableThemes) { styleOption ->
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .padding(4.dp)
                                    .clip(CircleShape)
                                    .background(Brush.linearGradient(listOf(styleOption.bgStart, styleOption.bgEnd)))
                                    .clickable { viewModel.selectTheme(styleOption) }
                            )
                        }
                    }
                }
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(items = allTasks, key = { it.id }) { task ->
                    if (task.isCompleted == showCompleted) {
                        TaskItem(
                            task = task,
                            theme = theme,
                            onUpdate = { t, d -> viewModel.updateTask(task.id, t, d) },
                            onToggle = { viewModel.toggleTaskCompletion(task.id) }
                        )
                    }
                }

                if (!showCompleted) {
                    item {
                        Button(
                            onClick = { viewModel.addTask() },
                            colors = ButtonDefaults.buttonColors(containerColor = theme.buttonBg),
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Добавить", tint = theme.bgEnd)
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(theme.completedBg, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .clickable { showCompleted = !showCompleted }
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (showCompleted) "Скрыть выполненные" else "Выполненные задачи",
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun TaskItem(
    task: Task,
    theme: AppThemeColors,
    onUpdate: (String, String) -> Unit,
    onToggle: () -> Unit
) {
    var isEditing by remember { mutableStateOf(false) }
    var titleText by remember { mutableStateOf(task.title) }
    var descText by remember { mutableStateOf(task.description) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { isEditing = !isEditing },
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(containerColor = theme.taskBg)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                if (isEditing && !task.isCompleted) {
                    // Используем BasicTextField, чтобы не было фона и линий
                    BasicTextField(
                        value = titleText,
                        onValueChange = { titleText = it; onUpdate(it, descText) },
                        textStyle = TextStyle(fontWeight = FontWeight.Bold, color = Color.Black),
                        cursorBrush = SolidColor(Color.Black),
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp)
                    )
                    BasicTextField(
                        value = descText,
                        onValueChange = { descText = it; onUpdate(titleText, it) },
                        textStyle = TextStyle(color = Color.Black),
                        cursorBrush = SolidColor(Color.Black),
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    Text(text = task.title, fontWeight = FontWeight.Bold, color = Color.Black)
                    Text(text = task.description, color = Color.Black)
                }
            }

            IconButton(onClick = onToggle) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(if (task.isCompleted) theme.actionElement else Color.Transparent)
                        .padding(2.dp)
                ) {
                    if (task.isCompleted) {
                        Icon(Icons.Default.Check, contentDescription = "Выполнено", tint = theme.bgEnd)
                    } else {
                        // Просто пустой квадрат с цветом темы
                        Box(modifier = Modifier.fillMaxSize().background(theme.actionElement))
                    }
                }
            }
        }
    }
}