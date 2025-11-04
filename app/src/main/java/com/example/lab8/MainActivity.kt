package com.example.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab8.ui.theme.Lab8Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab8Theme {
                // Sử dụng Surface để bao bọc toàn bộ ứng dụng
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Mynavigation() // Gọi hàm thiết lập điều hướng
                }
            }
        }
    }
}

// Hàm thiết lập Navigation Graph (NavHost)
@Composable
fun Mynavigation()
{
    val navController = rememberNavController() // Tạo NavController

    // NavHost định nghĩa biểu đồ điều hướng
    NavHost(
        navController = navController,
        startDestination = Screen.Signin.rout // Màn hình bắt đầu: Đăng nhập
    ){
        // Định nghĩa đích đến Đăng nhập
        composable(Screen.Signin.rout){
            SignIn(navController = navController)
        }
        // Định nghĩa đích đến Trang chủ
        composable( Screen.Home.rout){
            HomeScreen(navController = navController)
        }
        // Định nghĩa đích đến Đăng ký
        composable(Screen.Signup.rout){
            SignUp(navController = navController)
        }
    }
}