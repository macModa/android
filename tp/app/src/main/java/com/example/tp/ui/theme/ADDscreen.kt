package com.example.tp.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tp.model.Patient
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.tp.viewmodel.PatientViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ADDscreen(navController: NavController) {
    val viewModel: PatientViewModel = viewModel()
    var nom by rememberSaveable { mutableStateOf("") }
    var prenom by rememberSaveable { mutableStateOf("") }
    var ageText by rememberSaveable { mutableStateOf("") }
    var telephone by rememberSaveable { mutableStateOf("") }
    var derniereVisite by rememberSaveable { mutableStateOf("") }
    var medecin by rememberSaveable { mutableStateOf("") }
    var statut by rememberSaveable { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ajouter un patient") }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            TextField(
                value = nom,
                onValueChange = { nom = it },
                label = { Text("Nom") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = prenom,
                onValueChange = { prenom = it },
                label = { Text("Prénom") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = ageText,
                onValueChange = { ageText = it },
                label = { Text("Âge") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = telephone,
                onValueChange = { telephone = it },
                label = { Text("Téléphone") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = derniereVisite,
                onValueChange = { derniereVisite = it },
                label = { Text("Dernière visite (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = medecin,
                onValueChange = { medecin = it },
                label = { Text("Médecin") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextField(
                value = statut,
                onValueChange = { statut = it },
                label = { Text("Statut") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))

            if (isLoading) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircularProgressIndicator()
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Button(
                onClick = {
                    val age = ageText.toIntOrNull() ?: 0
                    val normalizedDate = derniereVisite.replace('/', '-')
                    val isDateValid = Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(normalizedDate)

                    if (!isDateValid) {
                        scope.launch {
                            snackbarHostState.showSnackbar("Date invalide. Utilisez YYYY-MM-DD")
                        }
                        return@Button
                    }

                    val newPatient = Patient(
                        nom = nom,
                        prenom = prenom,
                        age = age,
                        telephone = telephone,
                        derniereVisite = normalizedDate,
                        medecin = medecin,
                        statut = statut
                    )

                    scope.launch {
                        try {
                            isLoading = true
                            viewModel.addPatient(newPatient) {
                                // On success callback
                                scope.launch { snackbarHostState.showSnackbar("Patient ajouté avec succès") }
                                navController.popBackStack()
                            }
                        } catch (t: Throwable) {
                            snackbarHostState.showSnackbar(
                                t.message ?: "Échec de l'ajout du patient"
                            )
                        } finally {
                            isLoading = false
                        }
                    }
                },
                enabled = !isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ajouter")
            }
        }
    }
}