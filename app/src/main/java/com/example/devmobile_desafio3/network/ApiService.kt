package com.example.devmobile_desafio3.network

import com.example.devmobile_desafio3.data.Client
import retrofit2.http.GET

interface ApiService {
    @GET("clients")
    suspend fun getClients(): List<Client>
}
