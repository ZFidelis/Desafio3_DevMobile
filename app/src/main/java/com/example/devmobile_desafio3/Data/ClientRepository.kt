package com.example.devmobile_desafio3.data

import android.util.Log
import com.example.devmobile_desafio3.network.ApiService

class ClientRepository(
    private val clientDao: ClientDao,
    private val apiService: ApiService
) {
    val clients = clientDao.getAllClients()

    suspend fun refreshClients() {
        try {
            val clientsFromApi = apiService.getClients()
            clientsFromApi.forEach { client ->
                clientDao.upsertClient(client)
            }
        } catch (e: Exception) {
            Log.e("ClientRepository", "Falha ao buscar clientes da rede: ${e.message}")
        }
    }

    suspend fun upsertClient(client: Client) {
        clientDao.upsertClient(client)
    }

    suspend fun deleteClient(client: Client) {
        clientDao.deleteClient(client)
    }
}