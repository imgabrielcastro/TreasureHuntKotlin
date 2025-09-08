import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Pista1Screen(navController: NavHostController) {
    CharadeScreen(
        question = "O que tem chaves mas não abre portas?",
        answer = "piano",
        onCorrect = { navController.navigate("pista2") }
    )
}
