package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import com.example.ui.theme.REWarningAccent

/**
 * A card for quick-action shortcuts on the HomeScreen.
 * Translated from iOS QuickActionCard.swift.
 *
 * Layout: [Icon Circle] [Title + Subtitle] →
 */
@Composable
fun QuickActionCard(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(RESurface)
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon circle
        Icon(
            imageVector = icon,
            contentDescription = title,
            tint = iconColor,
            modifier = Modifier
                .size(48.dp)
                .border(
                    width = 1.dp,
                    color = iconColor.copy(alpha = 0.3f),
                    shape = CircleShape
                )
                .padding(12.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        // Title + Subtitle
        Column {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = RETextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle.uppercase(),
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = RETextSecondary,
                letterSpacing = 1.sp
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun QuickActionCardPreview() {
    REChatTheme {
        Column(
            modifier = Modifier
                .background(Color.Black)
                .padding(16.dp)
        ) {
            QuickActionCard(
                icon = Icons.Outlined.Build,
                iconColor = REWarningAccent,
                title = "Check fluid levels",
                subtitle = "OIL • BRAKE • COOLANT",
                onClick = {}
            )
        }
    }
}
