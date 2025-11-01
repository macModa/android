package com.example.tp.repository
import com.example.tp.model.Patient
import com.example.tp.network.RetrofitClient
class PatientRepository {
    suspend fun getPatients(): List<Patient> {
        return RetrofitClient.apiService.getPatients()
    }

    suspend fun postPatient(patient: Patient): Patient {
        return RetrofitClient.apiService.postPatient(patient)
    }
}