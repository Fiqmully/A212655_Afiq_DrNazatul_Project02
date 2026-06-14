package com.example.a212655_afiq_drnazatul_lab01

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class DictionaryViewModel : ViewModel() {
    private val _wordInput = MutableStateFlow("")
    val wordInput: StateFlow<String> = _wordInput.asStateFlow()

    private val _searchResult = MutableStateFlow<DictionaryWord?>(null)
    val searchResult: StateFlow<DictionaryWord?> = _searchResult.asStateFlow()

    private val _hasSearched = MutableStateFlow(false)
    val hasSearched: StateFlow<Boolean> = _hasSearched.asStateFlow()

    private val _lastSearchQuery = MutableStateFlow("")
    val lastSearchQuery: StateFlow<String> = _lastSearchQuery.asStateFlow()

    fun updateWordInput(newWord: String) {
        _wordInput.value = newWord
    }

    fun performSearch() {
        val query = _wordInput.value.trim()
        _lastSearchQuery.value = query
        _hasSearched.value = true
        
        val normalizedQuery = query.lowercase()
        
        // Mock search logic moved from View to ViewModel
        if (normalizedQuery == "tabemasu" || normalizedQuery == "たべます" || normalizedQuery == "たべる" || normalizedQuery == "taberu") {
            _searchResult.value = DictionaryWord(
                kanji = "食べる",
                kana = "たべる",
                romaji = "taberu",
                meaning = "to eat",
                type = "Ichidan Verb (Group 2)",
                sentenceJp = "わたし は すし を たべます",
                sentenceRomaji = "Watashi wa sushi wo tabemasu",
                sentenceEn = "I eat sushi"
            )
        } else {
            _searchResult.value = null
        }
    }
}
