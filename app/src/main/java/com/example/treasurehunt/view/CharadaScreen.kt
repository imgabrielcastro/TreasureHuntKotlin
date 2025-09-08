import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CharadeScreen(question: String, answer: String, onCorrect: () -> Unit) {
    var userAnswer by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(question, style = MaterialTheme.typography.headlineSmall)
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = userAnswer,
                onValueChange = { userAnswer = it },
                placeholder = { Text("Digite sua resposta") }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                if (userAnswer.trim().lowercase() == answer.lowercase()) {
                    errorMessage = ""
                    onCorrect()
                } else {
                    errorMessage = "Resposta incorreta! Tente novamente."
                }
            }) {
                Text("Responder")
            }
            if (errorMessage.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(errorMessage, color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
