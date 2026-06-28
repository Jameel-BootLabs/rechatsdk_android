package com.example.core.models

import java.util.UUID

// [AR6] data class model — translated from iOS Message.swift
// [B4] API contract not yet confirmed — fields marked TODO

/** Represents a single chat message in the RE Service Chat. */
data class Message(
    val id: String = UUID.randomUUID().toString(),
    // TODO: confirm field name with backend contract
    val content: String,
    val role: Role,
    val timestamp: Long = System.currentTimeMillis()
) {
    /** Indicates who sent the message. */
    enum class Role {
        USER,
        ASSISTANT
    }
}
