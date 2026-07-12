package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ConfigRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("mizan_security_prefs", Context.MODE_PRIVATE)
    
    private val _configFlow = MutableStateFlow<SecurityConfig?>(null)
    val configFlow: StateFlow<SecurityConfig?> = _configFlow.asStateFlow()

    init {
        loadConfig()
    }

    private fun loadConfig() {
        val isEnabled = prefs.getBoolean("is_security_enabled", false)
        val passcodeHash = prefs.getString("passcode_hash", "") ?: ""
        val recoveryPhraseHash = prefs.getString("recovery_phrase_hash", "") ?: ""
        val recoveryHint = prefs.getString("recovery_hint", "") ?: ""

        if (!isEnabled && passcodeHash.isBlank()) {
            _configFlow.value = null
        } else {
            _configFlow.value = SecurityConfig(
                id = 0,
                isSecurityEnabled = isEnabled,
                passcodeHash = passcodeHash,
                recoveryPhraseHash = recoveryPhraseHash,
                recoveryHint = recoveryHint
            )
        }
    }

    suspend fun getConfig(): SecurityConfig? {
        loadConfig()
        return _configFlow.value
    }

    suspend fun saveConfig(config: SecurityConfig) {
        prefs.edit().apply {
            putBoolean("is_security_enabled", config.isSecurityEnabled)
            putString("passcode_hash", config.passcodeHash)
            putString("recovery_phrase_hash", config.recoveryPhraseHash)
            putString("recovery_hint", config.recoveryHint)
            apply()
        }
        _configFlow.value = config
    }

    suspend fun clearAll() {
        prefs.edit().clear().apply()
        _configFlow.value = null
    }
}
