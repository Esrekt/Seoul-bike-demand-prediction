package com.ekranfotografim.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.ekranfotografim.feature.detail.DetailScreen
import com.ekranfotografim.feature.home.HomeScreen
import com.ekranfotografim.feature.onboarding.OnboardingScreen
import com.ekranfotografim.feature.search.SearchScreen

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "onboarding") {
        composable("onboarding") { OnboardingScreen { nav.navigate("home") } }
        composable("home") {
            HomeScreen(onSearch = { nav.navigate("search") }, onOpenDetail = { nav.navigate("detail/$it") })
        }
        composable("search") { SearchScreen(onOpenDetail = { nav.navigate("detail/$it") }) }
        composable("detail/{id}", arguments = listOf(navArgument("id") { type = NavType.StringType })) {
            DetailScreen(id = it.arguments?.getString("id").orEmpty())
        }
    }
}
