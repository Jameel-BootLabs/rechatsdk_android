package com.example.core

/**
 * Public configuration required by the host app to initialize the RE Chat SDK.
 */
data class ChatConfiguration(
    // [A2] The SDK accepts a session token via init. Pass it as a header to the backend.
    val sessionToken: String,
    // [B3] Never hardcode base URLs. Accept via configuration.
    val baseUrl: String,
    // [B5] Dynamically configurable file size limit for attachments.
    val maxAttachmentSizeMB: Int = 10
)
