package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Photo
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import kotlin.random.Random

/**
 * Bottom sheet tray for adding attachments.
 * Translated from iOS AttachmentTrayView.swift.
 *
 * Shows Camera / Photos / Files buttons + a recent photos grid.
 */
@Composable
fun AttachmentTray(
    onCameraTapped: () -> Unit = {},
    onPhotosTapped: () -> Unit = {},
    onFilesTapped: () -> Unit = {},
    onDismiss: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(RESurface)
            .padding(top = 32.dp, start = 24.dp, end = 24.dp)
    ) {
        // Top Section: Action Buttons
        Text(
            text = "ADD ATTACHMENT",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = RETextSecondary,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            AttachmentOptionButton(
                title = "Camera",
                icon = Icons.Outlined.CameraAlt,
                onClick = {
                    onCameraTapped()
                    onDismiss()
                }
            )
            AttachmentOptionButton(
                title = "Photos",
                icon = Icons.Outlined.Photo,
                onClick = {
                    onPhotosTapped()
                    onDismiss()
                }
            )
            AttachmentOptionButton(
                title = "Files",
                icon = Icons.Outlined.Description,
                onClick = {
                    onFilesTapped()
                    onDismiss()
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Bottom Section: Recent Photos Mockup
        Text(
            text = "RECENT PHOTOS",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = RETextSecondary,
            letterSpacing = 1.5.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 3-column Grid for Recent Photos (mocked with colored rectangles, same as iOS)
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
                .clip(RoundedCornerShape(12.dp))
        ) {
            items(6) {
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .background(
                            Color(
                                red = Random.nextFloat() * 0.15f + 0.15f,
                                green = Random.nextFloat() * 0.15f + 0.15f,
                                blue = Random.nextFloat() * 0.15f + 0.15f,
                                alpha = 1f
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

/**
 * Single option button inside the AttachmentTray (Camera / Photos / Files).
 * Translated from iOS AttachmentOptionButton.
 */
@Composable
private fun AttachmentOptionButton(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(
                    width = 1.dp,
                    color = RETextPrimary.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(16.dp)
                )
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = RETextPrimary,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = title,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = RETextSecondary
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF282828)
@Composable
private fun AttachmentTrayPreview() {
    REChatTheme {
        AttachmentTray()
    }
}
