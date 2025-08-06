package com.tadrisabtedai.bottomnavigation.ui.screen


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tadrisabtedai.bottomnavigation.R
import com.tadrisabtedai.bottomnavigation.navigation.BtnNavScreen

@Composable
fun ProfileScreen(navController: NavHostController, username: String?) {
    // فرضی: اطلاعات کاربر (می‌تونی بعداً از ViewModel بگیری)
    var username by remember { mutableStateOf("ماجد حمیدانی") }
    var email by remember { mutableStateOf("majid@example.com") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // عکس پروفایل
        Image(
            painter = painterResource(id = R.drawable.ic_profile), // آیکون فرضی
            contentDescription = "Profile Picture",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )

        // نام کاربر
        Text(text = username, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)

        // ایمیل
        Text(text = email, style = MaterialTheme.typography.bodyMedium)

        // دکمه ویرایش
        Button(onClick = {
            // بعداً می‌تونی صفحه ویرایش هم اضافه کنی
        }) {
            Text("ویرایش پروفایل")
        }

        // دکمه خروج از حساب
        OutlinedButton(onClick = {
            navController.navigate(BtnNavScreen.Profile.route) {
                popUpTo(BtnNavScreen.Profile.route) { inclusive = true }
            }
        }) {
            Text("خروج از حساب")
        }
    }
}
