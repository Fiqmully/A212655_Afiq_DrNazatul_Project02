package com.example.a212655_afiq_drnazatul_lab01

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a212655_afiq_drnazatul_lab01.Data.KanjiApiService
import com.example.a212655_afiq_drnazatul_lab01.Data.KanjiResponse
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class HomeViewModel : ViewModel() {
    private val _lessons = MutableStateFlow<List<Lesson>>(emptyList())
    val lessons: StateFlow<List<Lesson>> = _lessons.asStateFlow()

    private val _dailyKanji = MutableStateFlow<KanjiResponse?>(null)
    val dailyKanji: StateFlow<KanjiResponse?> = _dailyKanji.asStateFlow()

    private val _isDailySaved = MutableStateFlow(false)
    val isDailySaved: StateFlow<Boolean> = _isDailySaved.asStateFlow()

    private val kanjiApiService = KanjiApiService.create()
    private val db = FirebaseFirestore.getInstance()

    init {
        loadLessons()
        fetchDailyKanji()
        observeDailyKanjiSavedStatus()
    }

    private fun observeDailyKanjiSavedStatus() {
        viewModelScope.launch {
            _dailyKanji.collect { kanji ->
                if (kanji != null) {
                    db.collection("saved_kanji")
                        .document(kanji.kanji)
                        .addSnapshotListener { snapshot, _ ->
                            _isDailySaved.value = snapshot != null && snapshot.exists()
                        }
                }
            }
        }
    }

    private fun fetchDailyKanji() {
        viewModelScope.launch {
            try {
                // 1. Get a list of kanji (Grade 1 is a good starting point)
                val allKanjis = kanjiApiService.getGrade1Kanjis()
                
                if (allKanjis.isNotEmpty()) {
                    // 2. Use the day of the year to pick a consistent kanji for the whole day
                    val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
                    val index = dayOfYear % allKanjis.size
                    val dailyKanjiChar = allKanjis[index]
                    
                    // 3. Fetch full details for that specific kanji
                    val response = kanjiApiService.getKanjiDetails(dailyKanjiChar)
                    _dailyKanji.value = response
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun loadLessons() {
        _lessons.value = listOf(
            Lesson("ひらがな", "Hiragana", R.drawable.ic_hiragana),
            Lesson("かたかな", "Katakana", R.drawable.ic_katakana),
            Lesson("あいさつ", "Greetings", R.drawable.ic_aisatsu),
            Lesson("でんきやで", "At the electronic store", R.drawable.ic_laptop),
            Lesson("きのう の かいもの", "Yesterday's shopping", R.drawable.ic_shopping),
            Lesson("とうきょう の まち", "The city of Tokyo", R.drawable.ic_tokyo_tower)
        )
    }
}
