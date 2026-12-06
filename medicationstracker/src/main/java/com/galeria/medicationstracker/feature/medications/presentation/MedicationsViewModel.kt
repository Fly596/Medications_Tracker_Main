package com.galeria.medicationstracker.feature.medications.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MedicationsUiState(
    val userMedications: List<Medication> = emptyList()
)

@HiltViewModel
class MedicationsViewModel
@Inject
constructor(
    private val medicationRepository: MedicationRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MedicationsUiState())
    val uiState = _uiState.asStateFlow()

    // private lateinit var currentUserId: String
    // private lateinit var currentUserEmail: String
    init {
        viewModelScope.launch {
            try {
                fetchMedications()
            } catch (e: Exception) {
                Log.e("checkIntake", "Error fetching intake data", e)
            }
        }
    }

    private fun fetchMedications() {
        viewModelScope.launch {
            medicationRepository.observeMedications().collect { medications ->
                _uiState.update { it.copy(userMedications = medications) }
            }
            /*newMedicationRepository.observeUserMedications(uid)
                .collect { medications ->
                    _uiState.update { it.copy(userMedications = medications) }
                }*/
        }
    }

    fun deleteMedication(medicationId: String) {
        viewModelScope.launch {
            try {
                medicationRepository.deleteMedication(medicationId)
            } catch (e: Exception) {
                Log.e("ERROR REMOVE", "Error deleting medication", e)
            }
        }
    }
}
