package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.AppDatabase
import com.example.data.ConfigRepository
import com.example.ui.MizanKeyGenApp
import com.example.ui.theme.MyApplicationTheme
import com.example.viewmodel.AppViewModel
import com.example.viewmodel.AppViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup Room Database & Repository Pattern programmatically
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = ConfigRepository(database.configDao())
        
        // Instantiate the centralized state-engine ViewModel
        val factory = AppViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[AppViewModel::class.java]

        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MizanKeyGenApp(viewModel = viewModel)
            }
        }
    }
}
