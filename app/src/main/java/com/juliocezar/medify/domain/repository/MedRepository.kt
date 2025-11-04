package com.juliocezar.medify.domain.repository

import com.juliocezar.medify.domain.model.Medication
import kotlinx.coroutines.flow.Flow

interface MedRepository {
    suspend fun insertMed(medication: Medication)

    suspend fun updateMed(medication: Medication)

    suspend fun deleteMed(medication: Medication)

    fun getAllMedicaments(): Flow<List<Medication>>
}