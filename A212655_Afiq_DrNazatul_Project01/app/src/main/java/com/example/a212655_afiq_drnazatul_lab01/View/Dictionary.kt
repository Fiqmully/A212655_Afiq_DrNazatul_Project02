package com.example.a212655_afiq_drnazatul_lab01

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

@Composable
fun DictionaryLayout(
    navController: NavController,
    modifier: Modifier = Modifier,
    viewModel: DictionaryViewModel = viewModel()
) {
    val wordInput by viewModel.wordInput.collectAsState()
    val searchResult by viewModel.searchResult.collectAsState()
    val hasSearched by viewModel.hasSearched.collectAsState()
    val lastQuery by viewModel.lastSearchQuery.collectAsState()

    // Handle scanned word from camera
    val scannedWord = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.get<String>("scanned_word")
    
    LaunchedEffect(scannedWord) {
        if (scannedWord != null) {
            viewModel.updateWordInput(scannedWord)
            viewModel.performSearch()
            navController.currentBackStackEntry?.savedStateHandle?.remove<String>("scanned_word")
        }
    }

    Column(modifier = modifier.padding(horizontal = 20.dp).verticalScroll(rememberScrollState())) {
        DictionarySearchBar(
            value = wordInput,
            onValueChange = { viewModel.updateWordInput(it) },
            onSearch = { viewModel.performSearch() },
            onScanClick = { navController.navigate(NihongoScreen.WordScanner.name) },
            modifier = Modifier.fillMaxWidth()
        )

        if (hasSearched) {
            Text(
                text = "Search Result for \"$lastQuery\"",
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                color = MaterialTheme.colorScheme.primary
            )

            if (searchResult != null) {
                DictionaryResultCard(word = searchResult!!)
            } else {
                Text(
                    text = "Word not found in dictionary yet.",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
fun DictionaryResultCard(word: DictionaryWord, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.inversePrimary)
    ) {
        Column(
            modifier = Modifier
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioNoBouncy,
                        stiffness = Spring.StiffnessMedium
                    )
                )
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${word.kana} (${word.romaji})",
                    fontSize = 20.sp,
                    modifier = Modifier.weight(1f)
                )

                IconButton(onClick = { expanded = !expanded }) {
                    Icon(
                        imageVector = if (expanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                        contentDescription = if (expanded) "Show less" else "Show more",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
            if (expanded) {
                Column(
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    Text(text = "Kanji: ${word.kanji}", fontSize = 16.sp)
                    Text(text = "Type: ${word.type}", fontSize = 16.sp)
                    Text(text = "Meaning: ${word.meaning}\n", fontSize = 16.sp)
                    Text(text = "Sentence:", fontSize = 16.sp)
                    Text(text = word.sentenceJp, fontSize = 16.sp)
                    Text(
                        text = word.sentenceRomaji,
                        fontSize = 12.sp,
                        fontStyle = FontStyle.Italic
                    )
                    Text(text = word.sentenceEn, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun DictionarySearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    onScanClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(top = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text("Search (Eg: たべる)") },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Text,
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(onSearch = { onSearch() }),
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Button(
            onClick = onScanClick,
            modifier = Modifier.height(56.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(Icons.Default.Search, contentDescription = "Scan")
            Text("Scan", modifier = Modifier.padding(start = 4.dp))
        }
    }
}
