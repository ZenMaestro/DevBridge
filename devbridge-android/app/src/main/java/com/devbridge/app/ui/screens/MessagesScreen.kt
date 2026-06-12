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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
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
import com.devbridge.app.ui.components.AvatarImage
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground
import com.devbridge.app.ui.components.BottomNavBarHeight
import kotlinx.coroutines.delay

@Composable
fun MessagesScreen(
    onOpenThread: (String) -> Unit,
    onOpenProjects: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(18.dp)
                    .padding(bottom = BottomNavBarHeight + 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onOpenHome() })
                    Text(
                        text = "Messages",
                        color = DbText,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 14.dp)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "✚", color = DbText, fontSize = 24.sp, modifier = Modifier.clickable { onOpenThread("New Message") })
                }

                Spacer(modifier = Modifier.height(16.dp))
                var selectedTab by remember { mutableStateOf("All") }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    listOf("All", "Unread", "Teams", "Sponsors").forEach { tab ->
                        PillChip(tab, selected = tab == selectedTab, onClick = { selectedTab = tab })
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                data class MessageItem(val title: String, val message: String, val time: String, val avatarUrl: String? = null, val unread: Boolean = false)

                listOf(
                    MessageItem("MediConnect Team", "New designs are ready for review.", "2m", avatarUrl = "https://i.pravatar.cc/150?img=25", unread = true),
                    MessageItem("Ananya Sharma", "Let's sync on the launch checklist.", "12m", avatarUrl = "https://i.pravatar.cc/150?img=47", unread = true),
                    MessageItem("EcoTracker", "Docs uploaded to the project hub.", "1h", avatarUrl = "https://i.pravatar.cc/150?img=52", unread = false),
                    MessageItem("DevBridge Support", "Your sponsor request was approved.", "3h", avatarUrl = "https://i.pravatar.cc/150?img=12", unread = false),
                    MessageItem("Rohan Verma", "Can you review the analytics panel?", "Yesterday", avatarUrl = "https://i.pravatar.cc/150?img=7", unread = false)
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
                            MessageCard(
                                title = item.title,
                                message = item.message,
                                time = item.time,
                                avatarUrl = item.avatarUrl,
                                unread = item.unread,
                                accent = listOf(Color(0xFF8E44FF), Color(0xFF6BA9FF), Color(0xFF43D17B), Color(0xFFFF5DB1), Color(0xFFF4B633))[index],
                                onClick = { onOpenThread(item.title) }
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                BottomNavBar(
                    active = 3,
                    onHome = onOpenHome,
                    onProjects = onOpenProjects,
                    onCreate = onOpenCreate,
                    onMessages = { },
                    onProfile = onOpenProfile
                )
            }
        }
    }
}

@Composable
private fun MessageCard(title: String, message: String, time: String, avatarUrl: String?, unread: Boolean, accent: Color, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = DbSurface),
        shape = RoundedCornerShape(22.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            AvatarImage(imageUrl = avatarUrl, initials = title.take(2), size = 54.dp, background = accent.copy(alpha = 0.18f))
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, color = DbText, fontWeight = FontWeight.SemiBold)
                Text(text = message, color = DbMuted)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(text = time, color = DbMuted, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(6.dp))
                if (unread) {
                    Box(modifier = Modifier.size(10.dp).background(DbPurple2, shape = androidx.compose.foundation.shape.CircleShape)) {}
                }
            }
        }
    }
}
