package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "security_config")
data class SecurityConfig(
    @PrimaryKey val id: Int = 0,
    val isSecurityEnabled: Boolean = false,
    val passcodeHash: String = "", // SHA-256 hash of 4-digit PIN
    val recoveryPhraseHash: String = "", // SHA-256 hash of recovery phrase
    val recoveryHint: String = "" // Recovery hint stored as plain text
)
