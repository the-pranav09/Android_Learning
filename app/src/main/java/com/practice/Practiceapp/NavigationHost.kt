package com.practice.Practiceapp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.Navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute

@Composable
fun NavigationHost() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routs.Login) { //now screen start with Login beacuse we rout on Login screen using "StartDestination".

        composable<Routs.Login>{
            Login(navController)
        }

        composable<Routs.UiScreen>{

            val data = it.toRoute<Routs.UiScreen>() // hold the upcoming data from Uiscreen. store the "data class" Data.
            UIScreen_Navigation(navController, name = data.name, id = data.id, pass = data.pass)
        }
    }
}