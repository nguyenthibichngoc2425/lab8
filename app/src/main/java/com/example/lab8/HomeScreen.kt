package com.example.lab8

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
import com.example.lab8.ui.theme.TealBlue
import com.example.lab8.ui.theme.BrightOrange


@Composable
fun HomeScreen(navController: NavController) {
    val firebaseAuth = FirebaseAuth.getInstance()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.imgg),
            contentDescription = "Background ",
            contentScale = ContentScale.Crop, // Đảm bảo lấp đầy Box
            modifier = Modifier.fillMaxSize(),
            alpha = 0.6f // Giảm độ trong suốt
        )

        // 2. Nội dung chính
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "IceCuniuu",
                fontSize = 48.sp,
                fontWeight = FontWeight.ExtraBold,
                color = BrightOrange
            )
            // ... (Phần UI khác)
            Spacer(modifier = Modifier.height(64.dp))

            // Nút Start Order
            Button(
                onClick = { /* ... */ },
                colors = ButtonDefaults.buttonColors(containerColor = BrightOrange),
                modifier = Modifier
                    .width(200.dp).height(50.dp)
            ) {
                Text("START ORDER", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Nút ĐĂNG XUẤT (SIGN OUT)
            OutlinedButton(
                onClick = {
                    firebaseAuth.signOut() // Đăng xuất khỏi Firebase
                    navController.navigate(Screen.Signin.rout) { // Chuyển hướng về màn hình đăng nhập
                        popUpTo(Screen.Home.rout) { inclusive = true }
                    }
                },
                border = BorderStroke(2.dp, TealBlue), // Đã sửa lỗi color
                colors = ButtonDefaults.outlinedButtonColors(contentColor = TealBlue),
                modifier = Modifier
                    .width(200.dp).height(50.dp)
            ) {
                Text("Sign Out", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}