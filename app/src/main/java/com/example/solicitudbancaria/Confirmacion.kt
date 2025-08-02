package com.example.solicitudbancaria

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun Confirmacion(onNavigateToNext: () -> Unit){

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
        ) {
        Text(text = "Confirmacion", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Button(
            onClick = {
                onNavigateToNext
            }
        ) {
            Text(text = "Finalizar y enviar")
        }
    }
}