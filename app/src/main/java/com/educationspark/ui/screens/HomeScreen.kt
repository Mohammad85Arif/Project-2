
package com.educationspark.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AllInclusive
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.educationspark.R
import com.educationspark.ui.shared.CourseCard
import com.educationspark.ui.shared.sampleCourses
import com.educationspark.ui.shared.Footer

@Composable
fun HomeScreen(
    onEnroll: (String) -> Unit,
    onExploreAbout: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp)
    ) {
        // Full-screen hero
        item {
            HeroImageBanner(
                localRes = R.drawable.banner,
                title = "Empower Your Future with Knowledge",
                subtitle = "Learn Anytime, Anywhere",
                ctaText = "Browse Courses",
                onCtaClick = { onEnroll("home_cta") },
                fillScreen = true
            )
        }

        // Features row
        item {
            Row(
                Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                FeatureChip("📚", "500+ Courses")
                FeatureChip("🏆", "Certification on Completion")
            }
        }

        // Why EducationSpark section (thumbnails side-by-side)
        item {
            WhyEducationSparkSection(onExploreAbout)
        }

        // Popular Courses title
        item {
            Text(
                "Popular Courses",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }

        // Popular Courses grid: 2 per row, tight spacing
        items(sampleCourses.take(6).chunked(2)) { row ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val left = row[0]
                CourseCard(
                    title = left.title,
                    description = left.description,
                    priceLabel = left.priceLabel,
                    onEnroll = { onEnroll("enroll_" + left.title) },
                    thumbnailEmoji = "🎓",
                    modifier = Modifier.weight(1f)
                )
                if (row.size > 1) {
                    val right = row[1]
                    CourseCard(
                        title = right.title,
                        description = right.description,
                        priceLabel = right.priceLabel,
                        onEnroll = { onEnroll("enroll_" + right.title) },
                        thumbnailEmoji = "💡",
                        modifier = Modifier.weight(1f)
                    )
                } else {
                    Spacer(Modifier.weight(1f))
                }
            }
        }

        // Footer
        item {
            Spacer(Modifier.height(12.dp))
            Footer(
                onHome = { /* TODO */ },
                onCourses = { onEnroll("footer_courses") },
                onContact = { /* TODO */ },
                onTerms = { /* TODO */ },
                onPrivacy = { /* TODO */ },
                onSupport = { /* TODO */ }
            )
        }
    }
}

@Composable
private fun FeatureChip(emoji: String, title: String) {
    ElevatedCard {
        Row(
            Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(emoji)
            Spacer(Modifier.width(12.dp))
            Text(title, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun WhyEducationSparkSection(onExploreAbout: () -> Unit) {
    Column(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text("Why EducationSpark", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            WhyThumbTile(
                icon = Icons.Outlined.Schedule,
                label = "Flexible schedules",
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.weight(1f)
            )
            WhyThumbTile(
                icon = Icons.Outlined.AllInclusive,
                label = "Lifetime access",
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.weight(1f)
            )
            WhyThumbTile(
                icon = Icons.Outlined.Groups,
                label = "Community support",
                color = MaterialTheme.colorScheme.tertiaryContainer,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(8.dp))
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onExploreAbout) {
                Text("Explore More")
                Spacer(Modifier.width(6.dp))
                Icon(Icons.Outlined.ArrowForward, contentDescription = null)
            }
        }
    }
}

@Composable
private fun WhyThumbTile(
    icon: ImageVector,
    label: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    ElevatedCard(modifier = modifier) {
        Column {
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(96.dp)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = label, tint = MaterialTheme.colorScheme.onPrimaryContainer)
            }
            Text(
                label,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}
