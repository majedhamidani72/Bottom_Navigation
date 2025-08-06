package com.tadrisabtedai.bottomnavigation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BtnNavScreen(val route: String, val title: String, val icon: ImageVector) {
    object Home : BtnNavScreen("home" , "Home" , Icons.Default.Home)
    object Profile : BtnNavScreen("profile" , "Profile" , Icons.Default.Person)
    object Settings : BtnNavScreen("settings" , "Settings" , Icons.Default.Settings)

    companion object {
        val btmNavItems = listOf(
            Home,
            Profile,
            Settings
        )
    }

    //فان برای قالب داده ها جهت دریافت آنها در صفحه هوم
    fun routeWithArgs(vararg args: String): String {
        return buildString {
            append(route)
            args.forEachIndexed() { index, _ ->
                append("?$index={$index}")
            }
        }
    }
    //فان برای مقدار دهی واقعی جهت استفاده در صفحه لاگین برای فرستادن داده های واقعی
    fun paramsWithArgs(vararg args: String): String {
        return buildString {
            append(route)
            args.forEachIndexed() { index, value ->
                append("?$index=$value")
            }
        }
    }


}