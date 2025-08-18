
package com.educationspark.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.educationspark.ui.shared.CourseCard
import com.educationspark.ui.shared.sampleCourses

@Composable
fun CoursesScreen(onEnroll: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        OutlinedTextField(query, { query = it }, modifier = Modifier.fillMaxWidth().padding(16.dp), label = { Text("Search courses") })
        val filtered = remember(query) { sampleCourses.filter { it.title.contains(query, true) } }
        LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 180.dp), modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(filtered) { c -> CourseCard(title = c.title, description = c.description, priceLabel = c.priceLabel, onEnroll = { onEnroll("id") }) }
        }
    }
}
