package com.example.plinktasks
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.*
import com.example.plinktasks.ui.theme.AppThemeColors
import com.example.plinktasks.ui.theme.DefaultTheme

class TaskViewModel : ViewModel() {
    private var taskIdCounter = 0
    val tasks = mutableStateListOf<Task>()

    // Переменная для текущего стиля оформления
    var currentTheme by mutableStateOf(DefaultTheme)

    // Переменная состояния меню стилей
    var isMenuOpen by mutableStateOf(false)

    fun toggleMenu() {
        isMenuOpen = !isMenuOpen // Открывает/закрывает меню [cite: 159]
    }

    fun selectTheme(theme: AppThemeColors) {
        currentTheme = theme
        isMenuOpen = false // Смена оформления приложения [cite: 158]
    }

    fun addTask() {
        tasks.add(Task(taskIdCounter++, "Задача", "Описание"))
    }

    fun updateTask(id: Int, newTitle: String, newDescription: String) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) tasks[index] = tasks[index].copy(title = newTitle, description = newDescription)
    }

    fun toggleTaskCompletion(id: Int) {
        val index = tasks.indexOfFirst { it.id == id }
        if (index != -1) tasks[index] = tasks[index].copy(isCompleted = !tasks[index].isCompleted)
    }

    // Функция для Drag-and-Drop: перемещение задач в списке
    fun moveTask(fromIndex: Int, toIndex: Int) {
        tasks.apply {
            val task = removeAt(fromIndex)
            add(toIndex, task)
        }
    }
}