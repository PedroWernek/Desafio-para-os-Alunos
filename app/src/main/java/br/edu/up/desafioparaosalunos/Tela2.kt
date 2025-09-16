import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import br.edu.up.desafioparaosalunos.Personagem
import kotlinx.serialization.json.Json

@Composable
fun Tela2(navController: NavController, personagemJson: String?) {
    val personagem = personagemJson?.let {
        val decoded = Uri.decode(it)
        Json.decodeFromString<Personagem>(decoded)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(10.dp)
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Voltar",
                    tint = Color.White
                )
            }
            Text(
                text = "Detalhes do Personagem",
                style = TextStyle(
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            )
        }

        personagem?.let {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Nome: ${it.nome}", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Espécie: ${it.especie}", fontSize = 16.sp)
                Text("Classe: ${it.classe}", fontSize = 16.sp)
                Text("Level: ${it.level}", fontSize = 16.sp)
            }
        }
    }
}
