package com.devbridge.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import kotlinx.coroutines.delay

@Composable
fun NotificationsScreen(
    onBack: () -> Unit,
    onOpenNotificationDetail: (String) -> Unit,
    onOpenHome: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
    var selectedTab by remember { mutableStateOf("All 12") }
    var showSettings by remember { mutableStateOf(false) }
    var isReady by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(90)
        isReady = true
    }
    BackHandler {
        onOpenHome()
    }
    ScreenBackground {
        AnimatedVisibility(
            visible = isReady,
            enter = fadeIn(animationSpec = tween(500)) + slideInVertically(
                initialOffsetY = { it / 10 },
                animationSpec = tween(500)
            )
        ) {
            Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                    Text(text = "Notifications", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 14.dp))
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "⚙", color = DbText, fontSize = 24.sp, modifier = Modifier.clickable { showSettings = true })
                }

                Spacer(modifier = Modifier.height(18.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    listOf("All 12", "Unread 8", "Mentions 3", "Invites 1").forEach { tab ->
                        PillChip(tab, selected = tab == selectedTab, onClick = { selectedTab = tab })
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                Text(text = "Today", color = DbMuted, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(10.dp))

                listOf(
                    Triple("👤+", "Priya Mehta invited you to collaborate on MediConnect.", "2m ago"),
                    Triple("✓", "Your project EcoTracker has been approved.", "15m ago"),
                    Triple("💬", "Arjun Singh commented on your project StudyBuddy.", "1h ago"),
                    Triple("★", "You received a 5 star review on MediConnect.", "2h ago")
                ).forEachIndexed { index, item ->
                    AnimatedVisibility(
                        visible = isReady,
                        enter = fadeIn(animationSpec = tween(delayMillis = 120 + index * 70)) +
                            slideInVertically(
                                initialOffsetY = { it / 4 },
                                animationSpec = tween(delayMillis = 120 + index * 70)
                            )
                    ) {
                        Column {
                            NotificationItem(
                                icon = item.first,
                                title = item.second,
                                time = item.third,
                                accent = listOf(Color(0xFF8E44FF), Color(0xFF43D17B), Color(0xFFF4B633), Color(0xFF8E44FF))[index],
                                onClick = { onOpenNotificationDetail(item.second) }
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Yesterday", color = DbMuted, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(10.dp))
                listOf(
                    Triple("👥", "Sneha Reddy and 3 others joined your project MediConnect.", "Yesterday"),
                    Triple("☁", "Your project HealthHub has been uploaded successfully.", "Yesterday"),
                    Triple("@", "Rohan Verma mentioned you in a comment.", "Yesterday"),
                    Triple("🔔", "Your subscription is expiring in 5 days.", "Yesterday")
                ).forEachIndexed { index, item ->
                    AnimatedVisibility(
                        visible = isReady,
                        enter = fadeIn(animationSpec = tween(delayMillis = 180 + index * 70)) +
                            slideInVertically(
                                initialOffsetY = { it / 4 },
                                animationSpec = tween(delayMillis = 180 + index * 70)
                            )
                    ) {
                        Column {
                            NotificationItem(
                                icon = item.first,
                                title = item.second,
                                time = item.third,
                                accent = listOf(Color(0xFF6BA9FF), Color(0xFFFF5DB1), Color(0xFF42D6E3), Color(0xFF4C78FF))[index],
                                onClick = { onOpenNotificationDetail(item.second) }
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(text = "Earlier", color = DbMuted, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(10.dp))
                AnimatedVisibility(
                    visible = isReady,
                    enter = fadeIn(animationSpec = tween(delayMillis = 260)) +
                        slideInVertically(
                            initialOffsetY = { it / 4 },
                            animationSpec = tween(delayMillis = 260)
                        )
                ) {
                    NotificationItem(
                        icon = "🎁",
                        title = "Congrats! You unlocked the Top Creator badge.",
                        time = "2d ago",
                        accent = Color(0xFF8E44FF),
                        onClick = { onOpenNotificationDetail("You unlocked the Top Creator badge.") }
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                BottomNavBar(
                    active = 3,
                    onHome = onOpenHome,
                    onProjects = onOpenProjects,
                    onCreate = onOpenCreate,
                    onMessages = onOpenMessages,
                    onProfile = onOpenProfile
                )
            }
        }

        if (showSettings) {
            AlertDialog(
                onDismissRequest = { showSettings = false },
                title = { Text(text = "Notification Settings", color = DbText) },
                text = { Text(text = "Manage alerts for mentions, invites, and project updates.", color = DbMuted) },
                confirmButton = {
                    TextButton(onClick = { showSettings = false }) {
                        Text(text = "Open Settings", color = DbPurple2)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showSettings = false }) {
                        Text(text = "Close", color = DbMuted)
                    }
                },
                containerColor = DbSurface
            )
        }

    }
}

@Composable
private fun NotificationItem(icon: String, title: String, time: String, accent: Color, onClick: () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(20.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
                .clickable { onClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            GlyphBadge(icon, accent.copy(alpha = 0.85f), size = 60.dp, glyphColor = Color.White)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = DbText, lineHeight = 24.sp)
                Text(text = "Tap to view", color = DbMuted)
            }
            Text(text = time, color = DbMuted)
        }
    }
}