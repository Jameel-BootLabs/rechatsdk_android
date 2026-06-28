package com.example.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.models.Message
import com.example.ui.components.InputBar
import com.example.ui.components.MessageBubble
import com.example.ui.theme.REBackground
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.REDivider
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary

/**
 * The active chat conversation screen.
 * Translated from iOS ChatView.swift.
 *
 * Layout: ChatNavBar → LazyColumn of MessageBubbles → InputBar pinned at bottom.
 */
@Composable
fun ChatView(
    title: String,
    subtitle: String,
    initialQuery: String = "",
    onBackPressed: () -> Unit = {},
    onNewChatPressed: () -> Unit = {}
) {
    var chatMessage by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(
            if (initialQuery.isNotEmpty()) {
                listOf(
                    Message(
                        content = initialQuery,
                        role = Message.Role.USER
                    )
                )
                // TODO [B1]: replace with real API call once backend contract is confirmed
            } else {
                // Load mock messages (same as iOS)
                listOf(
                    Message(content = "How do I check engine oil and brake fluid levels?", role = Message.Role.USER),
                    Message(content = "**Engine oil**\nLocate the dipstick on the right side of the engine...", role = Message.Role.ASSISTANT),
                    Message(content = "Do I check the oil hot or cold?", role = Message.Role.USER),
                    Message(content = "Always cold — before starting the engine...", role = Message.Role.ASSISTANT)
                )
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(REBackground)
            .systemBarsPadding()
    ) {
        // Nav Bar
        ChatNavBar(
            title = title,
            subtitle = subtitle,
            onBackTapped = onBackPressed,
            onNewChatTapped = onNewChatPressed
        )

        // Messages List
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            reverseLayout = false
        ) {
            // "TODAY" header
            item {
                Text(
                    text = "TODAY",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = RETextSecondary,
                    letterSpacing = 1.5.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }

            items(messages, key = { it.id }) { message ->
                MessageBubble(message = message)
            }

            // Bottom spacing
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }

        // Input Bar pinned at bottom
        InputBar(
            text = chatMessage,
            onTextChange = { chatMessage = it },
            placeholder = "Reply or ask a follow-up...",
            isSendEnabled = chatMessage.isNotBlank(),
            onSendTapped = {
                if (chatMessage.isNotBlank()) {
                    messages = messages + Message(
                        content = chatMessage,
                        role = Message.Role.USER
                    )
                    chatMessage = ""
                    // TODO [B1]: await chatRepository.send(query: text, bike: subtitle)
                }
            }
        )
    }
}

// MARK: - ChatNavBar Subview

@Composable
private fun ChatNavBar(
    title: String,
    subtitle: String,
    onBackTapped: () -> Unit,
    onNewChatTapped: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(REBackground)
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Back button
            IconButton(
                onClick = onBackTapped,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(RESurface)
                    .border(1.dp, RETextPrimary, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = RETextPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Title + Subtitle
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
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

            // New chat button
            IconButton(
                onClick = onNewChatTapped,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(RESurface)
                    .border(1.dp, RETextPrimary, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "New chat",
                    tint = RETextPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        HorizontalDivider(color = REDivider)
    }
}

@Preview(showBackground = true)
@Composable
private fun ChatViewPreview() {
    REChatTheme {
        ChatView(
            title = "Engine oil & brake fluid check",
            subtitle = "HIMALAYAN 450"
        )
    }
}
