package com.rockart.app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RockArtApp() }
    }
}

@Composable
fun RockArtApp() {
    val context = LocalContext.current
    var nome by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var marca by remember { mutableStateOf("") }
    var modelo by remember { mutableStateOf("") }
    var problema by remember { mutableStateOf("") }
    var servico by remember { mutableStateOf("Diagnóstico") }

    MaterialTheme(colorScheme = lightColorScheme(primary = androidx.compose.ui.graphics.Color(0xFFB3261E))) {
        Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.verticalScroll(rememberScrollState()).padding(22.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text("ROCK ART", fontSize = 30.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                Text("ASSISTÊNCIA TÉCNICA DE TELEMÓVEIS", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Golfe 1 · Luanda", color = MaterialTheme.colorScheme.onSurfaceVariant)
                HorizontalDivider()
                Text("Solicitar assistência", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                OutlinedTextField(nome, { nome = it }, label = { Text("Nome completo") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(telefone, { telefone = it }, label = { Text("Número de telefone") }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
                OutlinedTextField(marca, { marca = it }, label = { Text("Marca do telemóvel") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(modelo, { modelo = it }, label = { Text("Modelo") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Text("Tipo de serviço", fontWeight = FontWeight.SemiBold)
                listOf("Diagnóstico", "Troca de ecrã", "Troca de bateria", "Reparação de carga", "Software", "Outro").forEach {
                    Row {
                        RadioButton(selected = servico == it, onClick = { servico = it })
                        Text(it, modifier = Modifier.padding(top = 12.dp))
                    }
                }
                OutlinedTextField(problema, { problema = it }, label = { Text("Descreve o problema") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
                Button(onClick = {
                    if (nome.isBlank() || telefone.isBlank() || marca.isBlank() || modelo.isBlank() || problema.isBlank()) {
                        Toast.makeText(context, "Preenche todos os campos.", Toast.LENGTH_LONG).show()
                    } else {
                        Toast.makeText(context, "Pedido preenchido! A ligação online será activada na próxima etapa.", Toast.LENGTH_LONG).show()
                    }
                }, modifier = Modifier.fillMaxWidth()) { Text("Enviar pedido") }
                Text("ROCK ART · Qualidade e confiança", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
