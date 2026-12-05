package com.example.fittreino.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.fittreino.data.FitTreinoDatabase
import com.example.fittreino.data.api.RetrofitClient
import com.example.fittreino.data.datasource.LocalDataSource
import com.example.fittreino.data.datasource.RemoteDataSource
import com.example.fittreino.data.repository.HelderViniciusRepository
import com.example.fittreino.data.repository.LuizEdsonRepository

class FitTreinoViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = FitTreinoDatabase.getInstance(application)
        val localDataSource = LocalDataSource(
            helderDao = database.helderViniciusMealDao(),
            luizDao = database.luizEdsonWorkoutDao()
        )
        val remoteDataSource = RemoteDataSource(RetrofitClient.service)
        val helderRepository = HelderViniciusRepository(localDataSource, remoteDataSource)
        val luizRepository = LuizEdsonRepository(localDataSource, remoteDataSource)

        return when (modelClass) {
            LuizEdsonWorkoutViewModel::class.java -> LuizEdsonWorkoutViewModel(luizRepository)
            LuizEdsonTodoViewModel::class.java -> LuizEdsonTodoViewModel(luizRepository)
            HelderViniciusMealViewModel::class.java -> HelderViniciusMealViewModel(helderRepository)
            HelderViniciusPostViewModel::class.java -> HelderViniciusPostViewModel(helderRepository)
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        } as T
    }
}
