package com.example.a212655_afiq_drnazatul_lab01.Data

import com.google.gson.annotations.SerializedName

data class KanjiResponse(
    val kanji: String,
    val grade: Int?,
    val jlpt: Int?,
    @SerializedName("kun_readings") val kunReadings: List<String>,
    @SerializedName("on_readings") val onReadings: List<String>,
    val meanings: List<String>,
    val unicode: String
)
