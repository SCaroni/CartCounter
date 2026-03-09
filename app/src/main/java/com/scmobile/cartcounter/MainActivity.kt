package com.scmobile.cartcounter


import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import com.scmobile.cartcounter.ui.theme.CartCounterTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Save
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Translate


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CartCounterTheme {
                CartCounterApp()
            }
        }
    }
}

fun salvarContadores(
    context: Context,
    vazios: Int,
    cheios: Int
) {
    val prefs = context.getSharedPreferences("cart_counter",Context.MODE_PRIVATE)
    prefs.edit()
        .putInt("vazios",vazios)
        .putInt("cheios",cheios)
        .apply()
}

fun carregarCheios(context: Context): Int{
    val prefs = context.getSharedPreferences("cart_counter", Context.MODE_PRIVATE)
    return prefs.getInt("cheios", 0)
}

fun carregarVazios(context: Context): Int{
    val prefs = context.getSharedPreferences("cart_counter", Context.MODE_PRIVATE)
    return prefs.getInt("vazios", 0)
}

fun compartilhar(context: Context, texto: String) {

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texto)
    }

    val chooser = Intent.createChooser(intent, "Compartilhar")
    context.startActivity(chooser)
}

@Composable
fun CartCounterApp() {

    // 🔹 CONTEXTO
    val context = LocalContext.current

    // Contagem individual
    var emptyCount by remember {
        mutableStateOf(0)
    }
    var fullCount by remember {
        mutableStateOf(0)
    }

    var lastEmpty by remember {
        mutableStateOf(carregarVazios(context))
    }
    var lastFull by remember {
        mutableStateOf(carregarCheios(context))
    }

    // 🔹 TRADUTOR
    var isPortuguese by remember { mutableStateOf(false) }
    val titleText = if (isPortuguese) "Contador de Carrinhos" else "Cart Counter"
    val emptyText = if (isPortuguese) "Carrinho Vazio" else "Empty Cart"
    val fullText = if (isPortuguese) "Carrinho Cheio" else "Full Cart"

    // Ultima contagem
    val lastCountText =
        if (isPortuguese)
            "Última contagem: $lastEmpty Vazios · $lastFull Cheios"
        else
            "Last count: $lastEmpty Empty · $lastFull Full"

    Scaffold{ paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Título fixo no topo
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(16.dp))
                    .border(
                        width = 6.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ){
                Text(
                    text = titleText,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineLarge,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    softWrap = true,
                    lineHeight = 40.sp
                )
            }
            // 🔹 ÚLTIMA CONTAGEM
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .background(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(8.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = lastCountText,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center
                )
            }
            // Metade Superior (Empty)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(16.dp))
                    .border(
                        width = 6.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                CounterSection(
                    title = emptyText,
                    count = emptyCount,
                    onIncrement = {
                        emptyCount++
                        salvarContadores(context, emptyCount, fullCount)
                  },
                    onDecrement = {
                        if (emptyCount > 0) {
                            emptyCount--
                            salvarContadores(context, emptyCount, fullCount)
                        }
                    }
                )
            }

            // Metade Inferior
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(16.dp))
                    .border(
                        width = 6.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                CounterSection(
                    title = fullText,
                    count = fullCount,
                    onIncrement = {
                        fullCount++
                        salvarContadores(context, emptyCount, fullCount)
                  },
                    onDecrement = {
                        if (fullCount > 0) {
                            fullCount--
                            salvarContadores(context, emptyCount, fullCount)
                        }
                    }
                )
            }

            // Rodape
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .border(
                        width = 6.dp,
                        color = MaterialTheme.colorScheme.primary,
                        shape = RoundedCornerShape(16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Botão Savar
                    Button(
                        onClick = {
                            // Salva a última contagem
                            lastEmpty = emptyCount
                            lastFull = fullCount
                            salvarContadores(context, lastEmpty ,lastFull)

                            // 3️⃣ ZERA PARA NOVA CONTAGEM
                            emptyCount = 0
                            fullCount = 0
                        },
                        modifier = Modifier.width(80.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Save,
                            contentDescription = "Salvar",
                            tint = MaterialTheme.colorScheme.onSecondary
                        )
                    }

                    // Botão Compartilhar
                    val mensagem = """
                        Resultado da contagem
                        
                        Cheios: $fullCount
                        Vazios: $emptyCount
                        Leitura Anterior:
                        Cheios: $lastFull
                        Vazios: $lastEmpty
                        """.trimIndent()
                    Button(
                        onClick = {
                            lastEmpty = emptyCount
                            lastFull = fullCount

                            compartilhar(
                                context,
                                mensagem)

                        },
                        modifier = Modifier.width(80.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = "Compartilhar",
                            tint = MaterialTheme.colorScheme.onSecondary
                        )
                    }

                    // Botão IDIOMA
                    Button(
                        onClick = {
                            isPortuguese = !isPortuguese
                        },
                        modifier = Modifier.width(80.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = if (isPortuguese) "Switch language" else "Trocar idioma",
                            tint = MaterialTheme.colorScheme.onSecondary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CounterSection(
    title: String,
    count: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = count.toString(),
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(56.dp)
        ) {
            Button(
                onClick = onDecrement,
                modifier = Modifier.width(80.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Remove,
                    contentDescription = "Remove",
                    tint = MaterialTheme.colorScheme.onError
                )
            }

            Button(
                onClick = onIncrement,
                modifier = Modifier.width(80.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Adicionar",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}
