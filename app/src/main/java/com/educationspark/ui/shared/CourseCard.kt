
package com.educationspark.ui.shared

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CourseCard(
    title: String,
    description: String,
    priceLabel: String,
    onEnroll: () -> Unit,
    thumbnailEmoji: String = "\uD83D\uDCDA", // 📚 default
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier) {
        Column {
            // Thumbnail area (simulated image)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(
                        Brush.linearGradient(
                            listOf(Color(0xFFE8F0FF), Color(0xFFD7E3FF))
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(thumbnailEmoji, fontSize = 28.sp)
            }

            Column(Modifier.padding(12.dp)) {
                Text(title, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(description, style = MaterialTheme.typography.bodySmall, maxLines = 2)
                Spacer(Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    AssistChip(onClick = {}, label = { Text(priceLabel) })
                    Button(onClick = onEnroll) { Text("Enroll Now") }
                }
            }
        }
    }
}
