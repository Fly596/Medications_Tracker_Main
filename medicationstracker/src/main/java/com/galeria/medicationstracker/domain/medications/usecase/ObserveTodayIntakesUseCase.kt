package com.galeria.medicationstracker.domain.medications.usecase

import com.galeria.medicationstracker.domain.medications.model.Medication
import com.galeria.medicationstracker.domain.medications.repository.MedicationRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest
import java.time.LocalDate
import javax.inject.Inject

/**
 * Reactively observes today's intakes. Subscribing to a date ticker [dateFlow]
 * ensures the query automatically switches to the new day after midnight.
 */
class ObserveTodayIntakesUseCase @Inject constructor(
    private val repository: MedicationRepository,
    private val currentDateProvider: CurrentDateProvider
) {

    @OptIn(ExperimentalCoroutinesApi::class)
    operator fun invoke(): Flow<List<Medication>> =
        currentDateProvider.observeCurrentDate()
            .flatMapLatest { today ->
                repository.observeMedicationsForDate(today)
            }
}

interface CurrentDateProvider {

    fun observeCurrentDate(): Flow<LocalDate>
}