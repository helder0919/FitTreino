package com.example.fittreino.data.repository

import com.example.fittreino.data.LuizEdsonWorkoutEntity
import com.example.fittreino.data.api.LuizEdsonTodoResponse
import com.example.fittreino.data.datasource.LocalDataSource
import com.example.fittreino.data.datasource.RemoteDataSource

class LuizEdsonRepository(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) {
    suspend fun getWorkouts(): List<LuizEdsonWorkoutEntity> {
        localDataSource.seedLuizWorkoutsIfEmpty()
        return localDataSource.getLuizWorkouts()
    }

    suspend fun getTodos(): List<LuizEdsonTodoResponse> =
        remoteDataSource.getLuizTodos()
}
