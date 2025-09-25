package com.example.devmobile_desafio3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.devmobile_desafio3.data.AppDatabase
import com.example.devmobile_desafio3.data.ClientRepository
import com.example.devmobile_desafio3.network.RetrofitInstance
import com.example.devmobile_desafio3.ui.ClientScreen
import com.example.devmobile_desafio3.ui.theme.Desafio3DevMobile
import com.example.devmobile_desafio3.viewmodel.ClientViewModel
import com.example.devmobile_desafio3.viewmodel.ClientViewModelFactory

class MainActivity : ComponentActivity() {

    private val database by lazy { AppDatabase.getDatabase(this) }
    private val apiService by lazy { RetrofitInstance.api }
    private val repository by lazy { ClientRepository(database.clientDao(), apiService) }

    private val viewModel: ClientViewModel by viewModels {
        ClientViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Desafio3DevMobile {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ClientScreen(viewModel = viewModel)
                }
            }
        }
    }
}