package com.galeria.medicationstracker.feature.medications.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.galeria.medicationstracker.core.domain.repository.IntakeRepository
import com.galeria.medicationstracker.data.NewIntakeRepository
import com.galeria.medicationstracker.data.NewUserIntake
import com.galeria.medicationstracker.domain.auth.repository.AuthRepository
import com.galeria.medicationstracker.domain.medications.model.Intake
import com.galeria.medicationstracker.domain.medications.model.IntakeStatus
import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import com.galeria.medicationstracker.utils.FirestoreFunctions.FirestoreService.db
import com.galeria.medicationstracker.utils.toTimestamp
import com.google.firebase.Timestamp
import com.google.firebase.firestore.Source
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.time.LocalDate
import java.time.LocalTime
import java.util.UUID
import javax.inject.Inject

data class DailyMedsUiStateV2(
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
    val currentTakenMedications: List<Medication> = emptyList(),
)

data class AddIntakeUiStateV2(
    val selectedMedication: Medication? = null,
    val selectedMedicationId: String = "",
    val status: IntakeStatus = IntakeStatus.PENDING,
    val selectedIntakeTime: LocalTime = LocalTime.now(),
)

@HiltViewModel
class DailyMedsViewModelV2 @Inject constructor(
    private val newIntakeRepository: NewIntakeRepository,
    private val medicationRepository: MedicationRepository,
    private val authRepository: AuthRepository,
    private val intakeRepository: IntakeRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DailyMedsUiStateV2())
    val uiState = _uiState.asStateFlow()
    private val _intakeInputState = MutableStateFlow(AddIntakeUiStateV2())
    val intakeInputState = _intakeInputState.asStateFlow()

    init {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                // Ensure user is logged in
                authRepository.getUserId().getOrThrow()
                getCurrentMedications()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "ERROR: ${e.message}",
                    )
                }
            }
        }
    }

    private fun getCurrentMedications() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            medicationRepository.observeMedicationsForDate(LocalDate.now())
                .collect { intakesList ->
                    _uiState.update {
                        it.copy(currentTakenMedications = intakesList, isLoading = false)
                    }
                }
        }
    }

    fun addNewIntake(
        intakeTime: Timestamp = Timestamp.now(),
        medication: Medication,
        status: IntakeStatus,
    ) {
        viewModelScope.launch {
            val newIntake = Intake(
                id = UUID.randomUUID().toString(),
                medicationId = medication.id,
                status = status,
                presetTime = medication.intakeTime.toString(),
                intakeTime = intakeTime.toInstant(),
            )

            intakeRepository.addIntake(newIntake)

            /*val uid = authRepository.getUserId().getOrThrow()
            val intake = NewUserIntake(
                userId = uid.toString(),
                medicationId = medication.id,
                status = status.name,
                presetTime = medication.intakeTime.toString(),
                timestamp = intakeTime
            )
            newIntakeRepository.addUserIntake(uid.toString(), intake)*/
        }
    }

    suspend fun fetchIntakeStatus(medication: Medication): Int {
        val uid = authRepository.getUserId().getOrThrow()
        val todayStart = LocalDate.now().atStartOfDay().toTimestamp()
        val todayEnd = LocalDate.now().plusDays(1).atStartOfDay().toTimestamp()
        return try {
            val querySnapshot = db.collection("User")
                .document(uid.toString())
                .collection("intakes")
                .whereEqualTo("medicationId", medication.id)
                .whereGreaterThanOrEqualTo("timestamp", todayStart)
                .whereLessThan("timestamp", todayEnd)
                .limit(1)
                .get(Source.SERVER)
                .await()

            if (!querySnapshot.isEmpty) {
                if (querySnapshot.toObjects(NewUserIntake::class.java)[0].status == "TAKEN") 2 else 1
            } else {
                0
            }
        } catch (e: Exception) {
            Log.e("checkIntake", "Error fetching intake data", e)
            -1
        }
    }

    fun setSelectedMedication(value: Medication) {
        _intakeInputState.update { it.copy(selectedMedication = value) }
    }

    fun onTimeSelected(time: LocalTime) {
        _intakeInputState.update { it.copy(selectedIntakeTime = time) }
    }
}
