package com.galeria.medicationstracker.feature.medications.presentation

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.galeria.medicationstracker.data.NewUserIntake
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import com.galeria.medicationstracker.navigation.NavRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MedicationInfoUiState(
    //val medication: NewUserMedication? = null,
    val medication: Medication? = null,
    val medicationIntakes: List<NewUserIntake> = emptyList(),
    val isLoading: Boolean = false,
)

@HiltViewModel
class ViewMedicationViewModel
@Inject
constructor(
    private val medicationRepository: MedicationRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val _uiState = MutableStateFlow(MedicationInfoUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            try {
                val medId = savedStateHandle.get<String>("medicationId")
                    ?: runCatching { savedStateHandle.toRoute<NavRoute.ViewMedication>().medicationId }.getOrNull()
                if (medId != null) {
                    getMedDetails(medId)
                }
            } catch (e: Exception) {
                Log.e("checkIntake", "Error fetching intake data", e)
            }
        }
    }

    fun loadMedicationDetails(medId: String) {
        viewModelScope.launch {
            try {
                getMedDetails(medId)
            } catch (e: Exception) {
                Log.e("checkIntake", "Error fetching intake data", e)
            }
        }
    }

    private fun getMedDetails(medId: String? = null) {
        viewModelScope.launch {
            try {
                val result = medicationRepository.getMedication(
                    medId.toString()
                ).getOrThrow()

                _uiState.update { it.copy(medication = result) }
            } catch (e: Exception) {
                Log.e("checkIntake", "Error fetching intake data", e)
            }
        }
    }
    /*   private fun getMedDetails(medId: String? = null, uid: String? = null) {
           viewModelScope.launch {
               try {
                   val result = newMedicationRepository.getMedication(
                       uid.toString(),
                       medId.toString()
                   ).getOrThrow()

                   _uiState.update { it.copy(medication = result) }
               } catch (e: Exception) {
                   Log.e("checkIntake", "Error fetching intake data", e)
               }
           }
       }*/
}
