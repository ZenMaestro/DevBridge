package com.devbridge.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BottomNavBar
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun CollaboratorsScreen(
    onBack: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                Column(modifier = Modifier.padding(start = 14.dp)) {
                    Text(text = "Collaborators", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Manage your project team and permissions", color = DbMuted)
                }
                Spacer(modifier = Modifier.weight(1f))
                GlyphBadge("👤+", Color(0x141B1033), size = 52.dp, glyphColor = DbPurple2, modifier = Modifier.clickable { })
            }

            Spacer(modifier = Modifier.height(18.dp))

            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        GlyphBadge("♥", Color.White, size = 74.dp, glyphColor = DbPurple)
                        Spacer(modifier = Modifier.padding(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = "MediConnect", color = DbText, fontSize = 26.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.padding(6.dp))
                                PillChip("Active")
                            }
                            Text(text = "Smart healthcare management app for patients and doctors.", color = DbText.copy(alpha = 0.84f))
                        }
                        PillChip("View Project", onClick = { })
                    }
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "Healthcare", color = DbMuted)
                        Text(text = "Created on 12 May 2024", color = DbMuted)
                        Text(text = "8 Members", color = DbMuted)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                PillChip("Collaborators", selected = true, onClick = { })
                PillChip("Pending Invites", onClick = { })
                PillChip("Roles & Permissions", onClick = { })
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "Team Members (8)", color = DbText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                OutlinedTextField(value = "", onValueChange = {}, placeholder = { Text("Search members...") }, modifier = Modifier.weight(1f).padding(start = 16.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(8.dp)) {
                    listOf(
                        "Ananya Sharma | Project Owner",
                        "Rohan Verma | Admin",
                        "Priya Mehta | Editor",
                        "Arjun Singh | Viewer",
                        "Sneha Reddy | Editor",
                        "Karan Patel | Viewer",
                        "Vivek Gupta | Viewer",
                        "Megha Iyer | Editor"
                    ).forEachIndexed { index, name ->
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            GlyphBadge(name.take(1), if (index % 2 == 0) Color(0xFFB76BFF) else Color(0xFF6BA9FF), size = 48.dp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = name.split(" |")[0], color = DbText, fontWeight = FontWeight.SemiBold)
                                Text(text = name.split("|").getOrNull(1)?.trim().orEmpty(), color = DbMuted)
                            }
                            PillChip(name.split("|").getOrNull(1)?.trim().orEmpty(), onClick = { })
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(24.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Invite New Collaborator", color = DbText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "Send an invitation link to add people to this project.", color = DbMuted)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        OutlinedTextField(value = "https://devbridge.app/invite/mediConnect/abc123", onValueChange = {}, modifier = Modifier.weight(1f), leadingIcon = { Text(text = "🔗") })
                        Spacer(modifier = Modifier.width(10.dp))
                        PillChip("Copy Link", selected = true, onClick = { })
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    PillChip("Invite via Email", selected = true, onClick = { })
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            BottomNavBar(
                active = 1,
                onHome = onOpenHome,
                onProjects = onOpenProjects,
                onCreate = onOpenCreate,
                onMessages = onOpenMessages,
                onProfile = onOpenProfile
            )
        }
    }
}