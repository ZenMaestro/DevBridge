package com.devbridge.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.delay
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateListOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import android.net.Uri
import coil.compose.AsyncImage
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.layout.Box

import com.devbridge.app.ui.components.DbPurple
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
import com.devbridge.app.ui.components.GradientButton
import com.devbridge.app.ui.components.TechChip
 
import com.devbridge.app.ui.components.GlyphBadge
import com.devbridge.app.ui.components.PillChip
import com.devbridge.app.ui.components.ScreenBackground

@Composable
fun UploadScreen(onBack: () -> Unit, onDone: () -> Unit) {
    var currentStep by remember { mutableStateOf(1) }
    val selectedTech = remember { mutableStateListOf<String>() }
    val imageUris = remember { mutableStateListOf<Uri>() }
    // helper suspend functions for file size and compression
    suspend fun getFileSize(context: android.content.Context, uri: Uri): Long {
        var size: Long = 0
        try {
            context.contentResolver.query(uri, arrayOf(android.provider.OpenableColumns.SIZE), null, null, null)?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val idx = cursor.getColumnIndex(android.provider.OpenableColumns.SIZE)
                    if (idx >= 0) size = cursor.getLong(idx)
                }
            }
        } catch (_: Exception) {
        }
        return size
    }

    suspend fun compressUriToCache(context: android.content.Context, uri: Uri): java.io.File? {
        return try {
            val resolver = context.contentResolver
            val source = if (android.os.Build.VERSION.SDK_INT >= 28) {
                val src = android.graphics.ImageDecoder.createSource(resolver, uri)
                android.graphics.ImageDecoder.decodeBitmap(src)
            } else {
                val `is` = resolver.openInputStream(uri)
                android.graphics.BitmapFactory.decodeStream(`is`).also { `is`?.close() }
            }
            val maxDim = 1280
            val scaled = if (source.width > maxDim || source.height > maxDim) {
                val ratio = source.width.toFloat() / source.height.toFloat()
                val newW: Int
                val newH: Int
                if (source.width > source.height) {
                    newW = maxDim
                    newH = (maxDim / ratio).toInt()
                } else {
                    newH = maxDim
                    newW = (maxDim * ratio).toInt()
                }
                android.graphics.Bitmap.createScaledBitmap(source, newW, newH, true)
            } else source
            val outFile = java.io.File(context.cacheDir, "img_${System.currentTimeMillis()}.jpg")
            java.io.FileOutputStream(outFile).use { fos ->
                scaled.compress(android.graphics.Bitmap.CompressFormat.JPEG, 80, fos)
            }
            outFile
        } catch (e: Exception) {
            null
        }
    }
    val context = androidx.compose.ui.platform.LocalContext.current
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.OpenMultipleDocuments()) { uris: List<Uri> ->
        if (uris != null) {
            // process selection: validate sizes and compress
            val scope = kotlinx.coroutines.CoroutineScope(Dispatchers.IO)
            scope.launch {
                val processed = mutableListOf<Uri>()
                for (u in uris.take(5)) {
                    val size = getFileSize(context, u)
                    if (size > 10L * 1024L * 1024L) {
                        // compress large image
                        val compressed = compressUriToCache(context, u)
                        if (compressed != null) processed.add(android.net.Uri.fromFile(compressed))
                    } else {
                        processed.add(u)
                    }
                }
                withContext(Dispatchers.Main) {
                    imageUris.clear()
                    imageUris.addAll(processed)
                }
            }
        }
    }

    // helper functions moved above
    ScreenBackground {
        Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "←", color = DbText, fontSize = 28.sp, modifier = Modifier.clickable { onBack() })
                Column(modifier = Modifier.padding(start = 14.dp)) {
                    Text(text = "Upload Project", color = DbText, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Share your idea and get feedback", color = DbMuted)
                }
                Spacer(modifier = Modifier.weight(1f))
                GlyphBadge("💡", DbSurface, size = 52.dp, glyphColor = DbPurple2)
            }

            Spacer(modifier = Modifier.height(16.dp))
            // Stepper
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf("Details", "Media", "Publish").forEachIndexed { idx, label ->
                    val step = idx + 1
                    Box(modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (step == currentStep) DbPurple else Color.Transparent)
                        .border(1.dp, if (step == currentStep) DbPurple2 else DbStroke, RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "${step}", color = if (step == currentStep) Color.White else DbText, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = label, color = if (step == currentStep) Color.White else DbMuted)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))
            val coroutineScope = rememberCoroutineScope()
            Crossfade(targetState = currentStep, animationSpec = tween(220)) { step ->
                when (step) {
                    1 -> {
                        // Details step: title, category, description, tech chips
                        Column {
                            Text(text = "Project Title *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Enter project title") })
                            Spacer(modifier = Modifier.height(16.dp))

                            Text(text = "Category *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Select category") })
                            Spacer(modifier = Modifier.height(16.dp))

                            Text(text = "Description *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(10.dp))
                            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), minLines = 4, placeholder = { Text("Describe your project, its features, and what problem it solves...") })
                            Spacer(modifier = Modifier.height(16.dp))

                            Text(text = "Technologies Used", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("Kotlin", "Firebase", "Compose", "Retrofit", "Coil").forEach { tech ->
                                    val selected = selectedTech.contains(tech)
                                    TechChip(text = tech, selected = selected, onClick = {
                                        if (selected) selectedTech.remove(tech) else selectedTech.add(tech)
                                    })
                                }
                            }
                        }
                    }
                    2 -> {
                        // Media step: upload area + thumbnails
                        Column {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(Color(0x12121A31), RoundedCornerShape(26.dp))
                                    .border(1.dp, Color(0x66A55BFF), RoundedCornerShape(26.dp))
                                    .clickable { picker.launch(arrayOf("image/*")) }
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                GlyphBadge("☁", Color(0x22224D9C), size = 74.dp, glyphColor = DbPurple2)
                                Spacer(modifier = Modifier.height(14.dp))
                                Text(text = "Upload Images", color = DbText, fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = "Tap to upload or drag & drop", color = DbMuted)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(text = "Max 5 images (PNG, JPG up to 10MB each)", color = DbPurple2)
                                Spacer(modifier = Modifier.height(12.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    imageUris.forEachIndexed { idx, uri ->
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            AsyncImage(model = uri, contentDescription = null, modifier = Modifier.size(64.dp), contentScale = ContentScale.Crop)
                                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                                Text(text = "←", modifier = Modifier.clickable {
                                                    if (idx > 0) {
                                                        val tmp = imageUris[idx - 1]
                                                        imageUris[idx - 1] = imageUris[idx]
                                                        imageUris[idx] = tmp
                                                    }
                                                })
                                                Text(text = "x", modifier = Modifier.clickable { imageUris.removeAt(idx) })
                                                Text(text = "→", modifier = Modifier.clickable {
                                                    if (idx < imageUris.size - 1) {
                                                        val tmp = imageUris[idx + 1]
                                                        imageUris[idx + 1] = imageUris[idx]
                                                        imageUris[idx] = tmp
                                                    }
                                                })
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    else -> {
                        // Publish step: summary
                        Column {
                            Text(text = "Ready to publish", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(text = "Title: (preview)", color = DbMuted)
                            Text(text = "Images: ${imageUris.size}", color = DbMuted)
                            Text(text = "Tech: ${selectedTech.joinToString()}", color = DbMuted)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Project Title *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Enter project title") })
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Category *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), placeholder = { Text("Select category") })
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Description *", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), minLines = 4, placeholder = { Text("Describe your project, its features, and what problem it solves...") })
            Spacer(modifier = Modifier.height(16.dp))

            Text(text = "Technologies Used", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Kotlin", "Firebase", "Compose", "Retrofit", "Coil").forEach { tech ->
                    val selected = selectedTech.contains(tech)
                    TechChip(text = tech, selected = selected, onClick = {
                        if (selected) selectedTech.remove(tech) else selectedTech.add(tech)
                    })
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Project Link (Optional)", color = DbText, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(value = "", onValueChange = {}, modifier = Modifier.fillMaxWidth(), placeholder = { Text("https://yourproject.com") })
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "Add demo link, GitHub repo, or any relevant link", color = DbMuted)

            Spacer(modifier = Modifier.height(20.dp))
            val buttonText = if (currentStep < 3) "Next" else "Publish"
            GradientButton(text = buttonText, modifier = Modifier.fillMaxWidth().height(60.dp), onClick = {
                if (currentStep < 3) currentStep += 1 else onDone()
            })
        }
    }
}
