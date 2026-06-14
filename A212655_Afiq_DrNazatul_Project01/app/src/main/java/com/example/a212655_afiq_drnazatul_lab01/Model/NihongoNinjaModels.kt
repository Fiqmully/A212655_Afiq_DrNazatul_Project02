package com.example.a212655_afiq_drnazatul_lab01

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.PrimaryKey


data class HiraganaChar(
    val kana: String,
    val romaji: String
)

data class Lesson(
    val titleJp: String,
    val titleEn: String,
    @DrawableRes val iconResId: Int
)

data class DictionaryWord(
    val id: Int = 0,
    val kanji: String,
    val kana: String,
    val romaji: String,
    val meaning: String,
    val type: String,
    val sentenceJp: String,
    val sentenceRomaji: String,
    val sentenceEn: String
)

@Entity(tableName = "user_profile")
data class UserProfile(
    @PrimaryKey val id: Int = 1,
    val name: String = "Afiq Amali",
    val email: String = "afiqamali10@gmail.com"
)
