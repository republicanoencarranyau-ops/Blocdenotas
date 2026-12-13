
package es.miblocpersonal.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Negro = Color(0xFF111111)
private val Rojo = Color(0xFFE32636)
private val Pergamino = Color(0xFFF2E8D5)
private val Tinta = Color(0xFF252019)

data class Nota(
    val id: Int,
    val titulo: String,
    val contenido: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MiBlocPersonal()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiBlocPersonal() {
    var notas by remember { mutableStateOf(listOf<Nota>()) }
    var notaActual by remember { mutableStateOf<Nota?>(null) }
    var siguienteId by remember { mutableIntStateOf(1) }
    var menuAbierto by remember { mutableStateOf(false) }
    var titulo by remember { mutableStateOf("") }
    var contenido by remember { mutableStateOf("") }

    MaterialTheme {
        if (notaActual == null) {
            Scaffold(
                containerColor = Negro,
                topBar = {
                    TopAppBar(
                        title = {
                            Text(
                                "MI BLOC PERSONAL",
                                color = Color.White,
                                fontWeight = FontWeight.Black
                            )
                        },
                        navigationIcon = {
                            IconButton(onClick = {
                                menuAbierto = !menuAbierto
                            }) {
                                Icon(
                                    Icons.Default.Menu,
                                    contentDescription = "Menú",
                                    tint = Color.White
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Negro
                        )
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(
                        onClick = {
                            titulo = ""
                            contenido = ""
                            notaActual = Nota(siguienteId++, "", "")
                        },
                        containerColor = Rojo,
                        contentColor = Color.White
                    ) {
                        Icon(Icons.Default.Add, "Crear nota")
                    }
                }
            ) { padding ->
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    if (menuAbierto) {
                        Column(
                            Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF242424), RoundedCornerShape(12.dp))
                                .padding(16.dp)
                        ) {
                            listOf(
                                "Todas las notas",
                                "Notas recientes",
                                "Favoritos",
                                "Notas secretas",
                                "Mis apartados",
                                "Recordatorios",
                                "Copias de seguridad",
                                "Ajustes",
                                "Papelera"
                            ).forEach {
                                Text(
                                    it,
                                    color = Color.White,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { menuAbierto = false }
                                        .padding(vertical = 12.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                    }

                    Text(
                        "MIS NOTAS",
                        color = Rojo,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(12.dp))

                    if (notas.isEmpty()) {
                        Text(
                            "Todavía no tienes notas.\nPulsa + para crear la primera.",
                            color = Color.LightGray,
                            modifier = Modifier.padding(top = 20.dp)
                        )
                    }

                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(notas) { nota ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        notaActual = nota
                                        titulo = nota.titulo
                                        contenido = nota.contenido
                                    },
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF292929)
                                )
                            ) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(
                                        nota.titulo.ifBlank { "Sin título" },
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.height(5.dp))
                                    Text(
                                        nota.contenido,
                                        color = Color.LightGray,
                                        maxLines = 2
                                    )
                                }
                            }
                        }
                    }
                }
            }
        } else {
            Scaffold(
                containerColor = Pergamino,
                topBar = {
                    TopAppBar(
                        title = {
                            Text("MI NOTA", color = Tinta)
                        },
                        navigationIcon = {
                            IconButton(onClick = {
                                val actual = notaActual!!
                                notas = if (notas.any { it.id == actual.id }) {
                                    notas.map {
                                        if (it.id == actual.id) {
                                            actual.copy(
                                                titulo = titulo,
                                                contenido = contenido
                                            )
                                        } else it
                                    }
                                } else {
                                    notas + actual.copy(
                                        titulo = titulo,
                                        contenido = contenido
                                    )
                                }
                                notaActual = null
                            }) {
                                Icon(
                                    Icons.Default.ArrowBack,
                                    "Volver",
                                    tint = Tinta
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = Pergamino
                        )
                    )
                }
            ) { padding ->
                Column(
                    Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(horizontal = 22.dp, vertical = 16.dp)
                ) {
                    TextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        placeholder = { Text("Título de la nota") },
                        textStyle = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = Tinta
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Pergamino,
                            unfocusedContainerColor = Pergamino,
                            focusedTextColor = Tinta,
                            unfocusedTextColor = Tinta,
                            focusedIndicatorColor = Rojo,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(12.dp))

                    TextField(
                        value = contenido,
                        onValueChange = { contenido = it },
                        placeholder = { Text("Empieza a escribir...") },
                        textStyle = MaterialTheme.typography.bodyLarge.copy(
                            color = Tinta,
                            lineHeight = 27.sp
                        ),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Pergamino,
                            unfocusedContainerColor = Pergamino,
                            focusedTextColor = Tinta,
                            unfocusedTextColor = Tinta,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        minLines = 10
                    )
                }
            }
        }
    }
}
