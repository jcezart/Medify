package com.juliocezar.medify.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MedDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMed(medicament: MedEntity)

    @Update
    suspend fun updateMed(medicament: MedEntity)

    @Delete
    suspend fun deleteMed(medicament: MedEntity)

    @Query("SELECT * FROM medicaments ORDER BY medName ASC")
    fun getAllMedicaments(): Flow<List<MedEntity>>

}