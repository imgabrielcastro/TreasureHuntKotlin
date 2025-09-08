import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun Pista3Screen(navController: NavHostController) {
    CharadeScreen(
        question = "O que é maior que um elefante mas não pesa nada?",
        answer = "sombra",
        onCorrect = { navController.navigate("tesouro") }
    )
}
