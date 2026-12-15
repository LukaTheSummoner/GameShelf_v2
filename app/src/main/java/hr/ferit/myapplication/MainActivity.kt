package hr.ferit.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Game(
    val id: Int,
    val name: String,
    val platform: String,
    val description: String,
    val status: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GameLibraryScreen()
            }
        }
    }
}

@Composable
fun GameLibraryScreen() {

    var games by remember {
        mutableStateOf(
            listOf(
                Game(1, "GTA V", "PS5", "Open world igra", "Igram"),
                Game(2, "Minecraft", "PC", "Igra gradnje i istraživanja", "Završio"),
                Game(3, "FIFA 25", "PS5", "Nogometna igra", "Planiram igrati"),
                Game(4, "Forza Horizon 5", "Xbox", "Utrke automobila", "Igram")
            )
        )
    }

    var searchText by remember { mutableStateOf("") }
    var selectedPlatform by remember { mutableStateOf("Sve") }

    val platforms = listOf("Sve", "PS5", "PS4", "Xbox", "PC")

    val filteredGames = games.filter { game ->
        game.name.contains(searchText, ignoreCase = true) &&
                (selectedPlatform == "Sve" || game.platform == selectedPlatform)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "GameShelf",
            style = MaterialTheme.typography.headlineLarge
        )

        Text(
            text = "Moja kolekcija videoigara",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Pretraži igre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Filtriraj prema platformi:",
            style = MaterialTheme.typography.titleMedium
        )

        var expanded by remember { mutableStateOf(false) }

        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(selectedPlatform)
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                platforms.forEach { platform ->
                    DropdownMenuItem(
                        text = { Text(platform) },
                        onClick = {
                            selectedPlatform = platform
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Moje igre (${filteredGames.size})",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filteredGames, key = { it.id }) { game ->

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {

                                }
                        ) {
                            Text(
                                text = game.name,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(text = "Platforma: ${game.platform}")
                            Text(text = "Status: ${game.status}")
                        }

                        TextButton(
                            onClick = {
                                games = games.filter { it.id != game.id }
                            }
                        ) {
                            Text("Obriši")
                        }
                    }
                }
            }
        }

        Button(
            onClick = {

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("+ Dodaj novu igru")
        }
    }
}
