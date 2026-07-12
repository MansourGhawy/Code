package com.example.data

data class SecurityConfig(
    val id: Int = 0,
    val isSecurityEnabled: Boolean = false,
    val passcodeHash: String = "", // SHA-256 hash of 4-digit PIN
    val recoveryPhraseHash: String = "", // SHA-256 hash of recovery phrase
    val recoveryHint: String = "" // Recovery hint stored as plain text
)
