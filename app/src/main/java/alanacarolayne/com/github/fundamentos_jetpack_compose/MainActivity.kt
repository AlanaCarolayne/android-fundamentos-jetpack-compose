package alanacarolayne.com.github.fundamentos_jetpack_compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import alanacarolayne.com.github.fundamentos_jetpack_compose.ui.theme.FundamentosjetpackcomposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FundamentosjetpackcomposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CardMensagem(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Inicial(modifier: Modifier = Modifier) {
    Column(modifier = modifier.background(color = Color.Blue)) {
        TextoCustomizado("Primeira função composable")
        Row {
            TextoCustomizado("Seja bem vindo!")
            TextoCustomizado("Olá ")
        }
    }
}

@Composable
fun TextoCustomizado(texto: String, modifier: Modifier = Modifier) {
    Text(
        text = texto,
        color = Color.White,
        modifier = modifier
    )
}

@Composable
fun NotificationBage(modifier: Modifier = Modifier) {
    Box(modifier = modifier.padding(16.dp), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .background(color = Color.Green)
        )
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color = Color.Red)
                .align(Alignment.TopEnd)
        )
    }
}

@Composable
fun CardMensagem(modifier: Modifier = Modifier) {
    Row(modifier = modifier.padding(16.dp)) {
        Image(
            painter = painterResource(id = R.drawable.baseline_person_24),
            contentDescription = "Foto do contato",
            modifier = Modifier
                .size(52.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Text(text = "Autor da mensagem")
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = "Conteúdo da mensagem")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFuncaoInicial() {
    FundamentosjetpackcomposeTheme {
        Inicial()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNotificationBage() {
    FundamentosjetpackcomposeTheme {
        NotificationBage()
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCardMensagem() {
    FundamentosjetpackcomposeTheme {
        CardMensagem()
    }
}
