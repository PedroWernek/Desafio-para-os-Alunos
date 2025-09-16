package br.edu.up.desafioparaosalunos

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun Tela1(navController: NavController) {
    val personagens = listOf(
        Personagem("Legolas", "Elfo", "Ranger", 12),
        Personagem("Gimli", "Anão", "Guerreiro", 10),
        Personagem("Aragorn", "Humano", "Rei/Guerreiro", 15),
        Personagem("Gandalf", "Maia", "Mago", 20),
        Personagem("Frodo", "Hobbit", "Portador do Anel", 8),
        Personagem("Samwise", "Hobbit", "Jardineiro/Companheiro", 9),
        Personagem("Boromir", "Humano", "Cavaleiro de Gondor", 11),
        Personagem("Galadriel", "Elfo", "Rainha da Floresta", 18)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .background(color = MaterialTheme.colorScheme.primary)
                .padding(10.dp)
        ) {
            Text(
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                ),
                text = "Personagens"
            )
        }

        LazyColumn {
            items(personagens) { personagem ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            val personagemJson = Json.encodeToString(personagem)
                            navController.navigate("tela2/$personagemJson")
                        }
                        .padding(8.dp)
                ) {
                    Text("Nome: ${personagem.nome}", fontWeight = FontWeight.Bold)
                    Text("Espécie: ${personagem.especie}")
                }
            }
        }
    }
}
