package com.example.fittreino.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.fittreino.ui.viewmodel.FitTreinoViewModelFactory
import com.example.fittreino.ui.viewmodel.HelderViniciusMealViewModel
import com.example.fittreino.ui.viewmodel.HelderViniciusPostViewModel
import com.example.fittreino.ui.viewmodel.LuizEdsonTodoViewModel
import com.example.fittreino.ui.viewmodel.LuizEdsonWorkoutViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitTreinoMainApp() {
    var currentRoute by remember { mutableStateOf<BottomBarRoute>(BottomBarRoute.LuizEdsonWorkspace) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "FitTreino • Requisitos",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val items = listOf(
                    BottomBarRoute.LuizEdsonWorkspace,
                    BottomBarRoute.LuizEdsonApi,
                    BottomBarRoute.HolderViniciusWorkspace,
                    BottomBarRoute.HolderViniciusApi
                )

                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item,
                        onClick = { currentRoute = item },
                        label = { Text(item.title) },
                        icon = { androidx.compose.material3.Icon(item.icon, contentDescription = item.title) }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (currentRoute) {
                is BottomBarRoute.LuizEdsonWorkspace -> LuizEdsonWorkspaceScreen()
                is BottomBarRoute.LuizEdsonApi -> LuizEdsonApiScreen()
                is BottomBarRoute.HolderViniciusWorkspace -> HolderViniciusWorkspaceScreen()
                is BottomBarRoute.HolderViniciusApi -> HolderViniciusApiScreen()
            }
        }
    }
}

@Composable
fun LuizEdsonWorkspaceScreen() {
    val application = LocalContext.current.applicationContext as android.app.Application
    val viewModel: LuizEdsonWorkoutViewModel = viewModel(factory = FitTreinoViewModelFactory(application))
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Luiz Edson — dados locais com Room", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        uiState.errorMessage?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(uiState.workouts) { workout ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(workout.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("Grupo muscular: ${workout.muscleGroup}", color = Color.Gray)
                        Text("Duração: ${workout.duration}", color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun LuizEdsonApiScreen() {
    val application = LocalContext.current.applicationContext as android.app.Application
    val viewModel: LuizEdsonTodoViewModel = viewModel(factory = FitTreinoViewModelFactory(application))
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Luiz Edson — API externa via Retrofit", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        uiState.errorMessage?.let {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Text(it, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error)
            }
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(uiState.todos) { item ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("#${item.id} • ${item.title}", fontWeight = FontWeight.SemiBold)
                        Text("Status: ${if (item.completed) "Concluído" else "Pendente"}")
                        Text("userId: ${item.userId}", color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun HolderViniciusWorkspaceScreen() {
    val application = LocalContext.current.applicationContext as android.app.Application
    val viewModel: HelderViniciusMealViewModel = viewModel(factory = FitTreinoViewModelFactory(application))
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Hélder Vinícius — dados locais com Room", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        uiState.errorMessage?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(uiState.meals) { meal ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(meal.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                        Text("Tipo: ${meal.mealType}", color = Color.Gray)
                        Text("Calorias: ${meal.calories}", color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun HolderViniciusApiScreen() {
    val application = LocalContext.current.applicationContext as android.app.Application
    val viewModel: HelderViniciusPostViewModel = viewModel(factory = FitTreinoViewModelFactory(application))
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Hélder Vinícius — API externa via Retrofit", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))

        uiState.errorMessage?.let {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Text(it, modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error)
            }
            return
        }

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(uiState.posts) { item ->
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("#${item.id} • ${item.title}", fontWeight = FontWeight.SemiBold)
                        Text(item.description, color = Color.Gray)
                        Text("userId: ${item.userId}", color = Color.Gray)
                    }
                }
            }
        }
    }
}

