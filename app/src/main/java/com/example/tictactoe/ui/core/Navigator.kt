package com.example.tictactoe.ui.core

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.tictactoe.ui.core.Router.*
import com.example.tictactoe.ui.game.GameScreen
import com.example.tictactoe.ui.home.HomeScreen


@Composable
fun ContentWrapper(navigationController: NavHostController){
    NavHost(
        navController = navigationController,
        startDestination = Home.route){

        composable(Home.route){
            HomeScreen(navigateToGame = {gameId,userId,owner ->
                navigationController.navigate(Game.createRoute(gameId,userId,owner))
            } )
        }
        composable(Game.route,
            arguments = listOf(
                navArgument("gameId"){type = NavType.StringType},
                navArgument("userId"){type = NavType.StringType},
                navArgument("owner"){type = NavType.BoolType}
            )){
            GameScreen(
                gameId = it.arguments?.getString("gameId").orEmpty(),
                userId = it.arguments?.getString("userId").orEmpty(),
                owner = it.arguments?.getBoolean("owner") ?: false,
                navigateToHome = { navigationController.popBackStack()}
            )

        }

    }

}

sealed class Router(val route: String){
    object Home: Router("home")
    object Game: Router("game/{gameId}/{userId}/{owner}"){
        fun createRoute(gameId:String,userId:String,owner:Boolean):String{
            return "game/$gameId/$userId/$owner"
        }
    }
}