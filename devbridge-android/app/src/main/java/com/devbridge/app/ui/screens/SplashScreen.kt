package com.devbridge.app.ui.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BrandLogo
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GradientButton
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun SplashScreen(onContinue: () -> Unit) {
    ScreenBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    BrandLogo(size = 145.dp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = buildAnnotatedString {
                            withStyle(style = androidx.compose.ui.text.SpanStyle(color = DbPurple2)) { append("Dev") }
                            withStyle(style = androidx.compose.ui.text.SpanStyle(color = DbText)) { append("Bridge") }
                        },
                        fontSize = 44.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Where Ideas Connect, Innovation Builds.",
                        color = DbMuted,
                        fontSize = 20.sp,
                        lineHeight = 28.sp
                    )
                }
            }

            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(11.dp).background(DbPurple2, RoundedCornerShape(999.dp)))
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.size(8.dp).background(Color(0x45FFFFFF), RoundedCornerShape(999.dp)))
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(modifier = Modifier.size(8.dp).background(Color(0x45FFFFFF), RoundedCornerShape(999.dp)))
                }
                Spacer(modifier = Modifier.height(20.dp))
                GradientButton(
                    text = "Get Started  →",
                    modifier = Modifier.fillMaxWidth().height(60.dp),
                    onClick = onContinue
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Already have an account? ", color = DbText.copy(alpha = 0.78f), fontSize = 18.sp)
                    Text(text = "Login", color = DbPurple2, fontSize = 18.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { onContinue() })
                }
                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}
