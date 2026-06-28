package com.example.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.InputBar
import com.example.ui.components.QuickActionCard
import com.example.ui.theme.REButtonAccent
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.RESecondaryAccent
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETabBackground
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import com.example.ui.theme.REWarningAccent

/**
 * The main landing screen of the RE Chat SDK.
 * Translated from iOS HomeScreen.swift.
 *
 * Layout: NavBar (hamburger + bike selector) → Welcome header → QuickActionCards → InputBar.
 */
@Composable
fun HomeScreen(
    onNavigateToChatHistory: () -> Unit = {},
    onNavigateToChat: (query: String, bike: String) -> Unit = { _, _ -> }
) {
    var selectedBike by remember { mutableStateOf("") }
    var chatMessage by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RETabBackground)
            .systemBarsPadding()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Nav Bar
            HomeNavBar(
                selectedBike = selectedBike,
                onBikeSelected = { selectedBike = it },
                onMenuTapped = onNavigateToChatHistory
            )

            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(top = 24.dp)
                    .padding(horizontal = 16.dp)
            ) {
                // Welcome Header
                WelcomeHeader(userName = "Jameel")

                Spacer(modifier = Modifier.padding(top = 16.dp))

                // Quick Action Cards
                QuickActionCard(
                    icon = Icons.Outlined.Build,
                    iconColor = REWarningAccent,
                    title = "Check fluid levels",
                    subtitle = "OIL • BRAKE • COOLANT",
                    onClick = { onNavigateToChat("Check fluid levels", selectedBike.ifEmpty { "RE MOTORCYCLE" }) }
                )
                Spacer(modifier = Modifier.padding(top = 12.dp))

                QuickActionCard(
                    icon = Icons.Outlined.DateRange,
                    iconColor = REWarningAccent,
                    title = "View maintenance schedule",
                    subtitle = "SERVICE INTERVALS • KM / MONTHS",
                    onClick = { onNavigateToChat("View maintenance schedule", selectedBike.ifEmpty { "RE MOTORCYCLE" }) }
                )
                Spacer(modifier = Modifier.padding(top = 12.dp))

                QuickActionCard(
                    icon = Icons.Default.Warning,
                    iconColor = REButtonAccent,
                    title = "Troubleshoot an error code",
                    subtitle = "DASH WARNING LIGHTS",
                    onClick = { onNavigateToChat("Troubleshoot an error code", selectedBike.ifEmpty { "RE MOTORCYCLE" }) }
                )
            }

            // Input Bar pinned at bottom
            InputBar(
                text = chatMessage,
                onTextChange = { chatMessage = it },
                isSendEnabled = chatMessage.isNotBlank(),
                onSendTapped = {
                    if (chatMessage.isNotBlank()) {
                        val query = chatMessage
                        chatMessage = ""
                        onNavigateToChat(query, selectedBike.ifEmpty { "RE MOTORCYCLE" })
                    }
                }
            )
        }
    }
}

// MARK: - Welcome Header

@Composable
private fun WelcomeHeader(userName: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
//            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
    ) {
        Text(
            text = "Hi $userName,",
            fontSize = 38.sp,
            fontWeight = FontWeight.ExtraBold,
            color = RETextPrimary
        )
        Text(
            text = "where should we",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = RETextSecondary
        )
        Text(
            text = "start?",
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = RETextSecondary
        )
    }
}

// MARK: - Nav Bar with Bike Selector

@Composable
private fun HomeNavBar(
    selectedBike: String,
    onBikeSelected: (String) -> Unit,
    onMenuTapped: () -> Unit
) {
    val bikeOptions = remember { listOf("Thunderbird", "Himalayan", "Classic") }
    var showDropdown by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Hamburger menu → navigates to ChatHistory
        IconButton(
            onClick = onMenuTapped,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(RESurface)
                .border(1.dp, RETextPrimary, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu",
                tint = RETextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Bike Selector Dropdown
        Box {
            TextButton(
                onClick = { showDropdown = true },
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(RESecondaryAccent)
                    .border(1.dp, REButtonAccent, RoundedCornerShape(50))
            ) {
                Text(
                    text = selectedBike.ifEmpty { "Select bike" },
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = RETextPrimary
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Select bike",
                    tint = RETextSecondary,
                    modifier = Modifier.size(16.dp)
                )
            }

            DropdownMenu(
                expanded = showDropdown,
                onDismissRequest = { showDropdown = false }
            ) {
                bikeOptions.forEach { bike ->
                    DropdownMenuItem(
                        text = { Text(bike) },
                        onClick = {
                            onBikeSelected(bike)
                            showDropdown = false
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    REChatTheme {
        HomeScreen()
    }
}
