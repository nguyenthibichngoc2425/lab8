package com.example.lab8

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth
// Import màu sắc từ theme
import com.example.lab8.ui.theme.TealBlue
import com.example.lab8.ui.theme.BrightOrange

@Composable
fun SignIn(navController: NavController) {
    val firebaseAuth = FirebaseAuth.getInstance()
    val context = LocalContext.current

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // **********************************************
    // ********* GIAO DIỆN CHÍNH (BOX VÀ CARD) *********
    // **********************************************
    Box(
        modifier = Modifier
            .fillMaxSize()
            // Nền Gradient nhẹ nhàng
            .background(Brush.verticalGradient(
                colors = listOf(Color(0xFFE0F7FA), Color.White)
            ))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        // Card chứa Form Đăng nhập
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(20.dp), // Bo góc lớn hơn
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier
                    .padding(horizontal = 24.dp, vertical = 32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 1. HEADER (Logo/Tên Brand)
                Text(
                    text = "IceCuniuu",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Black, // Đậm hơn
                    color = BrightOrange // Dùng màu cam cho tên brand
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Welcome Back! Sign in to order.",
                    fontSize = 16.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(32.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = TealBlue),
                    modifier = Modifier.fillMaxWidth()

                )
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password (Min 6 characters)") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = TealBlue),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(32.dp))

                // 4. NÚT SIGN IN (CTA - CALL TO ACTION)
                Button(
                    onClick = {
                        // ********* LOGIC XÁC THỰC FIREBASE *********
                        if (email.isNotEmpty() && password.isNotEmpty()) {
                            firebaseAuth.signInWithEmailAndPassword(email, password)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        Toast.makeText(context, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show()
                                        navController.navigate(Screen.Home.rout) {
                                            popUpTo(Screen.Signin.rout) { inclusive = true }
                                        }
                                    } else {
                                        Toast.makeText(context, task.exception?.message ?: "Lỗi đăng nhập!", Toast.LENGTH_LONG).show()
                                    }
                                }
                        } else {
                            Toast.makeText(context, "Không được để trống Email hoặc Password!", Toast.LENGTH_SHORT).show()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BrightOrange),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(55.dp), // Nút cao hơn
                    shape = RoundedCornerShape(12.dp) // Bo góc nút
                ) {
                    Text("SIGN IN", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // 5. CHUYỂN ĐẾN ĐĂNG KÝ (SIGN UP)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Chưa có tài khoản? ", color = Color.Gray)
                    Text(
                        text = "Đăng ký ngay!",
                        color = TealBlue,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.clickable {
                            navController.navigate(Screen.Signup.rout)
                        }
                    )
                }
            }
        }
    }
}