package com.tadrisabtedai.bottomnavigation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlendMode.Companion.Screen
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tadrisabtedai.bottomnavigation.navigation.BtnNavScreen

@Composable
fun SettingsScreen(navController: NavHostController) {
    var notificationsEnabled by remember { mutableStateOf(true) }
    var selectedLanguage by remember { mutableStateOf("فارسی") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Text(
            text = "تنظیمات",
            style = MaterialTheme.typography.headlineMedium
        )

        // اعلان‌ها
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("فعال‌سازی اعلان‌ها")
            Switch(
                checked = notificationsEnabled,
                onCheckedChange = { notificationsEnabled = it }
            )
        }

        // انتخاب زبان
        Column {
            Text("انتخاب زبان:")
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                listOf("فارسی", "انگلیسی").forEach { language ->
                    Button(
                        onClick = { selectedLanguage = language },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedLanguage == language) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.secondary
                        )
                    ) {
                        Text(language)
                    }
                }
            }
        }

        // دکمه خروج از حساب کاربری
        Button(
            onClick = {

                }
            ,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("خروج از حساب")
        }
    }
}
