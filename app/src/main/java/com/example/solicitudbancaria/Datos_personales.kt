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

@Composable
fun Datos_personales(onNavigateToNext: () -> Unit){
    var email by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }


    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
    ){
        TextField(value = email, onValueChange = {newEmail ->
            email = newEmail
        }, label = {
            Text("Enter email")
        }
        )

        TextField(value = name,
            onValueChange = {newName ->
            name = newName
        }, label = {
            Text("Enter name")
        }
        )

        Button(onNavigateToNext, enabled = true) {
            Text(text = "Navegar hacia Datos")
        }
    }

}