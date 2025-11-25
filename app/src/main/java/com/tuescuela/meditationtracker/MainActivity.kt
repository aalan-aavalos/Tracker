package com.tuescuela.meditationtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuescuela.meditationtracker.data.database.MeditationDatabase
import com.tuescuela.meditationtracker.data.repository.MeditationRepository
import com.tuescuela.meditationtracker.navigation.NavigationGraph
import com.tuescuela.meditationtracker.ui.theme.MeditationTrackerTheme
import com.tuescuela.meditationtracker.ui.viewmodel.MeditationViewModel
import com.tuescuela.meditationtracker.ui.viewmodel.MeditationViewModelFactory
import com.tuescuela.meditationtracker.util.TestDataHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inicializar la base de datos y repositorio
        val database = MeditationDatabase.getDatabase(applicationContext)
        val repository = MeditationRepository(database.meditationDao())

        // ⚠️ SOLO PARA DESARROLLO - COMENTAR EN PRODUCCIÓN ⚠️
        // Insertar datos de prueba automáticamente
        TestDataHelper.insertSampleData(repository)

        setContent {
            MeditationTrackerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: MeditationViewModel = viewModel(
                        factory = MeditationViewModelFactory(repository)
                    )

                    NavigationGraph(viewModel = viewModel)
                }
            }
        }
    }
}