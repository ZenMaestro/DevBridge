package com.devbridge.app.ui.screens

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.BottomNavBar
import com.devbridge.app.ui.components.BottomNavBarHeight
import com.devbridge.app.ui.components.BrandLogo
import com.devbridge.app.ui.components.DbBlue
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPink
import com.devbridge.app.ui.components.DbPurple
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.GradientButton
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground
import com.devbridge.app.ui.components.SectionTitle
import kotlinx.coroutines.delay

data class Project(
    val id: Int,
    val title: String,
    val subtitle: String,
    val imageRes: Int? = null,
    val imageUrl: String? = null,
    val teamSize: Int = 0,
    val funding: String = "",
    val downloads: String = ""
)

@Composable
fun HomeScreen(
    onOpenDetails: (Project) -> Unit,
    onUpload: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenMessages: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenNotifications: () -> Unit
) {
    val navPadding = WindowInsets.navigationBars.asPaddingValues()
    val context = LocalContext.current
    var isReady by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(80)
        isReady = true
    }

    BackHandler { (context as? Activity)?.finish() }

    ScreenBackground {
        Box(modifier = Modifier.fillMaxSize()) {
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
                        .padding(bottom = BottomNavBarHeight + navPadding.calculateBottomPadding() + 12.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "☰", color = DbText, fontSize = 26.sp, modifier = Modifier.clickable { onOpenProjects() })
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            BrandLogo(size = 28.dp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "Dev", color = DbPurple2, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Bridge", color = DbText, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        }
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(Color(0x1FFFFFFF), RoundedCornerShape(14.dp))
                                .clickable { onOpenNotifications() },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "🔔", fontSize = 18.sp)
                        }
                    }

                    SearchBar(onOpenFilters = { })
                    Spacer(modifier = Modifier.height(18.dp))
                    HeroCard(onUpload = onUpload)
                    Spacer(modifier = Modifier.height(18.dp))

                    QuickStatsRow(projects = "1,250", developers = "800", sponsors = "75")
                    Spacer(modifier = Modifier.height(16.dp))

                    SectionTitle(title = "Trending Projects", action = "See All", onAction = onOpenProjects)
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp)
                    ) {
                        listOf(
                            Triple("AI Study Buddy", "AI / Machine Learning", "4.8"),
                            Triple("MediConnect", "Healthcare", "4.6"),
                            Triple("QuickCart", "E-Commerce", "4.5"),
                            Triple("TaskFlow", "Productivity", "4.7"),
                            Triple("EcoTracker", "Sustainability", "4.6")
                        ).forEachIndexed { index, item ->
                            TrendingCard(
                                index = index,
                                title = item.first,
                                tag = item.second,
                                rating = item.third,
                                onClick = { onOpenDetails(Project(index, item.first, item.second)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    SectionTitle(title = "Top Technologies", action = "See All")
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp)
                    ) {
                        listOf(
                            "Flutter" to DbBlue,
                            "Firebase" to Color(0xFFFFA41B),
                            "Kotlin" to DbPurple2,
                            "Jetpack\nCompose" to DbPurple,
                            "Python" to Color(0xFFFFD24C),
                            "Node.\njs" to Color(0xFF63D86A)
                        ).forEach { (label, color) ->
                            Column(
                                modifier = Modifier
                                    .padding(end = 12.dp)
                                    .size(width = 92.dp, height = 96.dp)
                                    .background(Color(0x141A1D30), RoundedCornerShape(22.dp))
                                    .border(1.dp, Color(0x2CFFFFFF), RoundedCornerShape(22.dp)),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(Color(0x1FFFFFFF), RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(text = label.take(1), color = color, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = label, color = DbText, fontSize = 12.sp, textAlign = TextAlign.Center)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))
                    SectionTitle(title = "Recommended for You", action = "See All", onAction = onOpenProjects)
                    Spacer(modifier = Modifier.height(10.dp))
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        colors = CardDefaults.cardColors(containerColor = DbSurface),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .background(Color(0xFF1C1532), RoundedCornerShape(18.dp)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "Task\nFlow", color = DbText, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "TaskFlow", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                                Text(text = "Collaborative task management for modern teams", color = DbText.copy(alpha = 0.82f))
                                Spacer(modifier = Modifier.height(10.dp))
                                PillChip("Productivity")
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(text = "★ 4.7", color = DbText, fontWeight = FontWeight.SemiBold)
                                Spacer(modifier = Modifier.height(20.dp))
                                Text(text = "👥 +24", color = DbText.copy(alpha = 0.82f))
                            }
                        }
                    }
                }
            }

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                BottomNavBar(
                    active = 0,
                    onHome = { },
                    onProjects = onOpenProjects,
                    onCreate = onUpload,
                    onMessages = onOpenMessages,
                    onProfile = onOpenProfile
                )
            }
        }
    }
}

@Composable
private fun QuickStatsRow(projects: String, developers: String, sponsors: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        listOf(
            Triple(projects, "Projects", DbPurple2),
            Triple(developers, "Developers", DbBlue),
            Triple(sponsors, "Sponsors", DbPink)
        ).forEach { (count, label, color) ->
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = DbSurface),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = count, color = color, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = label, color = DbMuted, fontSize = 12.sp)
                }
            }
        }
    }
}

@Composable
private fun SearchBar(onOpenFilters: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .height(54.dp)
            .background(Color(0x16171C32), RoundedCornerShape(18.dp))
            .border(1.dp, Color(0x2FFFFFFF), RoundedCornerShape(18.dp))
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = "🔍", color = DbMuted, fontSize = 16.sp)
        Spacer(modifier = Modifier.width(10.dp))
        Text(text = "Search projects, developers, technologies...", color = DbMuted, fontSize = 14.sp)
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(Color(0x141C1433), RoundedCornerShape(10.dp))
                .clickable { onOpenFilters() },
            contentAlignment = Alignment.Center
        ) {
            Text(text = "≡", color = DbPurple2, fontSize = 14.sp)
        }
    }
}

@Composable
private fun HeroCard(onUpload: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0x151A0F37)),
        shape = RoundedCornerShape(28.dp)
    ) {
        Box(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp)
                    .clip(RoundedCornerShape(22.dp))
            ) {
                Image(
                    painter = painterResource(id = com.devbridge.app.R.drawable.hero),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Brush.horizontalGradient(listOf(Color(0xD0140B2A), Color(0x70140B2A), Color.Transparent)))
                )
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(modifier = Modifier.border(1.dp, DbPurple2, RoundedCornerShape(999.dp)).padding(horizontal = 12.dp, vertical = 4.dp)) {
                        Text(text = "Turn Your Idea", color = DbPurple2, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row {
                        Text(text = "Into ", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Text(text = "Impact", color = DbPurple2, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Showcase your project, get\nfeedback and connect with\ncollaborators & sponsors.",
                        color = Color.White.copy(alpha = 0.88f),
                        lineHeight = 20.sp,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    GradientButton(
                        text = "☁  Upload Project",
                        modifier = Modifier
                            .fillMaxWidth(0.72f)
                            .height(44.dp)
                            .align(Alignment.CenterHorizontally),
                        onClick = onUpload
                    )
                }
            }
        }
    }
}

@Composable
private fun TrendingCard(index: Int, title: String, tag: String, rating: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(150.dp)
            .padding(end = 12.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = DbSurface),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .background(
                        Brush.verticalGradient(listOf(if (index == 1) Color(0xFF1F3D79) else Color(0xFF29104F), Color(0xFF0A0B16))),
                        RoundedCornerShape(12.dp)
                    )
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, color = DbText, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, maxLines = 1)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = tag, color = DbMuted, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "★ $rating", color = DbMuted, fontSize = 12.sp)
                PillChip("View", onClick = onClick)
            }
        }
    }
}
