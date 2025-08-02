package com.example.solicitudbancaria

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "Bienvenida"
    ) {
        composable(route = "Bienvenida"){
            Bienvenida(
                onNavigateToNext =
                    {navController.navigate("Datos_personales")
                    }
            )
        }
        composable(route = "Datos_personales"){
            Datos_personales(onNavigateToNext = {navController.navigate("Datos_Financieros")} )
        }
        composable(route = "Datos_Financieros"){
            Datos_Financieros(onNavigateToNext = {navController.navigate("Confirmacion")})
        }
        composable(route = "Confirmacion"){
            Confirmacion(onNavigateToNext = {navController.navigate("Exito")})
        }
        composable(route = "Exito"){
            Exito(onNavigateToHome = {navController.popBackStack()})
        }
    }
}