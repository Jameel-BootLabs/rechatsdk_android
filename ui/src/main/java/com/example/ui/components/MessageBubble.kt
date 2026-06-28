package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.models.Message
import com.example.ui.theme.REBackground
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import com.example.ui.theme.REWarningAccent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Displays a single chat message bubble.
 * Translated from iOS MessageBubble.swift.
 *
 * - User messages: right-aligned, [RESurface] background.
 * - Assistant messages: left-aligned, [REBackground] with warning accent border.
 */
@Composable
fun MessageBubble(message: Message) {
    val isUser = message.role == Message.Role.USER
    val bubbleShape = RoundedCornerShape(16.dp)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start
    ) {
        // Message text
        Text(
            text = message.content,
            fontSize = 14.sp,
            fontWeight = FontWeight.Normal,
            color = RETextPrimary,
            lineHeight = 20.sp,
            modifier = Modifier
                .clip(bubbleShape)
                .background(if (isUser) RESurface else REBackground)
                .then(
                    if (!isUser) {
                        Modifier.border(
                            width = 1.dp,
                            color = REWarningAccent.copy(alpha = 0.3f),
                            shape = bubbleShape
                        )
                    } else {
                        Modifier
                    }
                )
                .padding(16.dp)
        )

        // Timestamp
        Text(
            text = formatTimestamp(message.timestamp),
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            color = RETextSecondary,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
        )
    }
}

// internal: Format epoch millis to "h:mm a"
private fun formatTimestamp(timestamp: Long): String {
    val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
    return sdf.format(Date(timestamp))
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun MessageBubblePreview() {
    REChatTheme {
        Column(
            modifier = Modifier
                .background(Color.Black)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            MessageBubble(
                message = Message(
                    content = "How do I check engine oil and brake fluid levels?",
                    role = Message.Role.USER
                )
            )
            MessageBubble(
                message = Message(
                    content = "**Engine oil**\nLocate the dipstick on the right side of the engine...",
                    role = Message.Role.ASSISTANT
                )
            )
        }
    }
}
