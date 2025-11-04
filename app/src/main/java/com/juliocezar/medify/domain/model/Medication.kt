package com.juliocezar.medify.domain.model

data class Medication(
    val id: String,
    val medName: String,
    val dose: String,
    val timeDisplay: String,
    val timeMillis: Long
)