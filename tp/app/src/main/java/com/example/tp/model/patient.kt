package com.example.tp.model

data class Patient(
    val nom: String,
    val prenom: String,
    val age: Int,
    val telephone: String,
    val derniereVisite: String,
    val medecin: String,
    val statut: String
)