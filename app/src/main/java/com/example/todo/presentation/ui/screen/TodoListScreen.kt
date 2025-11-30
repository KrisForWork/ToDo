package com.example.todo.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.todo.domain.model.TodoItem
import com.example.todo.presentation.ui.component.TodoListItem

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    isLoading: Boolean = false,
    onTodoClick: (TodoItem) -> Unit,
    onTodoChecked: (TodoItem) -> Unit,
    modifier: Modifier = Modifier
) {
    if (isLoading) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else if (todos.isEmpty()) {
        Box(
            modifier = modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Нет задач")
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(todos) { todo ->
                TodoListItem(
                    todo = todo,
                    onItemClick = onTodoClick,
                    onCheckedChange = onTodoChecked,
                    modifier = Modifier.fillMaxWidth()
                )
                Divider()
            }
        }
    }
}