package com.tuescuela.meditationtracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuescuela.meditationtracker.ui.components.*
import com.tuescuela.meditationtracker.ui.viewmodel.MeditationViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: MeditationViewModel,
    onAddSessionClick: () -> Unit
) {
    val sessions by viewModel.weeklySessions.collectAsState()
    val statistics by viewModel.statistics.collectAsState()
    val pieChartData by viewModel.pieChartData.collectAsState()
    val barChartData by viewModel.barChartData.collectAsState()
    val message by viewModel.message.collectAsState()

    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "🧘 Meditación",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Tu viaje de autocuidado",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddSessionClick,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar sesión"
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            // Sección de estadísticas
            item {
                statistics?.let { stats ->
                    StatisticsCard(statistics = stats)
                } ?: run {
                    // Placeholder mientras cargan las estadísticas
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }

            // Gráfico de pastel
            item {
                Spacer(modifier = Modifier.height(8.dp))
                PieChartCard(data = pieChartData)
            }

            // Gráfico de barras
            item {
                Spacer(modifier = Modifier.height(8.dp))
                BarChartCard(data = barChartData)
            }

            // Encabezado de sesiones recientes
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "📝 Sesiones Recientes",
                    style = MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Lista de sesiones
            if (sessions.isEmpty()) {
                item {
                    EmptySessionsMessage()
                }
            } else {
                items(
                    items = sessions,
                    key = { it.id }
                ) { session ->
                    SessionCard(
                        session = session,
                        onDelete = { viewModel.deleteSession(it) }
                    )
                }
            }
        }
    }

    // Mostrar mensajes
    message?.let { msg ->
        LaunchedEffect(msg) {
            // En una app real, mostrarías un Snackbar aquí
            scope.launch {
                viewModel.clearMessage()
            }
        }
    }
}

@Composable
private fun EmptySessionsMessage() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(40.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "🌱",
                style = MaterialTheme.typography.displayLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Comienza tu viaje",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Agrega tu primera sesión de meditación usando el botón +",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}