package com.devbridge.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.shadow
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale

val DbBg = Color(0xFFF6F7FB)
val DbBg2 = Color(0xFFF0F2F6)
val DbSurface = Color(0xFFFFFFFF)
val DbStroke = Color(0x22000000)
val DbText = Color(0xFF111827)
val DbMuted = Color(0xFF6B7280)
val DbPurple = Color(0xFF7C3AED)
val DbPurple2 = Color(0xFF9D6BFF)
val DbBlue = Color(0xFF2563EB)
val DbGreen = Color(0xFF16A34A)
val DbYellow = Color(0xFFF59E0B)
val DbPink = Color(0xFFEC4899)
val DbTeal = Color(0xFF0891B2)

val BottomNavBarHeight = 86.dp

@Composable
fun ScreenBackground(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DbBg)
    ) {
        // Subtle decorative accents (very low opacity)
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 40.dp, end = 12.dp)
                .size(160.dp)
                .background(Color(0x0A7C3AED), RoundedCornerShape(999.dp))
        )
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .padding(start = 12.dp)
                .size(120.dp)
                .background(Color(0x087C3AED), RoundedCornerShape(999.dp))
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(WindowInsets.safeDrawing.asPaddingValues())
        ) {
            content()
        }
    }
}

@Composable
fun SectionTitle(title: String, action: String? = null, onAction: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(text = title, color = DbText, fontWeight = FontWeight.SemiBold)
        if (action != null) {
            Text(
                text = action,
                color = DbPurple,
                fontWeight = FontWeight.SemiBold,
                modifier = if (onAction != null) Modifier.clickable { onAction() } else Modifier
            )
        }
    }
}

@Composable
fun PillChip(text: String, selected: Boolean = false, onClick: (() -> Unit)? = null) {
    val background = if (selected) Brush.horizontalGradient(listOf(Color(0x4034), Color(0x8049))) else Brush.horizontalGradient(listOf(Color(0x1816223A), Color(0x1816223A)))
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (selected) Brush.horizontalGradient(listOf(Color(0x301A0D5E), Color(0x601A0D5E))) else Brush.horizontalGradient(listOf(Color(0x2216162B), Color(0x2216162B))))
            .border(1.dp, if (selected) DbPurple else DbStroke, RoundedCornerShape(999.dp))
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(horizontal = 14.dp, vertical = 8.dp)
    ) {
        Text(text = text, color = if (selected) DbPurple2 else DbText, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun GradientButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
        shape = RoundedCornerShape(18.dp),
        contentPadding = androidx.compose.foundation.layout.PaddingValues()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(listOf(DbPurple, DbPurple2)), RoundedCornerShape(18.dp))
                .padding(vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(text = text, color = Color.White, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun GlyphBadge(
    glyph: String,
    background: Color,
    size: Dp = 56.dp,
    glyphColor: Color = Color.White,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(16.dp))
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Text(text = glyph, color = glyphColor, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun AvatarImage(
    imageUrl: String?,
    initials: String,
    size: Dp = 56.dp,
    background: Color = Color(0x2224242A)
) {
    if (!imageUrl.isNullOrBlank()) {
        AsyncImage(
            model = imageUrl,
            contentDescription = "avatar",
            modifier = Modifier.size(size).clip(CircleShape),
            contentScale = ContentScale.Crop
        )
    } else {
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(background),
            contentAlignment = Alignment.Center
        ) {
            Text(text = initials.take(2).uppercase(), color = DbText, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TechChip(text: String, selected: Boolean = false, onClick: (() -> Unit)? = null) {
    val bgBrush = if (selected) Brush.horizontalGradient(listOf(DbPurple, DbPurple2)) else Brush.horizontalGradient(listOf(Color(0x2216162B), Color(0x2216162B)))
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bgBrush)
            .border(1.dp, if (selected) DbPurple2 else DbStroke, RoundedCornerShape(12.dp))
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier)
            .padding(horizontal = 10.dp, vertical = 8.dp)
    ) {
        Text(text = text, color = if (selected) Color.White else DbText, fontSize = 13.sp)
    }
}

@Composable
fun BottomNavBar(
    active: Int,
    onHome: () -> Unit,
    onProjects: () -> Unit,
    onCreate: () -> Unit,
    onMessages: () -> Unit,
    onProfile: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "navPulse")
    val centerPulse by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(animation = tween(1200)),
        label = "navCenterPulse"
    )
    val items = listOf(
        Triple("Home", Icons.Outlined.Home, onHome),
        Triple("Projects", Icons.Outlined.Folder, onProjects),
        Triple("", Icons.Outlined.Add, onCreate),
        Triple("Messages", Icons.Outlined.ChatBubbleOutline, onMessages),
        Triple("Profile", Icons.Outlined.PersonOutline, onProfile)
    )
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp)
            .shadow(12.dp, RoundedCornerShape(26.dp))
            .background(Color(0xF7FFFFFF), RoundedCornerShape(26.dp))
            .border(1.dp, Color(0x14000000), RoundedCornerShape(26.dp))
            .padding(horizontal = 8.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { index, item ->
                val isActive = active == index
                val iconScale by animateFloatAsState(
                    targetValue = if (isActive) 1.08f else 1f,
                    animationSpec = tween(220),
                    label = "navIconScale$index"
                )
                if (index == 2) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(RoundedCornerShape(999.dp))
                            .shadow(6.dp, RoundedCornerShape(999.dp))
                            .background(Brush.verticalGradient(listOf(DbPurple2, DbPurple)))
                            .scale(centerPulse)
                            .clickable { item.third() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(imageVector = item.second, contentDescription = "Create", tint = Color.White)
                    }
                } else {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .padding(vertical = 2.dp)
                            .clickable { item.third() }
                    ) {
                        Icon(
                            imageVector = item.second,
                            contentDescription = item.first,
                            tint = if (isActive) DbPurple2 else Color(0xFF8F92A6),
                            modifier = Modifier.scale(iconScale)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.first,
                            color = if (isActive) DbPurple2 else Color(0xFF8F92A6),
                            fontSize = 11.sp,
                            fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}
