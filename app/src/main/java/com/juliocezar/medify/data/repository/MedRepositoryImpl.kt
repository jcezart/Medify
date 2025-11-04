package com.juliocezar.medify.data.repository

import com.juliocezar.medify.data.database.MedDAO
import com.juliocezar.medify.data.mapper.toEntity
import com.juliocezar.medify.data.mapper.toDomain
import com.juliocezar.medify.domain.model.Medication
import com.juliocezar.medify.domain.repository.MedRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MedRepositoryImpl @Inject constructor(private val dao: MedDAO) : MedRepository {
    override suspend fun insertMed(medication: Medication) {
        dao.insertMed(medication.toEntity())
    }

    override suspend fun updateMed(medication: Medication) {
        dao.updateMed(medication.toEntity())
    }

    override suspend fun deleteMed(medication: Medication) {
        dao.deleteMed(medication.toEntity())
    }

    override fun getAllMedicaments(): Flow<List<Medication>> =
        dao.getAllMedicaments().map { list -> list.map { it.toDomain() }
    }
}
