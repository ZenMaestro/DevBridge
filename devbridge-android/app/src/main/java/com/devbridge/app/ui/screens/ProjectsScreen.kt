package com.devbridge.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.ui.draw.scale
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BottomNavBar
import com.devbridge.app.ui.components.DbBlue
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.AvatarImage
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground
import com.devbridge.app.ui.components.BottomNavBarHeight
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.devbridge.app.network.NetworkModule
import com.devbridge.app.network.ProjectDto

@Composable
fun ProjectsScreen(
    onOpenDetails: (Project) -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenHome: () -> Unit,
    onOpenCreate: () -> Unit = {}
) {
    var selectedStatus by remember { mutableStateOf("All") }
    var selectedCategory by remember { mutableStateOf("Healthcare") }
    var showFilterDialog by remember { mutableStateOf(false) }
    var messageTarget by remember { mutableStateOf<Project?>(null) }
    var isReady by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(100)
        isReady = true
    }

    var projectsData by remember { mutableStateOf<List<Project>>(emptyList()) }
    LaunchedEffect(Unit) {
        // try fetch from backend, fallback to sample data
        try {
            val dtoList = withContext(Dispatchers.IO) { NetworkModule.apiService.getProjects(1, 20) }
            projectsData = dtoList.map { dto ->
                Project(
                    id = dto.id,
                    title = dto.title,
                    subtitle = dto.subtitle,
                    imageUrl = dto.imageUrl,
                    teamSize = dto.teamSize ?: 0,
                    funding = dto.funding ?: "",
                    downloads = dto.downloads ?: ""
                )
            }
        } catch (e: Exception) {
            // fallback sample
            projectsData = listOf(
                Project(1, "MediConnect", "Smart healthcare management", imageUrl = null, teamSize = 24, funding = "Seed", downloads = "1.2K"),
                Project(2, "StudyBuddy", "AI-powered study companion", imageUrl = null, teamSize = 8, funding = "Pre-Seed", downloads = "820"),
                Project(3, "EcoTracker", "Sustainable living assistant", imageUrl = null, teamSize = 5, funding = "Bootstrapped", downloads = "4.1K"),
                Project(4, "QuickCart", "Hyperlocal grocery delivery", imageUrl = null, teamSize = 12, funding = "Series A", downloads = "32K")
            )
        }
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
                        text = "Projects",
                        color = DbText,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 14.dp)
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "⛃", color = DbText, fontSize = 24.sp, modifier = Modifier.clickable { showFilterDialog = true })
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .background(Color(0x16171C32), RoundedCornerShape(18.dp))
                        .border(1.dp, Color(0x2FFFFFFF), RoundedCornerShape(18.dp))
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "🔍", color = DbMuted, fontSize = 16.sp)
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "Search projects and teams...", color = DbMuted, fontSize = 14.sp)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "⚙", color = DbPurple2, fontSize = 16.sp, modifier = Modifier.clickable { showFilterDialog = true })
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    listOf("All", "Active", "Trending", "New").forEach { status ->
                        PillChip(status, selected = status == selectedStatus, onClick = { selectedStatus = status })
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    listOf("Healthcare", "AI", "Education", "Finance", "Design", "IoT").forEach { label ->
                        PillChip(label, selected = label == selectedCategory, onClick = { selectedCategory = label })
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
                projectsData.forEachIndexed { index, project ->
                    AnimatedVisibility(
                        visible = isReady,
                        enter = fadeIn(animationSpec = tween(delayMillis = 120 + index * 80)) +
                            slideInVertically(
                                initialOffsetY = { it / 4 },
                                animationSpec = tween(delayMillis = 120 + index * 80)
                            )
                    ) {
                        Column {
                            ProjectCard(
                                project = project,
                                onClick = { onOpenDetails(project) },
                                onMessageTeam = { messageTarget = project }
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                BottomNavBar(
                    active = 1,
                    onHome = onOpenHome,
                    onProjects = { },
                    onCreate = onOpenCreate,
                    onMessages = onOpenMessages,
                    onProfile = onOpenProfile
                )
            }
        }

        if (showFilterDialog) {
            AlertDialog(
                onDismissRequest = { showFilterDialog = false },
                title = { Text(text = "Project Filters", color = DbText) },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(text = "Status: $selectedStatus", color = DbMuted)
                        Text(text = "Category: $selectedCategory", color = DbMuted)
                        Text(text = "Sort: Recently Updated", color = DbMuted)
                    }
                },
                confirmButton = {
                    TextButton(onClick = { showFilterDialog = false }) {
                        Text(text = "Apply", color = DbPurple2)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showFilterDialog = false }) {
                        Text(text = "Close", color = DbMuted)
                    }
                },
                containerColor = DbSurface
            )
        }

        messageTarget?.let { project ->
            AlertDialog(
                onDismissRequest = { messageTarget = null },
                title = { Text(text = "Message ${project.title}", color = DbText) },
                text = { Text(text = "Start a new thread with the ${project.title} team.", color = DbMuted) },
                confirmButton = {
                    TextButton(onClick = {
                        messageTarget = null
                        onOpenMessages()
                    }) {
                        Text(text = "Open Thread", color = DbPurple2)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { messageTarget = null }) {
                        Text(text = "Cancel", color = DbMuted)
                    }
                },
                containerColor = DbSurface
            )
        }
    }
}

@Composable
private fun ProjectCard(project: Project, onClick: () -> Unit, onMessageTeam: () -> Unit) {
    val scope = rememberCoroutineScope()
    var tapped by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (tapped) 0.985f else 1f, animationSpec = tween(140))

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(scale)
            .clickable {
                scope.launch {
                    tapped = true
                    delay(140)
                    tapped = false
                    onClick()
                }
            },
        colors = CardDefaults.cardColors(containerColor = DbSurface),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // show project logo/avatar if available, otherwise initial badge
                    AvatarImage(imageUrl = project.imageUrl, initials = project.title.take(2), size = 58.dp)
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = project.title, color = DbText, fontWeight = FontWeight.SemiBold)
                        Text(text = project.subtitle, color = DbMuted)
                    }
                    // condensed stats: team size, funding, downloads
                    Column(horizontalAlignment = Alignment.End) {
                        Text(text = "★ 4.6", color = DbText)
                        Text(text = "${project.teamSize} • ${project.funding} • ${project.downloads}", color = DbMuted, fontSize = 12.sp)
                    }
                }
                // Featured banner for highlighted projects (example: id==1)
                if (project.id == 1) {
                    Box(modifier = Modifier.align(Alignment.TopEnd).background(DbPurple2, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Text(text = "FEATURED", color = Color.White, fontSize = 11.sp)
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            // Condensed metadata line
            Text(text = "${project.teamSize} collaborators • Updated 2d ago", color = DbMuted)
            Spacer(modifier = Modifier.height(12.dp))
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                PillChip("View Details", selected = true, onClick = onClick)
                PillChip("Message Team", onClick = onMessageTeam)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // show up to two tech glyphs to reduce clutter
                listOf("Kotlin", "Firebase", "Compose").take(2).forEach { tech ->
                    GlyphBadge(tech.take(1), Color(0x221A1D30), size = 28.dp, glyphColor = DbText)
                }
            }
        }
    }
}
