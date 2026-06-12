package com.devbridge.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.data.AuthManager
import com.devbridge.app.ui.components.BrandLogo
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbStroke
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GradientButton
import com.devbridge.app.ui.components.ScreenBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }
    var isReady by remember { mutableStateOf(false) }
    var showPassword by remember { mutableStateOf(false) }
    val logoScale by animateFloatAsState(
        targetValue = if (isReady) 1f else 0.92f,
        animationSpec = tween(durationMillis = 600),
        label = "registerLogoScale"
    )

    LaunchedEffect(Unit) {
        isReady = true
    }
    BackHandler {
        onBack()
    }

    ScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(28.dp))
                    .background(Brush.verticalGradient(listOf(DbSurface, DbSurface)))
                    .border(1.dp, DbStroke, RoundedCornerShape(28.dp))
                    .padding(24.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    BrandLogo(size = (86.dp * logoScale))
                    Spacer(modifier = Modifier.height(18.dp))
                    AnimatedVisibility(
                        visible = isReady,
                        enter = fadeIn(animationSpec = tween(600)) + slideInVertically(
                            initialOffsetY = { it / 4 },
                            animationSpec = tween(600)
                        )
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "Create Account", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Join DevBridge and turn your ideas into reality", color = DbMuted)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    OutlinedTextField(
                        value = name,
                        onValueChange = { name = it },
                        label = { Text("Full Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedTextColor = DbText,
                            unfocusedTextColor = DbText,
                            cursorColor = DbPurple2,
                            focusedBorderColor = DbPurple2,
                            unfocusedBorderColor = DbStroke,
                            focusedLabelColor = DbPurple2,
                            unfocusedLabelColor = DbMuted
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedTextColor = DbText,
                            unfocusedTextColor = DbText,
                            cursorColor = DbPurple2,
                            focusedBorderColor = DbPurple2,
                            unfocusedBorderColor = DbStroke,
                            focusedLabelColor = DbPurple2,
                            unfocusedLabelColor = DbMuted
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Password") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            Icon(
                                imageVector = if (showPassword) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                contentDescription = if (showPassword) "Hide password" else "Show password",
                                tint = DbMuted,
                                modifier = Modifier.clickable { showPassword = !showPassword }
                            )
                        },
                        colors = TextFieldDefaults.outlinedTextFieldColors(
                            focusedTextColor = DbText,
                            unfocusedTextColor = DbText,
                            cursorColor = DbPurple2,
                            focusedBorderColor = DbPurple2,
                            unfocusedBorderColor = DbStroke,
                            focusedLabelColor = DbPurple2,
                            unfocusedLabelColor = DbMuted
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))
                    GradientButton(text = "Register", modifier = Modifier.fillMaxWidth().height(58.dp)) {
                        val ok = AuthManager.register(name, email, password)
                        if (ok) {
                            error = ""
                            onBack()
                        } else {
                            error = "Please enter a name, valid email, and password"
                        }
                    }
                    if (error.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = error, color = DbPurple2)
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    Row {
                        Text(text = "Already have an account? ", color = DbText.copy(alpha = 0.75f))
                        Text(text = "Login", color = DbPurple2, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { onBack() })
                    }
                }
            }
        }
    }
}
