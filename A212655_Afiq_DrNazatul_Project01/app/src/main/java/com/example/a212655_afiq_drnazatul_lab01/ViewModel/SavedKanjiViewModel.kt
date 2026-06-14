package com.example.a212655_afiq_drnazatul_lab01

import androidx.lifecycle.ViewModel
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class SavedKanji(
    val kanji: String = "",
    val meanings: List<String> = emptyList(),
    val kunReadings: List<String> = emptyList(),
    val onReadings: List<String> = emptyList(),
    val timestamp: Long = 0
)

class SavedKanjiViewModel : ViewModel() {
    private val db = FirebaseFirestore.getInstance()
    private val _savedKanjis = MutableStateFlow<List<SavedKanji>>(emptyList())
    val savedKanjis: StateFlow<List<SavedKanji>> = _savedKanjis.asStateFlow()

    init {
        fetchSavedKanjis()
    }

    private fun fetchSavedKanjis() {
        db.collection("saved_kanji")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    return@addSnapshotListener
                }

                if (snapshot != null) {
                    val kanjis = snapshot.toObjects(SavedKanji::class.java)
                    _savedKanjis.value = kanjis
                }
            }
    }

    fun deleteKanji(kanji: String) {
        db.collection("saved_kanji").document(kanji).delete()
    }
}
