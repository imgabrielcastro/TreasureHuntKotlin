import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Pista2Screen(navController: NavHostController) {
    CharadeScreen(
        question = "O que sempre vem, mas nunca chega?",
        answer = "amanhã",
        onCorrect = { navController.navigate("pista3") }
    )
}
