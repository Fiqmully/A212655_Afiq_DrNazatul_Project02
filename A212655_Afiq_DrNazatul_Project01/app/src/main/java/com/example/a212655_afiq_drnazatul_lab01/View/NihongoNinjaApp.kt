package com.example.a212655_afiq_drnazatul_lab01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a212655_afiq_drnazatul_lab01.ui.theme.A212655_Afiq_DrNazatul_Lab01Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: ProfileViewModel = viewModel()
            val navController = rememberNavController()
            A212655_Afiq_DrNazatul_Lab01Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = { TopMenu() },
                    bottomBar = {
                        MenuBar(
                            onHomeClick = { navController.navigate(NihongoScreen.Home.name) },
                            onDictionaryClick = { navController.navigate(NihongoScreen.Dictionary.name) },
                            onProfileClick = { navController.navigate(NihongoScreen.Profile.name) },
                        )
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = NihongoScreen.Home.name,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(route = NihongoScreen.Home.name) {
                            HomeScreenLayout(
                                onLessonDetailClick = { lessonTitle ->
                                    if (lessonTitle == "Hiragana") {
                                        navController.navigate(NihongoScreen.Hiragana.name)
                                    }
                                }
                            )
                        }
                        composable(route = NihongoScreen.Dictionary.name) {
                            DictionaryLayout(navController = navController)
                        }
                        composable(route = NihongoScreen.Profile.name) {
                            ProfileLayout(
                                viewModel = viewModel,
                                onEditProfileClick = { navController.navigate(NihongoScreen.EditProfile.name) },
                                onSavedKanjiClick = { navController.navigate(NihongoScreen.SavedKanji.name) }
                            )
                        }
                        composable(route = NihongoScreen.EditProfile.name) {
                            EditProfileLayout(viewModel = viewModel)
                        }
                        composable(route = NihongoScreen.SavedKanji.name) {
                            SavedKanjiLayout()
                        }
                        composable(route = NihongoScreen.WordScanner.name) {
                            WordScannerLayout(
                                onWordScanned = { scannedWord ->
                                    // You can decide whether to auto-search or just fill the box
                                    // For now, let's navigate back to Dictionary and fill the box
                                    navController.previousBackStackEntry?.savedStateHandle?.set("scanned_word", scannedWord)
                                    navController.popBackStack()
                                },
                                onClose = { navController.popBackStack() }
                            )
                        }
                        composable(route = NihongoScreen.Hiragana.name) {
                            HiraganaLayout()
                        }
                    }
                }
            }
        }
    }
}

enum class NihongoScreen(val title: String) {
    Home(title = "Home"),
    Dictionary(title = "Dictionary"),
    Profile(title = "Profile"),
    EditProfile(title = "Edit Profile"),
    SavedKanji(title = "Saved Kanji"),
    WordScanner(title = "Word Scanner"),

    Hiragana(title = "Hiragana"),
}

@Composable
fun MenuBar(
    onHomeClick: () -> Unit,
    onDictionaryClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondaryContainer)
    ) {
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onDictionaryClick) {
                Icon(
                    imageVector = Icons.Filled.List,
                    contentDescription = "Learn",
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.outline
                )
            }
            IconButton(onClick = onHomeClick) {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = "Home",
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
            IconButton(onClick = onProfileClick) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Profile",
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}

@Composable
fun MenuTabText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        fontSize = 18.sp,
        modifier = modifier
    )
}

@Preview
@Composable
fun TopMenu(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .statusBarsPadding()
            .padding(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        MenuTabText(text = "Nihongo Ninja")
        Spacer(modifier = Modifier.height(16.dp))
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )
    }
}
