package br.edu.up.desafioparaosalunos

import Tela2
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "tela1") {
        composable("tela1") { Tela1(navController) }
        composable("tela2/{personagemjson}") { backStackEntry ->
            val personagemJson = backStackEntry.arguments?.getString("personagemjson")
            Tela2(navController, personagemJson)
        }
    }

}