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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devbridge.app.ui.components.DbMuted
import com.devbridge.app.ui.components.DbPurple2
import com.devbridge.app.ui.components.DbStroke
import com.devbridge.app.ui.components.DbSurface
import com.devbridge.app.ui.components.DbText
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun NotificationDetailScreen(title: String, onBack: () -> Unit, onOpenProject: () -> Unit) {
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                Text(
                    text = "Notification",
                    color = DbText,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 14.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(text = "⋯", color = DbText, fontSize = 22.sp, modifier = Modifier.clickable { })
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = if (title.isBlank()) "Project update" else title, color = DbText, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Tap into the latest activity and updates from your network.", color = DbMuted)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PillChip("Important", selected = true, onClick = { })
                        PillChip("Project", onClick = { })
                        PillChip("Today", onClick = { })
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Card(colors = CardDefaults.cardColors(containerColor = DbSurface), shape = RoundedCornerShape(22.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Next steps", color = DbText, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Review the linked project activity and respond if needed.", color = DbMuted)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        PillChip("View Project", selected = true, onClick = onOpenProject)
                        PillChip("Dismiss", onClick = onBack)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0x16171C32), RoundedCornerShape(18.dp))
                    .border(1.dp, DbStroke, RoundedCornerShape(18.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Add a quick reply...", color = DbMuted)
                Spacer(modifier = Modifier.weight(1f))
                Text(text = "Send", color = DbPurple2, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { })
            }
        }
    }
}
