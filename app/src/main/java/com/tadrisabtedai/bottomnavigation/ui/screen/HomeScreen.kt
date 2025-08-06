package com.tadrisabtedai.navigation.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tadrisabtedai.bottomnavigation.navigation.BtnNavScreen

@Composable
fun HomeScreen(
    navController: NavHostController,
    username: String = "کاربر عزیز"
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.Top),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "سلام، $username 👋",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "به اپلیکیشن آموزش ریاضی خوش آمدید!",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { /* رفتن به بخش تدریس */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("تدریس")
        }

        Button(
            onClick = { /* رفتن به بخش گام به گام */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("گام به گام")
        }

        Button(
            onClick = { /* رفتن به بخش آزمون */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("آزمون آنلاین")
        }

        OutlinedButton(
            onClick = {
                navController.navigate(BtnNavScreen.Profile.paramsWithArgs(username))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("پروفایل")
        }
    }
}
