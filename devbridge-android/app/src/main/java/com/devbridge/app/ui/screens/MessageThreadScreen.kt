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
fun MessageThreadScreen(title: String, onBack: () -> Unit) {
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                Text(
                    text = if (title.isBlank()) "New Message" else title,
                    color = DbText,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 14.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
                PillChip("Pinned", selected = true, onClick = { })
            }

            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                PillChip("Files", onClick = { })
                PillChip("Updates", onClick = { })
                PillChip("Mentions", onClick = { })
            }

            Spacer(modifier = Modifier.height(14.dp))
            listOf(
                "Team" to "Shared the final UI kit and icon set.",
                "You" to "Got it. I will review today.",
                "Team" to "Great! Also added API docs in /docs."
            ).forEach { (sender, message) ->
                MessageBubble(sender = sender, message = message)
                Spacer(modifier = Modifier.height(10.dp))
            }

            Spacer(modifier = Modifier.weight(1f))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DbSurface, RoundedCornerShape(18.dp))
                    .border(1.dp, DbStroke, RoundedCornerShape(18.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Type a reply...", color = DbMuted)
                Spacer(modifier = Modifier.weight(1f))
                Text(text = "Send", color = DbPurple2, fontWeight = FontWeight.SemiBold, modifier = Modifier.clickable { })
            }
        }
    }
}

@Composable
private fun MessageBubble(sender: String, message: String) {
    val isSelf = sender == "You"
    val bubbleColor = if (isSelf) Color(0xFF24174F) else DbSurface
    Card(
        colors = CardDefaults.cardColors(containerColor = bubbleColor),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(text = sender, color = DbPurple2, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(text = message, color = DbText)
        }
    }
}
