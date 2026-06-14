package com.example.a212655_afiq_drnazatul_lab01

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.foundation.lazy.items
import com.example.a212655_afiq_drnazatul_lab01.Data.KanjiResponse
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.offset
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.firestore.FirebaseFirestore


@Composable
fun HomeScreenLayout(
    onLessonDetailClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel() // Inject ViewModel
) {
    val lessons by viewModel.lessons.collectAsState()
    val dailyKanji by viewModel.dailyKanji.collectAsState()
    val isDailySaved by viewModel.isDailySaved.collectAsState()
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            dailyKanji?.let { kanji ->
                DailyKanjiCard(
                    kanji = kanji,
                    isSaved = isDailySaved,
                    onSaveClick = {
                        if (isDailySaved) {
                            // Delete if already saved
                            db.collection("saved_kanji")
                                .document(kanji.kanji)
                                .delete()
                                .addOnSuccessListener {
                                    Toast.makeText(context, "Removed from Cloud!", Toast.LENGTH_SHORT).show()
                                }
                        } else {
                            // Firestore Save Logic
                            val savedData = hashMapOf(
                                "kanji" to kanji.kanji,
                                "meanings" to kanji.meanings,
                                "kunReadings" to kanji.kunReadings,
                                "onReadings" to kanji.onReadings,
                                "timestamp" to System.currentTimeMillis()
                            )
                            
                            db.collection("saved_kanji")
                                .document(kanji.kanji) // Use Kanji as ID to prevent duplicates
                                .set(savedData)
                                .addOnSuccessListener {
                                    Toast.makeText(context, "Saved to Cloud!", Toast.LENGTH_SHORT).show()
                                }
                                .addOnFailureListener { e ->
                                    Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                                }
                        }
                    },
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

        items(lessons) { lesson ->
            LessonCard(lesson = lesson, onClick = { onLessonDetailClick(lesson.titleEn) })
        }
    }
}

@Composable
fun DailyKanjiCard(
    kanji: KanjiResponse,
    isSaved: Boolean,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }


    Card(
        modifier = modifier
            .fillMaxWidth()
            .border(width = 1.dp, Color.LightGray, shape = RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(
            modifier = Modifier
                .animateContentSize()
                .padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                IconButton(onClick = { 
                    onSaveClick() 
                }) {
                    Icon(
                        imageVector = if (isSaved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = "Save Kanji",
                        tint = if (isSaved) Color.Red else MaterialTheme.colorScheme.primary
                    )
                }

                Text(
                    text = "Daily Kanji",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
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
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp), // Small padding at the bottom of the expanded area
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp) // Tighter spacing between elements
                ) {
                    Text(
                        text = kanji.kanji,
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        fontSize = 100.sp,
                        lineHeight = 100.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(top = 0.dp)
                            .offset(y = (-16).dp)
                    )
                    Text(
                        text = "Meanings: ${kanji.meanings.joinToString(", ")}",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Kun: ${kanji.kunReadings.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "On: ${kanji.onReadings.joinToString(", ")}",
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
@Composable
fun LessonCard(lesson: Lesson, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(110.dp)
            .clickable { onClick() }
            .border(width = 1.dp, Color.LightGray, shape = RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(lesson.iconResId),
                contentDescription = lesson.titleEn,
                modifier = Modifier.size(90.dp) // Standardized size for all icons
            )
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = lesson.titleJp)
                Text(text = lesson.titleEn)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    HomeScreenLayout(onLessonDetailClick = {})
}


