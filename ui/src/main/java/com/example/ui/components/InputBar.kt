package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.REBackground
import com.example.ui.theme.REChatTheme
import com.example.ui.theme.RESurface
import com.example.ui.theme.RETextPrimary
import com.example.ui.theme.RETextSecondary
import kotlinx.coroutines.launch

/**
 * Pill-shaped input bar pinned at the bottom of chat screens.
 * Translated from iOS InputBar.swift.
 *
 * Integrates the [AttachmentTray] bottom sheet directly (matching the iOS refactor).
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputBar(
    text: String,
    onTextChange: (String) -> Unit,
    placeholder: String = "Ask your query here...",
    isSendEnabled: Boolean = false,
    onSendTapped: () -> Unit
) {
    // AttachmentTray bottom sheet state (integrated directly per iOS refactor)
    var showAttachmentTray by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
            .clip(CircleShape)
            .background(RESurface)
            .padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Attachment Button (paperclip)
        IconButton(
            onClick = { showAttachmentTray = true },
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(RESurface)
        ) {
            Icon(
                imageVector = Icons.Default.AttachFile,
                contentDescription = "Add attachment",
                tint = RETextPrimary,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Text Input
        BasicTextField(
            value = text,
            onValueChange = onTextChange,
            textStyle = TextStyle(
                color = RETextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal
            ),
            cursorBrush = SolidColor(RETextPrimary),
            singleLine = true,
            modifier = Modifier.weight(1f),
            decorationBox = { innerTextField ->
                if (text.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = RETextSecondary,
                        fontSize = 14.sp
                    )
                }
                innerTextField()
            }
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Send Button (arrow up)
        IconButton(
            onClick = onSendTapped,
            enabled = isSendEnabled,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(RESurface)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Send message",
                tint = if (isSendEnabled) RETextPrimary else RETextSecondary,
                modifier = Modifier.size(16.dp)
            )
        }
    }

    // AttachmentTray Bottom Sheet
    if (showAttachmentTray) {
        ModalBottomSheet(
            onDismissRequest = { showAttachmentTray = false },
            sheetState = sheetState,
            containerColor = RESurface
        ) {
            AttachmentTray(
                onDismiss = {
                    scope.launch {
                        sheetState.hide()
                        showAttachmentTray = false
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF000000)
@Composable
private fun InputBarPreview() {
    REChatTheme {
        InputBar(
            text = "",
            onTextChange = {},
            isSendEnabled = false,
            onSendTapped = {}
        )
    }
}
