
package com.educationspark.ui.shared

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun Footer(
    onHome: () -> Unit = {},
    onCourses: () -> Unit = {},
    onContact: () -> Unit = {},
    onTerms: () -> Unit = {},
    onPrivacy: () -> Unit = {},
    onSupport: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Divider()

        // Quick Links
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Quick Links:", fontWeight = FontWeight.SemiBold)
            TextButton(onClick = onHome) { Text("Home") }
            Text("|")
            TextButton(onClick = onCourses) { Text("Courses") }
            Text("|")
            TextButton(onClick = onContact) { Text("Contact") }
        }

        // Social Media "icons" (using emoji for cross-device reliability)
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("🔗 LinkedIn")
            Text("📘 Facebook")
            Text("▶️ YouTube")
            Text("🐦 Twitter")
        }

        // Policies
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onTerms) { Text("Terms") }
            Text("|")
            TextButton(onClick = onPrivacy) { Text("Privacy Policy") }
            Text("|")
            TextButton(onClick = onSupport) { Text("Support") }
        }

        Text(
            "© " + java.time.Year.now().value + " EducationSpark — Learn Anytime, Anywhere",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
