package com.example.todo.di

import android.content.Context
import com.example.todo.data.local.TodoDao
import com.example.todo.data.local.TodoDatabase
import com.example.todo.data.local.TodoJsonDataSource
import com.example.todo.data.repository.TodoRepositoryImpl
import com.example.todo.domain.repository.TodoRepository
import com.example.todo.domain.usecase.GetTodosUseCase
import com.example.todo.domain.usecase.ToggleTodoUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideTodoDatabase(@ApplicationContext context: Context): TodoDatabase {
        return TodoDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideTodoDao(database: TodoDatabase): TodoDao {
        return database.todoDao()
    }

    @Provides
    @Singleton
    fun provideTodoJsonDataSource(@ApplicationContext context: Context): TodoJsonDataSource {
        return TodoJsonDataSource(context)
    }

    @Provides
    @Singleton
    fun provideTodoRepository(
        dataSource: TodoJsonDataSource,
        todoDao: TodoDao
    ): TodoRepository {
        return TodoRepositoryImpl(dataSource, todoDao)
    }

    @Provides
    @Singleton
    fun provideGetTodosUseCase(repository: TodoRepository): GetTodosUseCase {
        return GetTodosUseCase(repository)
    }

    @Provides
    @Singleton
    fun provideToggleTodoUseCase(repository: TodoRepository): ToggleTodoUseCase {
        return ToggleTodoUseCase(repository)
    }
}