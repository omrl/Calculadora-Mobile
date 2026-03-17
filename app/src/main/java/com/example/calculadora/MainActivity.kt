package com.example.calculadora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Calculadora()
        }
    }
}

@Composable
fun Calculadora(){
    Column(
        modifier = Modifier.fillMaxSize()
        ) {

        // Área do Visor (Onde o número aparece)
        Text(
            text = "0",
            modifier = Modifier.fillMaxWidth().padding(24.dp),
            fontSize = 48.sp
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Primeira Linha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("7") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("8") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("9") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("/") }
            }

            // Segunda Linha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("4") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("5") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("6") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("*") }
            }

            // Terceira Linha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("1") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("2") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("3") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("-") }
            }

            // Quarta linha
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("0") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("C") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("=") }
                Button(modifier = Modifier.weight(1f).height(80.dp), onClick = {}) { Text("+") }
            }
        }
    }
}

@Preview (showBackground = true)
@Composable
fun PreviewHome(){
    Calculadora()
}