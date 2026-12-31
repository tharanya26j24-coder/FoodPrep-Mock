package com.foodprep.app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Egg
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.SetMeal
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp
import com.foodprep.app.data.model.FoodCategory
import com.foodprep.app.ui.theme.AmberSoft
import com.foodprep.app.ui.theme.AmberWarm
import com.foodprep.app.ui.theme.ForestGreen
import com.foodprep.app.ui.theme.FreshGreen
import com.foodprep.app.ui.theme.MintFresh
import com.foodprep.app.ui.theme.PureWhite
import com.foodprep.app.ui.theme.SoftSage
import com.foodprep.app.ui.theme.WarmCreamCard

@Composable
fun FoodPrepLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(46.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(ForestGreen),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(30.dp)) {
            val w = size.width
            val h = size.height
            // Leaf shield
            val leaf = Path().apply {
                moveTo(w * 0.50f, h * 0.86f)
                quadraticTo(w * 0.14f, h * 0.58f, w * 0.28f, h * 0.22f)
                quadraticTo(w * 0.64f, h * 0.16f, w * 0.78f, h * 0.44f)
                quadraticTo(w * 0.80f, h * 0.68f, w * 0.50f, h * 0.86f)
                close()
            }
            drawPath(path = leaf, color = MintFresh)
            drawLine(
                color = PureWhite,
                start = Offset(w * 0.50f, h * 0.76f),
                end = Offset(w * 0.50f, h * 0.34f),
                strokeWidth = 3f
            )
        }
    }
}

@Composable
fun EmergencyKitIllustration(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(76.dp)) {
        val w = size.width
        val h = size.height

        // Soft circular backdrop
        drawCircle(
            color = PureWhite.copy(alpha = 0.16f),
            radius = w * 0.48f,
            center = Offset(w * 0.5f, h * 0.5f)
        )

        // Crate / Ration Box
        drawRoundRect(
            color = WarmCreamCard,
            topLeft = Offset(w * 0.18f, h * 0.30f),
            size = Size(w * 0.64f, h * 0.50f),
            cornerRadius = CornerRadius(14f, 14f)
        )

        // Crate Lid
        drawRoundRect(
            color = PureWhite,
            topLeft = Offset(w * 0.14f, h * 0.24f),
            size = Size(w * 0.72f, h * 0.12f),
            cornerRadius = CornerRadius(10f, 10f)
        )

        // Fresh Green Leaf Accent
        val leafPath = Path().apply {
            moveTo(w * 0.50f, h * 0.66f)
            quadraticTo(w * 0.34f, h * 0.54f, w * 0.44f, h * 0.42f)
            quadraticTo(w * 0.58f, h * 0.44f, w * 0.50f, h * 0.66f)
            close()
        }
        drawPath(path = leafPath, color = MintFresh)

        // Small Fresh Green Sprout
        drawCircle(
            color = FreshGreen,
            radius = w * 0.055f,
            center = Offset(w * 0.60f, h * 0.52f)
        )
    }
}

@Composable
fun CategoryBadgeIcon(
    category: FoodCategory,
    modifier: Modifier = Modifier
) {
    val (icon, bgColor, tintColor) = when (category) {
        FoodCategory.GRAINS -> Triple(Icons.Default.Grain, WarmCreamCard, ForestGreen)
        FoodCategory.CANNED_GOODS -> Triple(Icons.Default.Inventory2, SoftSage, FreshGreen)
        FoodCategory.WATER -> Triple(Icons.Default.LocalDrink, Color(0xFFE0F2FE), Color(0xFF0369A1))
        FoodCategory.PROTEIN -> Triple(Icons.Default.SetMeal, AmberSoft, AmberWarm)
        FoodCategory.BEANS_LEGUMES -> Triple(Icons.Default.Grain, SoftSage, ForestGreen)
        FoodCategory.DAIRY_ALT -> Triple(Icons.Default.Egg, WarmCreamCard, FreshGreen)
        FoodCategory.SNACKS -> Triple(Icons.Default.Bolt, SoftSage, ForestGreen)
        FoodCategory.MEDICAL_NUTRITION -> Triple(Icons.Default.MedicalServices, Color(0xFFFEE2E2), Color(0xFFB91C1C))
    }

    Box(
        modifier = modifier
            .size(46.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = category.displayName,
            tint = tintColor,
            modifier = Modifier.size(24.dp)
        )
    }
}
