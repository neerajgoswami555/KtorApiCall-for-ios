package com.soft.ktorapicalldemo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.soft.ktorapicalldemo.model.DummyImage
import com.soft.ktorapicalldemo.ui.theme.AppTheme

@Composable
fun ImageCard(image: DummyImage, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.surface,
            contentColor = AppTheme.colors.textPrimary
        )
    ) {
        // Coil downloads each photo only when its card is about to be shown
        AsyncImage(
            model = image.url,
            contentDescription = image.title,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .background(AppTheme.colors.background),
            contentScale = ContentScale.Fit
        )
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(image.title, style = AppTheme.typography.price)
            CategoryTag(image.category)
        }
    }
}

@Composable
private fun CategoryTag(category: String) {
    // "mens-shirts" is shown as "Mens shirts"
    val label = category.replace('-', ' ').replaceFirstChar { it.uppercase() }
    Text(
        label,
        modifier = Modifier
            .background(AppTheme.colors.background, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp),
        color = AppTheme.colors.primary,
        style = AppTheme.typography.tag
    )
}
