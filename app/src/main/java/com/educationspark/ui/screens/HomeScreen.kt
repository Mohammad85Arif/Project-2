
package com.educationspark.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.educationspark.ui.shared.CourseCard
import com.educationspark.ui.shared.sampleCourses

@Composable
fun HomeScreen(onEnroll: (String) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        // Gradient hero
        Box(
            Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(Brush.linearGradient(listOf(Color(0xFFEEF4FF), Color(0xFFDDE7FF))))
                .padding(24.dp)
        ) {
            Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Bottom) {
                Text("Empower Your Future with Knowledge", style = MaterialTheme.typography.headlineMedium)
                Text("Learn Anytime, Anywhere", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(12.dp))
                Button(onClick = { onEnroll("home_cta") }) { Text("Browse Courses") }
            }
        }

        Row(Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            FeaturePill({ Icon(Icons.Default.School, null) }, "500+ Courses")
            FeaturePill({ Icon(Icons.Default.Verified, null) }, "Certification on Completion")
        }

        Text("Popular Courses", style = MaterialTheme.typography.titleLarge, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp))

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 180.dp),
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(sampleCourses.take(6)) { c -> CourseCard(title = c.title, description = c.description, priceLabel = c.priceLabel, onEnroll = { onEnroll("id") }) }
        }
    }
}

@Composable private fun FeaturePill(icon: @Composable () -> Unit, title: String) {
    ElevatedCard {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            icon(); Spacer(Modifier.width(12.dp)); Text(title, fontWeight = FontWeight.SemiBold)
        }
    }
}
