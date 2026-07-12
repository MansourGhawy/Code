package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.ConfigRepository
import com.example.security.SecurityUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class ActivationType {
    PERMANENT
}

data class UiState(
    val isAppLocked: Boolean = true, // Always locked on launch
    val isEnvironmentCompromised: Boolean = false, // Root/Debugger security flag
    
    // KeyGen State
    val deviceIdInput: String = "",
    val generatedStandardKey: String = "",
    val generatedExtendedKey: String = "",
    val activationType: ActivationType = ActivationType.PERMANENT,
    val generatedKey: String = "",
    val showCopyFeedback: Boolean = false,
    val copiedKeyType: String = "", // "Standard" or "Extended"

    // Lockscreen inputs
    val inputPasscode: String = "",
    val isIncorrectPasscode: Boolean = false
)

class AppViewModel(private val repository: ConfigRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        checkEnvironmentSafety()
    }

    fun checkEnvironmentSafety() {
        val compromised = SecurityUtils.isEnvironmentCompromised()
        _uiState.update {
            it.copy(
                isEnvironmentCompromised = compromised
            )
        }
    }


    // --- Key Generation Handling ---

    fun onDeviceIdChange(value: String) {
        val formatted = formatDeviceId(value)
        _uiState.update {
            it.copy(
                deviceIdInput = formatted,
                generatedStandardKey = "",
                generatedExtendedKey = "",
                generatedKey = ""
            )
        }
    }

    private fun formatDeviceId(input: String): String {
        // Strip out non-alphanumeric except hyphen
        val cleaned = input.uppercase().replace(Regex("[^A-Z0-9-]"), "")
        
        // Auto prepending "MZ-" to input structure if not present
        var finalValue = cleaned
        if (finalValue.length >= 2 && !finalValue.startsWith("MZ")) {
            finalValue = "MZ-" + finalValue.replace("-", "")
        } else if (finalValue == "M" || finalValue == "MZ") {
            // let it be as typed
        }

        // Add dashes if typing continues e.g. MZ-A78CD29B-E91EF2B9
        val raw = finalValue.replace("-", "")
        if (raw.length > 2) {
            val prefix = "MZ"
            val rest = raw.substring(2)
            val chunked = rest.chunked(8).take(2)
            if (chunked.isNotEmpty()) {
                finalValue = prefix + "-" + chunked.joinToString("-")
            }
        }
        return finalValue
    }

    fun selectActivationType(type: ActivationType) {
        _uiState.update {
            it.copy(
                activationType = type,
                generatedKey = ""
            )
        }
    }

    fun generateActivationKeys() {
        val input = _uiState.value.deviceIdInput
        if (input.isBlank()) return
        
        val key = SecurityUtils.generatePermanentKey(input)
        
        _uiState.update {
            it.copy(
                generatedKey = key,
                generatedStandardKey = key,
                generatedExtendedKey = key
            )
        }
    }

    fun triggerCopyFeedback(type: String) {
        _uiState.update { it.copy(showCopyFeedback = true, copiedKeyType = type) }
        viewModelScope.launch {
            kotlinx.coroutines.delay(2000)
            _uiState.update { it.copy(showCopyFeedback = false) }
        }
    }

    // --- Passcode Handling ---

    fun onPasscodeChange(value: String) {
        _uiState.update {
            it.copy(
                inputPasscode = value,
                isIncorrectPasscode = false
            )
        }
    }

    fun verifyPasscode() {
        val current = _uiState.value.inputPasscode
        if (current == "Mansour#2100$") {
            _uiState.update {
                it.copy(
                    isAppLocked = false,
                    inputPasscode = "",
                    isIncorrectPasscode = false
                )
            }
        } else {
            _uiState.update {
                it.copy(
                    isIncorrectPasscode = true
                )
            }
        }
    }
}

class AppViewModelFactory(private val repository: ConfigRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AppViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AppViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
