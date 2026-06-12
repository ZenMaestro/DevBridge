package com.devbridge.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun ProfileScreen(
    onEdit: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
    BackHandler {
        onOpenHome()
    }
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "My Profile", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.weight(1f))
                Text(text = "⚙", color = DbText, fontSize = 24.sp, modifier = Modifier.clickable { onEdit() })
            }

            Spacer(modifier = Modifier.height(18.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        GlyphBadge("◔", Color(0xFF7B3DFF), size = 110.dp, glyphColor = DbText)
                        Spacer(modifier = Modifier.weight(1f))
                        Column {
                            Text(text = "Ananya Sharma", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                            Text(text = "@ananya_dev", color = DbMuted)
                            Spacer(modifier = Modifier.height(8.dp))
                            PillChip("Mobile App Developer", selected = true)
                        }
                    }
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        StatColumn("18", "Projects")
                        StatColumn("24", "Collaborators")
                        StatColumn("128", "Reviews")
                        StatColumn("2.4K", "Downloads")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "About me", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "View More", color = DbPurple2, modifier = Modifier.clickable { })
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Passionate mobile app developer who loves building meaningful products and solving real-world problems through code.", color = DbText.copy(alpha = 0.85f), lineHeight = 26.sp)
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        listOf("Flutter", "Dart", "Firebase", "REST API", "+5 more").forEach { PillChip(it) }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Activity Overview", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "View All Activity", color = DbPurple2, modifier = Modifier.clickable { })
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        repeat(4) {
                            Column(modifier = Modifier.weight(1f).background(Color(0x14191A2C), RoundedCornerShape(18.dp)).border(1.dp, Color(0x28FFFFFF), RoundedCornerShape(18.dp)).padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = listOf("2.4K", "1.1K", "128", "92%")[it], color = DbText, fontWeight = FontWeight.Bold)
                                Text(text = listOf("Profile Views", "Project Downloads", "Reviews Received", "Positive Feedback")[it], color = DbMuted, fontSize = 12.sp)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "My Projects", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.weight(1f))
                        Text(text = "View All", color = DbPurple2, modifier = Modifier.clickable { onOpenProjects() })
                    }
                    listOf("MediConnect", "EcoTracker", "StudyBuddy").forEachIndexed { index, title ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp)
                                .clickable { onOpenProjects() },
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            GlyphBadge(title.take(1), if (index == 0) Color(0xFFB76BFF) else if (index == 1) Color(0xFF73D77B) else Color(0xFF5A7CFF), size = 58.dp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = title, color = DbText, fontWeight = FontWeight.SemiBold)
                                Text(text = listOf("Healthcare", "Environment", "Education")[index], color = DbPurple2)
                            }
                            Text(text = listOf("★ 4.6", "★ 4.4", "★ 4.2")[index], color = DbText)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            BottomNavBar(
                active = 4,
                onHome = onOpenHome,
                onProjects = onOpenProjects,
                onCreate = onOpenCreate,
                onMessages = onOpenMessages,
                onProfile = { }
            )
        }
    }
}

@Composable
private fun StatColumn(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, color = DbText, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = label, color = DbMuted)
    }
}
