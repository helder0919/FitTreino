package com.example.fittreino.data.repository

import com.example.fittreino.data.HelderViniciusMealEntity
import com.example.fittreino.data.api.HelderViniciusPostResponse
import com.example.fittreino.data.datasource.LocalDataSource
import com.example.fittreino.data.datasource.RemoteDataSource

class HelderViniciusRepository(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) {
    suspend fun getMeals(): List<HelderViniciusMealEntity> {
        localDataSource.seedHelderMealsIfEmpty()
        return localDataSource.getHelderMeals()
    }

    suspend fun getPosts(): List<HelderViniciusPostResponse> =
        remoteDataSource.getHelderPosts()
}
