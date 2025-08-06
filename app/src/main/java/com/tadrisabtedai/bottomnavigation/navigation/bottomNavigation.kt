package com.tadrisabtedai.bottomnavigation.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.navArgument
import com.tadrisabtedai.bottomnavigation.ui.screen.ProfileScreen
import com.tadrisabtedai.bottomnavigation.ui.screen.SettingsScreen
import com.tadrisabtedai.navigation.ui.screens.HomeScreen

@Composable
fun BottomNavigationBar(navController: NavController) {
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    NavigationBar {
        BtnNavScreen.btmNavItems.forEach { screen ->
            NavigationBarItem(
                icon = {
                    Icon(screen.icon, contentDescription = screen.title)
                },
                label = {
                    Text(screen.title)
                },
                selected = currentRoute == screen.route,
                onClick = {
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                }
            )
        }
    }

}

@Composable
fun setUpBottomNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues
) {
    NavHost(
        navController = navController,
        startDestination = BtnNavScreen.Home.route,
        modifier = Modifier.padding(paddingValues)

    ) {
        composable(BtnNavScreen.Home.route) {
            HomeScreen(navController)
        }
        composable(
            route = BtnNavScreen.Profile.routeWithArgs("0"),
            arguments = listOf(
                navArgument("0") {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) {
            val username = it.arguments?.getString("0")
            ProfileScreen(navController, username)
        }

        composable(BtnNavScreen.Settings.route) {
            SettingsScreen(navController)
        }
    }

}


