package com.devbridge.app.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BottomNavBar
import com.devbridge.app.ui.components.DbBlue
import com.devbridge.app.ui.components.DbGreen
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun AdminDashboardScreen(onOpenHome: () -> Unit, onOpenCreate: () -> Unit = {}) {
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(0.dp)) {
            Box(modifier = Modifier.fillMaxWidth().background(Brush.verticalGradient(listOf(Color(0xFF5A2AE0), Color(0xFF2A0E74)))).padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "☰", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onOpenHome() })
                    Text(text = "Admin Dashboard", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 14.dp))
                    Spacer(modifier = Modifier.weight(1f))
                    Box(modifier = Modifier.background(Color(0xFFFA3E3E), RoundedCornerShape(999.dp)).padding(horizontal = 8.dp, vertical = 4.dp)) { Text(text = "3", color = Color.White) }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "🔔", color = DbText, fontSize = 24.sp, modifier = Modifier.clickable { })
                }
            }

            Column(modifier = Modifier.padding(18.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard(title = "Total Users", value = "1,245", accent = DbPurple, modifier = Modifier.fillMaxWidth(0.48f))
                    StatCard(title = "Total Projects", value = "534", accent = DbBlue, modifier = Modifier.fillMaxWidth(0.48f))
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    StatCard(title = "Total Sponsors", value = "89", accent = DbGreen, modifier = Modifier.fillMaxWidth(0.48f))
                    StatCard(title = "Reports", value = "12", accent = Color(0xFFF4A13D), modifier = Modifier.fillMaxWidth(0.48f))
                }

                Spacer(modifier = Modifier.height(18.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Recent Projects", color = DbText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "See All  ›", color = DbPurple2, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { })
                }

                Spacer(modifier = Modifier.height(12.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(24.dp)) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        listOf("SmartNote | Active", "HealthCare+ | Pending", "Travel Buddy | Review").forEachIndexed { index, text ->
                            Row(modifier = Modifier.fillMaxWidth().padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                GlyphBadge(text.take(1), listOf(DbPurple, DbBlue, Color(0xFFF4A13D))[index], size = 56.dp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(text = text.split("|")[0].trim(), color = Color(0xFF0B0D14), fontWeight = FontWeight.SemiBold)
                                    Text(text = "By " + listOf("Rahul Sharma", "Ananya Sharma", "Karan Mehta")[index], color = Color(0xFF6A6D7B))
                                }
                                Text(text = text.split("|")[1].trim(), color = listOf(Color(0xFF19A44B), Color(0xFF2E6EE9), Color(0xFFF2A12B))[index], fontWeight = FontWeight.SemiBold)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(text = "⋮", color = Color(0xFF1C1E28), fontSize = 22.sp, modifier = Modifier.clickable { })
                            }
                            if (index < 2) Spacer(modifier = Modifier.height(4.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                BottomNavBar(
                    active = 0,
                    onHome = onOpenHome,
                    onProjects = { },
                    onCreate = onOpenCreate,
                    onMessages = { },
                    onProfile = { }
                )
            }
        }
    }
}

@Composable
private fun StatCard(title: String, value: String, accent: Color, modifier: Modifier = Modifier) {
    Card(colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(24.dp), modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {
            GlyphBadge(title.take(1), accent.copy(alpha = 0.18f), size = 56.dp, glyphColor = accent)
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = title, color = Color(0xFF4A4D5A), fontWeight = FontWeight.SemiBold)
            Text(text = value, color = Color(0xFF0A0B12), fontSize = 30.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(18.dp))
            Text(text = "↗ 12.5% vs last week", color = accent, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Box(modifier = Modifier.fillMaxWidth().height(38.dp).background(Brush.horizontalGradient(listOf(accent.copy(alpha = 0.18f), Color.Transparent)), RoundedCornerShape(14.dp)))
        }
    }
}
