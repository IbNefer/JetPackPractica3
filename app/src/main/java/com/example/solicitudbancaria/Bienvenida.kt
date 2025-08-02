package com.example.solicitudbancaria

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.sp

@Composable
fun Bienvenida(onNavigateToNext: () -> Unit){

    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Text(text = "Bienvenido a mi app", fontSize = 20.sp, modifier = Modifier.weight(1f))

        Text(text = "Bienvenida a la app de gestion financiera personales. En esta app te ayudamos a cuidar tus finanzas.")

        Button(onNavigateToNext) {
            Text(text = "Navegar hacia Datos personales")
        }
    }

}