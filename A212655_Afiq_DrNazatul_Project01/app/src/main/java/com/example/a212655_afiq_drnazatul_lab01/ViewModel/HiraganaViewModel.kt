package com.example.a212655_afiq_drnazatul_lab01

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class HiraganaViewModel : ViewModel() {
    private val _hiraganaList = MutableStateFlow(
        listOf(
            // A-line
            HiraganaChar("あ", "a"), HiraganaChar("い", "i"), HiraganaChar("う", "u"), HiraganaChar("え", "e"), HiraganaChar("お", "o"),
            // K-line
            HiraganaChar("か", "ka"), HiraganaChar("き", "ki"), HiraganaChar("く", "ku"), HiraganaChar("け", "ke"), HiraganaChar("こ", "ko"),
            // S-line
            HiraganaChar("さ", "sa"), HiraganaChar("し", "shi"), HiraganaChar("す", "su"), HiraganaChar("せ", "se"), HiraganaChar("そ", "so"),
            // T-line
            HiraganaChar("た", "ta"), HiraganaChar("ち", "chi"), HiraganaChar("つ", "tsu"), HiraganaChar("て", "te"), HiraganaChar("と", "to"),
            // N-line
            HiraganaChar("な", "na"), HiraganaChar("に", "ni"), HiraganaChar("ぬ", "nu"), HiraganaChar("ね", "ne"), HiraganaChar("の", "no"),
            // H-line
            HiraganaChar("は", "ha"), HiraganaChar("ひ", "hi"), HiraganaChar("ふ", "fu"), HiraganaChar("へ", "he"), HiraganaChar("ほ", "ho"),
            // M-line
            HiraganaChar("ま", "ma"), HiraganaChar("み", "mi"), HiraganaChar("む", "mu"), HiraganaChar("め", "me"), HiraganaChar("も", "mo"),
            // Y-line
            HiraganaChar("や", "ya"), HiraganaChar("ゆ", "yu"), HiraganaChar("よ", "yo"),
            // R-line
            HiraganaChar("ら", "ra"), HiraganaChar("り", "ri"), HiraganaChar("る", "ru"), HiraganaChar("れ", "re"), HiraganaChar("ろ", "ro"),
            // W-line & N
            HiraganaChar("わ", "wa"), HiraganaChar("を", "wo"), HiraganaChar("ん", "n")
        )
    )
    val hiraganaList: StateFlow<List<HiraganaChar>> = _hiraganaList.asStateFlow()
}
