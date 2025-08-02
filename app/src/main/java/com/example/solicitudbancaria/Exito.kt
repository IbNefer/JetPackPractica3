package com.example.solicitudbancaria

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color

@Composable
fun Exito(onNavigateToHome: () -> Unit){

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        ) {
        Icon(
            imageVector = Icons.Outlined.Check,
            tint = Color.Black,
            contentDescription = "Exito",
        )
        Text(text = "Solicitud enviada")

        Button(
            onClick = {
                onNavigateToHome
            }
        ) {
            Text(text = "Ir al inicio!")
        }
    }

}