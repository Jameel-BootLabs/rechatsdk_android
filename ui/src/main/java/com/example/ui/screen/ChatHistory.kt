package com.example.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.REButtonAccent
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.REDivider
import com.example.ui.theme.REPrimaryAccent
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETabBackground
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import java.util.UUID

/**
 * Chat history list screen showing previous conversations.
 * Translated from iOS ChatHistory.swift.
 *
 * Layout: NavBar → Sectioned list (TODAY, YESTERDAY, date) → FAB for new chat.
 */
@Composable
fun ChatHistoryScreen(
    onBackPressed: () -> Unit = {},
    onNewChatPressed: () -> Unit = {},
    onChatSelected: (title: String, bikeName: String) -> Unit = { _, _ -> }
) {
    val sections = remember { loadMockSections() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RETabBackground)
            .systemBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Nav Bar
            ChatHistoryNavBar(
                onBackTapped = onBackPressed,
                onSearchTapped = { /* TODO: implement search */ }
            )

            // Sectioned List
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                sections.forEach { section ->
                    // Section Header
                    item(key = "header_${section.header}") {
                        Column {
                            Text(
                                text = section.header,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = REPrimaryAccent,
                                letterSpacing = 1.5.sp,
                                modifier = Modifier
                                    .padding(horizontal = 16.dp)
                                    .padding(vertical = 5.dp)
                            )
                            HorizontalDivider(
                                color = RETextPrimary,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }

                    // Section Items
                    items(section.items, key = { it.id }) { item ->
                        ChatHistoryRow(
                            item = item,
                            onClick = { onChatSelected(item.title, item.bikeName) }
                        )
                    }
                }
            }
        }

        // FAB - New Chat
        FloatingActionButton(
            onClick = onNewChatPressed,
            containerColor = REButtonAccent,
            contentColor = RETextPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "New chat",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

// MARK: - Nav Bar

@Composable
private fun ChatHistoryNavBar(
    onBackTapped: () -> Unit,
    onSearchTapped: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(RETabBackground)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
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

        Text(
            text = "Chat History",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = RETextPrimary,
            modifier = Modifier.weight(1f)
        )

        IconButton(
            onClick = onSearchTapped,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(RESurface)
                .border(1.dp, RETextPrimary, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = RETextPrimary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

// MARK: - Row

@Composable
private fun ChatHistoryRow(
    item: ChatHistoryItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = item.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = RETextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = item.timeString,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = RETextSecondary
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.snippet,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = RETextSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

// MARK: - Models

private data class ChatHistoryItem(
    val id: String = UUID.randomUUID().toString(),
    val bikeName: String,
    val title: String,
    val snippet: String,
    val timeString: String
)

private data class ChatHistorySectionData(
    val header: String,
    val items: List<ChatHistoryItem>
)

// MARK: - Mock Data (identical to iOS)

private fun loadMockSections(): List<ChatHistorySectionData> = listOf(
    ChatHistorySectionData(
        header = "TODAY",
        items = listOf(
            ChatHistoryItem(
                bikeName = "HIMALAYAN 450",
                title = "Engine oil & brake fluid check",
                snippet = "Engine oil should be checked when t...",
                timeString = "2:14 pm"
            )
        )
    ),
    ChatHistorySectionData(
        header = "YESTERDAY",
        items = listOf(
            ChatHistoryItem(
                bikeName = "CLASSIC 350",
                title = "Maintenance schedule — 5,000...",
                snippet = "Your next major service is due at 10,...",
                timeString = "11:42 am"
            ),
            ChatHistoryItem(
                bikeName = "CLASSIC 350",
                title = "Error code — P0420",
                snippet = "P0420 indicates a catalyst system ef...",
                timeString = "9:05 am"
            )
        )
    ),
    ChatHistorySectionData(
        header = "14 JUN 2025",
        items = listOf(
            ChatHistoryItem(
                bikeName = "METEOR 350",
                title = "Coolant level top-up",
                snippet = "Use only RE-approved coolant mixe...",
                timeString = "4:30 pm"
            ),
            ChatHistoryItem(
                bikeName = "METEOR 350",
                title = "Chain lubrication interval",
                snippet = "RE recommends lubricating the chai...",
                timeString = "10:18 am"
            )
        )
    )
)

@Preview(showBackground = true)
@Composable
private fun ChatHistoryScreenPreview() {
    REChatTheme {
        ChatHistoryScreen()
    }
}
