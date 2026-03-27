package com.example.aavsdos

import android.net.TetheringManager
import android.os.Bundle
import android.widget.Button
import android.widget.NumberPicker
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.aavsdos.ui.theme.AAVSDOSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AAVSDOSTheme {
                Pantalla()
                }
            }
        }
    }


@Composable
fun Pantalla() {
    var nombre by remember { mutableStateOf("") }
    val lista = remember { mutableStateListOf<String>() }

    Column(modifier = Modifier.padding(20.dp)) {

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Row {
            Button(onClick = {
                if (nombre.isNotBlank()) {
                    lista.add(nombre)
                    nombre = ""
                }
            }) {
                Text("Guardar")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button(onClick = { lista.clear() }) {
                Text("Limpiar")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Lista:")

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .border(2.dp, Color.Blue)
                .padding(10.dp)
        ) {
            itemsIndexed(lista) { index, item ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(item)
                    Text("${index + 1}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantalla() {
    AAVSDOSTheme {
        Pantalla()
    }
}