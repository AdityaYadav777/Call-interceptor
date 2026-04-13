package com.aditya.projectrdx.constants

sealed class screenRoutes (val route: String){

 object  SplashScreen : screenRoutes ("splash_screen")
 object  LoginScreen : screenRoutes ("login_screen")
 object  HomeScreen : screenRoutes ("home_screen")

}