package com.aditya.projectrdx.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aditya.projectrdx.constants.screenRoutes
import com.aditya.projectrdx.screens.HomePage
import com.aditya.projectrdx.screens.SplashPage


@Composable
fun MyNavigation(){

    val navController=rememberNavController()
    NavHost(navController = navController, startDestination = screenRoutes.SplashScreen.route){

        composable(screenRoutes.SplashScreen.route){
            SplashPage(navController)
        }


        composable(screenRoutes.HomeScreen .route) {
            HomePage()
        }




    }

}