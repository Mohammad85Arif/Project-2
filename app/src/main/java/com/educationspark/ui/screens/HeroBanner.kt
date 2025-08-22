
package com.educationspark.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HeroImageBanner(
    localRes: Int? = null,
    imageUrl: String? = null, // unused in this build (kept for API stability)
    title: String,
    subtitle: String,
    ctaText: String,
    onCtaClick: () -> Unit,
    fillScreen: Boolean = true,
    height: Dp = 240.dp
) {
    val cfg = LocalConfiguration.current
    val bannerHeight = if (fillScreen) cfg.screenHeightDp.dp else height

    Box(Modifier.fillMaxWidth().height(bannerHeight)) {
        // Background image (local), or gradient fallback
        if (localRes != null) {
            Image(
                painter = painterResource(localRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        } else {
            Box(
                Modifier.fillMaxSize().background(
                    Brush.linearGradient(listOf(Color(0xFFEEF4FF), Color(0xFFDDE7FF)))
                )
            )
        }

        // Dark scrim overlay for text contrast
        Box(
            Modifier.fillMaxSize().background(
                Brush.verticalGradient(
                    0.0f to Color.Black.copy(alpha = 0.10f),
                    1.0f to Color.Black.copy(alpha = 0.50f)
                )
            )
        )

        // Bottom-aligned content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.Start
        ) {
            Text(title, style = MaterialTheme.typography.headlineMedium, color = Color.White)
            Text(subtitle, style = MaterialTheme.typography.titleMedium, color = Color.White.copy(alpha = 0.92f))
            Spacer(Modifier.height(12.dp))
            Button(onClick = onCtaClick) { Text(ctaText) }

            // Feature pills baked into the banner
            Spacer(Modifier.height(12.dp))
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BannerPill(icon = Icons.Filled.School, title = "500+ Courses")
                BannerPill(icon = Icons.Filled.Verified, title = "Certification on Completion")
            }
        }
    }
}

@Composable
private fun BannerPill(icon: ImageVector, title: String) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(containerColor = Color.Black.copy(alpha = 0.65f))
    ) {
        Row(
            Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, tint = Color.White)
            Spacer(Modifier.width(10.dp))
            Text(title, color = Color.White, fontSize = 14.sp)
        }
    }
}
