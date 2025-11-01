package com.example.tp.viewmodel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tp.model.Patient
import com.example.tp.repository.PatientRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
class PatientViewModel(private val repository: PatientRepository = PatientRepository()) :
    ViewModel() {
    private val _patients = MutableStateFlow<List<Patient>>(emptyList())
    val patients: StateFlow<List<Patient>> = _patients

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        fetchPatients()
    }

    fun fetchPatients() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                _patients.value = repository.getPatients()
            } catch (t: Throwable) {
                _errorMessage.value = t.message ?: "Une erreur est survenue"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addPatient(patient: Patient, onSuccess: (() -> Unit)? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                repository.postPatient(patient)
                _patients.value = repository.getPatients()
                onSuccess?.invoke()
            } catch (t: Throwable) {
                _errorMessage.value = t.message ?: "Échec de l'ajout du patient"
            } finally {
                _isLoading.value = false
            }
        }
    }
}