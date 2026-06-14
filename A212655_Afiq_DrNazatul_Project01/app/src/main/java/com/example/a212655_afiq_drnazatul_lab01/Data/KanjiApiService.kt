package com.example.a212655_afiq_drnazatul_lab01.Data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface KanjiApiService {
    @GET("kanji/{kanji}")
    suspend fun getKanjiDetails(@Path("kanji") kanji: String): KanjiResponse

    @GET("kanji/grade-1")
    suspend fun getGrade1Kanjis(): List<String>

    companion object {
        private const val BASE_URL = "https://kanjiapi.dev/v1/"

        fun create(): KanjiApiService {
            return Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(KanjiApiService::class.java)
        }
    }
}
