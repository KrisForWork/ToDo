package com.example.todo.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todo.presentation.ui.screen.TodoDetailScreen
import com.example.todo.presentation.ui.screen.TodoListScreen
import com.example.todo.presentation.viewmodel.TodoViewModel
import androidx.compose.runtime.collectAsState

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    viewModel: TodoViewModel = hiltViewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.TodoList.route
    ) {
        composable(Screen.TodoList.route) {
            TodoListScreen(
                todos = viewModel.todos.collectAsState().value,
                isLoading = viewModel.isLoading.collectAsState().value, // Добавляем параметр загрузки
                onTodoClick = { todo ->
                    navController.navigate(Screen.TodoDetail.createRoute(todo.id))
                },
                onTodoChecked = { todo ->
                    viewModel.toggleTodo(todo.id)
                }
            )
        }

        composable(Screen.TodoDetail.route) { navBackStackEntry ->
            val todoId = navBackStackEntry.arguments?.getString("todoId")?.toIntOrNull() ?: 0
            val todo = viewModel.todos.value.find { it.id == todoId }

            if (todo != null) {
                TodoDetailScreen(
                    todo = todo,
                    onBackClick = { navController.navigateUp() }
                )
            }
        }
    }
}