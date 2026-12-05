package com.example.fittreino.data.datasource

import com.example.fittreino.data.api.FitTreinoApiService
import com.example.fittreino.data.api.HelderViniciusPostResponse
import com.example.fittreino.data.api.LuizEdsonTodoResponse

class RemoteDataSource(private val service: FitTreinoApiService) {
    suspend fun getHelderPosts(): List<HelderViniciusPostResponse> =
        service.getHelderViniciusPosts()

    suspend fun getLuizTodos(): List<LuizEdsonTodoResponse> =
        service.getLuizEdsonTodos()
}
