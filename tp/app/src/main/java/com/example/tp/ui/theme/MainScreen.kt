package com.example.tp.ui
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
// Removed Material 2 import to avoid conflicts with Material 3
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tp.model.Patient
import androidx.navigation.NavController
import com.example.tp.navigation.Routes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tp.viewmodel.PatientViewModel



@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {
    val viewModel: PatientViewModel = viewModel()
    val patients by viewModel.patients.collectAsStateWithLifecycle()
    val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
    val errorMessage by viewModel.errorMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    Scaffold(topBar = { TopAppBar(title = { Text("Liste des Patients") }) }, snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate(Routes.ADD) }) {
                Icon(Icons.Default.Add, contentDescription = "Ajouter")
            }
        }
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            when {
                isLoading -> {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                        CircularProgressIndicator()
                    }
                }
                errorMessage != null -> {
                    Text(text = "Erreur: ${errorMessage}")
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { viewModel.fetchPatients() }) { Text("Réessayer") }
                }
                else -> {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(patients) { patient ->
                            Card(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "${patient.nom} ${patient.prenom}",
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                    Text(text = "Age: ${patient.age}")
                                    Text(text = "Téléphone: ${patient.telephone}")
                                    Text(text = "Dernière visite: ${patient.derniereVisite}")
                                    Text(text = "Médecin: ${patient.medecin}")
                                    Text(text = "Statut: ${patient.statut}")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}