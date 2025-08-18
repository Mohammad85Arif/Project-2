
package com.educationspark.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("About EducationSpark", style = MaterialTheme.typography.titleLarge)
        Text("EducationSpark is an online learning platform offering a wide variety of courses and certifications.")
        Text("Our mission is to make high-quality education accessible to everyone, anywhere, anytime.")
    }
}
