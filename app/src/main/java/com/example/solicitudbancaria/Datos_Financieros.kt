package com.example.solicitudbancaria

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun Datos_Financieros(onNavigateToNext: () -> Unit){

    var ingreso by remember { mutableStateOf("") }

    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
    ){
        Text(text = "Datos Financieros", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        TextField(
            value = ingreso,
            onValueChange = { newIngreso ->
                ingreso = newIngreso
            },
            label = {
                Text("Ingresar ingreso mensual")
            }
        )
        Button(onNavigateToNext, enabled = true) {
            Text(text = "Siguitente")
        }
    }
}