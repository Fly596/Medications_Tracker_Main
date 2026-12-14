package com.galeria.medicationstracker.feature.medications.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface MedicationsListUiState {
    data object Empty : MedicationsListUiState
    data class Success(val medicationsList: List<Medication> = emptyList()) : MedicationsListUiState
    data class Error(val message: String) : MedicationsListUiState
    data object Loading : MedicationsListUiState
}

data class MedicationsUiState(
    val userMedications: List<Medication> = emptyList(),
    val error: String? = null,
    val isLoading: Boolean = false
)

@HiltViewModel
class MedicationsViewModel
@Inject
constructor(
    private val medicationRepository: MedicationRepository,
) : ViewModel() {

    private val _retryTrigger = MutableSharedFlow<Unit>(replay = 1).apply { tryEmit(Unit) }

    val uiState: StateFlow<MedicationsUiState> =
        _retryTrigger.flatMapLatest {
            medicationRepository.observeMedications()
        }
            .map { MedicationsUiState(userMedications = it) }
            .catch { trowable ->
                emit(MedicationsUiState(error = trowable.message))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = MedicationsUiState(isLoading = true)
            )

    /*    private val _uiState = MutableStateFlow(MedicationsUiState())
        val uiState = _uiState.asStateFlow()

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
            }
        }*/

    fun retry() {
        _retryTrigger.tryEmit(Unit)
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
