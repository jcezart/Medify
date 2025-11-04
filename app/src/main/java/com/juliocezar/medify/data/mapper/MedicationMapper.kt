package com.juliocezar.medify.data.mapper

import com.juliocezar.medify.data.database.MedEntity
import com.juliocezar.medify.domain.model.Medication

fun MedEntity.toDomain(): Medication =
    Medication(
        id = id,
        medName = medName,
        dose = dose,
        timeDisplay = timeDisplay,
        timeMillis = timeMillis
    )

fun Medication.toEntity(): MedEntity =
    MedEntity(
        id = id,
        medName = medName,
        dose = dose,
        timeDisplay = timeDisplay,
        timeMillis = timeMillis
    )