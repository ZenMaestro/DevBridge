package com.devbridge.app.ui.screens

import android.content.Intent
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BottomNavBar
import com.devbridge.app.ui.components.DbBg
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun DetailsScreen(
    onBack: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
    val context = LocalContext.current
    var isBookmarked by remember { mutableStateOf(false) }
    var activeDialog by remember { mutableStateOf<String?>(null) }
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                Text(text = "Project Details", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 14.dp))
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = if (isBookmarked) "📌" else "🔖",
                    color = DbText,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        isBookmarked = !isBookmarked
                        activeDialog = if (isBookmarked) "bookmark_on" else "bookmark_off"
                    }
                )
                Spacer(modifier = Modifier.width(18.dp))
                Text(
                    text = "↗",
                    color = DbText,
                    fontSize = 22.sp,
                    modifier = Modifier.clickable {
                        val shareIntent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_SUBJECT, "MediConnect")
                            putExtra(Intent.EXTRA_TEXT, "Check out MediConnect on DevBridge!")
                        }
                        runCatching {
                            context.startActivity(Intent.createChooser(shareIntent, "Share project"))
                        }
                        activeDialog = "share"
                    }
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                GlyphBadge("♥", Color(0x261B0D53), size = 88.dp, glyphColor = DbPurple2)
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "MediConnect", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Smart healthcare management\nsystem", color = DbText.copy(alpha = 0.82f), fontSize = 18.sp, lineHeight = 24.sp)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PillChip("Healthcare")
                        PillChip("Flutter")
                        PillChip("Firebase")
                        PillChip("+2")
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Row(verticalAlignment = Alignment.CenterVertically) { Text(text = "★", color = Color(0xFFFFC94D)); Text(text = " 4.6", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.Bold) }
                    Text(text = "(128 reviews)", color = DbMuted)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Card(modifier = Modifier.weight(1f).height(290.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF24174F)), shape = RoundedCornerShape(22.dp)) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(text = "Your Health,\nOur Priority", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Manage appointments, consult doctors, and maintain your health records in one place.", color = DbText.copy(alpha = 0.88f))
                        Spacer(modifier = Modifier.height(18.dp))
                        Box(modifier = Modifier.fillMaxWidth().weight(1f).background(Brush.linearGradient(listOf(Color(0xFF351B85), Color(0xFF0A0B16))), RoundedCornerShape(18.dp)))
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(modifier = Modifier.fillMaxWidth().height(140.dp).background(Color(0xFFEFF3FF), RoundedCornerShape(20.dp)))
                    Box(modifier = Modifier.fillMaxWidth().height(140.dp).background(Color(0xFFEFF3FF), RoundedCornerShape(20.dp)))
                }
            }

            Row(horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                Text(text = "●", color = DbPurple2)
                Spacer(modifier = Modifier.size(6.dp))
                Text(text = "●", color = Color(0x45FFFFFF))
                Spacer(modifier = Modifier.size(6.dp))
                Text(text = "●", color = Color(0x45FFFFFF))
                Spacer(modifier = Modifier.size(6.dp))
                Text(text = "●", color = Color(0x45FFFFFF))
            }

            Text(text = "About Project", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = "MediConnect is a smart healthcare management system that helps users consult doctors online, book appointments, and manage health records securely.", color = DbText.copy(alpha = 0.88f), lineHeight = 26.sp)
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Read more ⌄", color = DbPurple2, modifier = Modifier.clickable { activeDialog = "read_more" })

            Spacer(modifier = Modifier.height(14.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(22.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    listOf("Project by\nAnanya Sharma\n@ananya.dev", "Updated\nMay 18, 2024\n", "Project Type\nMobile App\n", "Platform\nAndroid, iOS\n", "License\nMIT License\n", "Language\nDart\n").forEach { text ->
                        Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) { Text(text = text, color = DbText) }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(text = "Technologies Used", color = DbText, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Flutter", "Dart", "Firebase", "Cloud Firestore", "Provider", "+3").forEach { PillChip(it) }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(22.dp)) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    listOf("4.6\n128 Reviews", "32\nComments", "247\nViews", "98\nDownloads").forEach { text ->
                        Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) { Text(text = text, color = DbText, fontWeight = FontWeight.SemiBold) }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                GradientAction(text = "Like (56)", modifier = Modifier.weight(1f), onClick = { activeDialog = "like" })
                OutlinedAction(text = "Comment (32)", modifier = Modifier.weight(1f), onClick = { activeDialog = "comment" })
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

        activeDialog?.let { dialogKey ->
            val (title, message) = when (dialogKey) {
                "bookmark_on" -> "Saved" to "MediConnect is now in your bookmarks."
                "bookmark_off" -> "Removed" to "Bookmark removed from your library."
                "share" -> "Share" to "Choose where to share MediConnect."
                "read_more" -> "About MediConnect" to "This project helps patients book appointments, consult doctors, and manage health records securely."
                "like" -> "Thanks!" to "You liked this project and boosted its visibility."
                "comment" -> "Comment" to "Open the discussion thread to leave feedback."
                else -> "Info" to ""
            }
            AlertDialog(
                onDismissRequest = { activeDialog = null },
                title = { Text(text = title, color = DbText) },
                text = { Text(text = message, color = DbMuted) },
                confirmButton = {
                    TextButton(onClick = { activeDialog = null }) {
                        Text(text = "OK", color = DbPurple2)
                    }
                },
                containerColor = DbSurface
            )
        }
    }
}

@Composable
private fun GradientAction(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(58.dp)
            .background(Brush.horizontalGradient(listOf(DbPurple, DbPurple2)), RoundedCornerShape(16.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = Color.White, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
private fun OutlinedAction(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(58.dp)
            .background(Color.Transparent, RoundedCornerShape(16.dp))
            .border(1.dp, DbPurple2, RoundedCornerShape(16.dp))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = DbPurple2, fontWeight = FontWeight.SemiBold)
    }
}
