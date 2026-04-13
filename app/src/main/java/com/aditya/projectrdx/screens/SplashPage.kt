package com.aditya.projectrdx.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import com.aditya.projectrdx.constants.screenRoutes
import kotlinx.coroutines.delay

@Composable
fun SplashPage(navController: NavHostController) {

    LaunchedEffect(true) {
        delay(1500)
        navController.navigate(screenRoutes.HomeScreen)
    }



}