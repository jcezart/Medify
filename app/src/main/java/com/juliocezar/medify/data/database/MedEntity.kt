package com.juliocezar.medify.data.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicaments")
data class MedEntity(
    @PrimaryKey
    @ColumnInfo("Key")
    val id: String,
    val medName: String,
    val dose: String,
    val timeDisplay: String,
    val timeMillis: Long
)