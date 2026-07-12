package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.ConfigRepository
import com.example.data.SecurityConfig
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
    val isAppLocked: Boolean = false,
    val isSecurityConfigured: Boolean = false,
    val securityConfig: SecurityConfig? = null,
    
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
    val isIncorrectPasscode: Boolean = false,
    val showRecoveryScreen: Boolean = false,
    val recoveryInputPhrase: String = "",
    val isIncorrectRecoveryPhrase: Boolean = false,
    val showRecoveryHint: Boolean = false,

    // Settings overlay
    val showSettings: Boolean = false,
    val isVerificationGateActive: Boolean = false,
    val verificationPasscodeInput: String = "",
    val isVerificationIncorrect: Boolean = false,

    // Setup Wizard State
    val showSetupWizard: Boolean = false,
    val setupStep: SetupStep = SetupStep.ENTER_PIN,
    val setupPin: String = "",
    val setupPinConfirm: String = "",
    val setupRecoveryPhrase: String = "",
    val setupRecoveryHint: String = "",
    val setupErrorMessage: String? = null
)

enum class SetupStep {
    ENTER_PIN,
    CONFIRM_PIN,
    RECOVERY_INFO,
    COMPLETED
}

class AppViewModel(private val repository: ConfigRepository) : ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        // Observe configuration from database
        viewModelScope.launch {
            repository.configFlow.collect { config ->
                val configured = config != null && config.isSecurityEnabled && config.passcodeHash.isNotBlank()
                _uiState.update {
                    it.copy(
                        securityConfig = config,
                        isSecurityConfigured = configured,
                        isAppLocked = configured // Lock immediately on start if security is enabled
                    )
                }
            }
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

    // --- Passcode Keys Keypad Handling ---

    fun onPasscodeKeyPress(char: Char) {
        _uiState.update { it.copy(isIncorrectPasscode = false) }
        val current = _uiState.value.inputPasscode
        if (current.length < 4) {
            val updated = current + char
            _uiState.update { it.copy(inputPasscode = updated) }
            
            if (updated.length == 4) {
                verifyPasscode(updated)
            }
        }
    }

    fun onDeletePasscodeChar() {
        _uiState.update { it.copy(isIncorrectPasscode = false) }
        val current = _uiState.value.inputPasscode
        if (current.isNotEmpty()) {
            _uiState.update { it.copy(inputPasscode = current.dropLast(1)) }
        }
    }

    private fun verifyPasscode(pin: String) {
        val config = _uiState.value.securityConfig
        if (config == null) {
            _uiState.update { it.copy(isAppLocked = false, inputPasscode = "") }
            return
        }

        val hashedInput = SecurityUtils.hashSha256(pin)
        if (hashedInput == config.passcodeHash) {
            _uiState.update {
                it.copy(
                    isAppLocked = false,
                    inputPasscode = "",
                    isIncorrectPasscode = false
                )
            }
        } else {
            // Visual feedback of error, and reset input
            _uiState.update {
                it.copy(
                    inputPasscode = "",
                    isIncorrectPasscode = true
                )
            }
        }
    }

    // --- Recovery Mechanism ---

    fun toggleRecoveryScreen(show: Boolean) {
        _uiState.update {
            it.copy(
                showRecoveryScreen = show,
                recoveryInputPhrase = "",
                isIncorrectRecoveryPhrase = false,
                showRecoveryHint = false
            )
        }
    }

    fun onRecoveryInputPhraseChange(value: String) {
        _uiState.update { it.copy(recoveryInputPhrase = value, isIncorrectRecoveryPhrase = false) }
    }

    fun toggleRecoveryHint() {
        _uiState.update { it.copy(showRecoveryHint = !_uiState.value.showRecoveryHint) }
    }

    private fun normalizeArabic(input: String): String {
        return input.trim()
            .replace("أ", "ا")
            .replace("إ", "ا")
            .replace("آ", "ا")
            .replace("ة", "ه")
            .replace("ى", "ي")
            .replace(Regex("\\s+"), " ")
    }

    fun verifyRecoveryPhraseAndUnlock() {
        val config = _uiState.value.securityConfig ?: return
        val rawPhrase = _uiState.value.recoveryInputPhrase
        if (rawPhrase.isBlank()) return

        val normalizedInput = normalizeArabic(rawPhrase)
        val hashedInput = SecurityUtils.hashSha256(normalizedInput)

        if (hashedInput == config.recoveryPhraseHash) {
            // Reset configurations, disable lock, and let them enter immediately
            viewModelScope.launch {
                val resetConfig = SecurityConfig(
                    id = 0,
                    isSecurityEnabled = false,
                    passcodeHash = "",
                    recoveryPhraseHash = "",
                    recoveryHint = ""
                )
                repository.saveConfig(resetConfig)
                _uiState.update {
                    it.copy(
                        isAppLocked = false,
                        showRecoveryScreen = false,
                        recoveryInputPhrase = "",
                        isIncorrectRecoveryPhrase = false,
                        showRecoveryHint = false,
                        showSettings = false
                    )
                }
            }
        } else {
            _uiState.update { it.copy(isIncorrectRecoveryPhrase = true) }
        }
    }

    // --- Settings / Verification Gate ---

    fun toggleSettings(show: Boolean) {
        val isConfigured = _uiState.value.isSecurityConfigured
        if (show && isConfigured) {
            // Open verification gate before altering settings
            _uiState.update {
                it.copy(
                    showSettings = false,
                    isVerificationGateActive = true,
                    verificationPasscodeInput = "",
                    isVerificationIncorrect = false
                )
            }
        } else if (show && !isConfigured) {
            // No security configured, direct access to Settings
            _uiState.update {
                it.copy(
                    showSettings = true,
                    isVerificationGateActive = false
                )
            }
        } else {
            // Closing Settings / Resetting gate
            _uiState.update {
                it.copy(
                    showSettings = false,
                    isVerificationGateActive = false,
                    verificationPasscodeInput = ""
                )
            }
        }
    }

    fun onVerificationGatePinInput(char: Char) {
        _uiState.update { it.copy(isVerificationIncorrect = false) }
        val current = _uiState.value.verificationPasscodeInput
        if (current.length < 4) {
            val updated = current + char
            _uiState.update { it.copy(verificationPasscodeInput = updated) }
            
            if (updated.length == 4) {
                val config = _uiState.value.securityConfig
                if (config != null) {
                    val hashed = SecurityUtils.hashSha256(updated)
                    if (hashed == config.passcodeHash) {
                        _uiState.update {
                            it.copy(
                                showSettings = true,
                                isVerificationGateActive = false,
                                verificationPasscodeInput = "",
                                isVerificationIncorrect = false
                            )
                        }
                    } else {
                        _uiState.update {
                            it.copy(
                                verificationPasscodeInput = "",
                                isVerificationIncorrect = true
                            )
                        }
                    }
                }
            }
        }
    }

    fun onDeleteVerificationGateChar() {
        _uiState.update { it.copy(isVerificationIncorrect = false) }
        val current = _uiState.value.verificationPasscodeInput
        if (current.isNotEmpty()) {
            _uiState.update { it.copy(verificationPasscodeInput = current.dropLast(1)) }
        }
    }

    fun closeGate() {
        _uiState.update {
            it.copy(
                isVerificationGateActive = false,
                verificationPasscodeInput = "",
                isVerificationIncorrect = false
            )
        }
    }

    // --- Security Toggle/Change and Setup Wizard ---

    fun onSecurityToggleChange(active: Boolean) {
        if (!active) {
            // Disabling security. But wait, we are ALREADY verified inside showSettings!
            // So we can disable directly safely.
            viewModelScope.launch {
                val resetConfig = SecurityConfig(
                    id = 0,
                    isSecurityEnabled = false,
                    passcodeHash = "",
                    recoveryPhraseHash = "",
                    recoveryHint = ""
                )
                repository.saveConfig(resetConfig)
                _uiState.update {
                    it.copy(
                        isSecurityConfigured = false,
                        showSetupWizard = false
                    )
                }
            }
        } else {
            // Enabling security. Start Setup Wizard
            _uiState.update {
                it.copy(
                    showSetupWizard = true,
                    setupStep = SetupStep.ENTER_PIN,
                    setupPin = "",
                    setupPinConfirm = "",
                    setupRecoveryPhrase = "",
                    setupRecoveryHint = "",
                    setupErrorMessage = null
                )
            }
        }
    }

    fun closeSetupWizard() {
        _uiState.update {
            it.copy(
                showSetupWizard = false
            )
        }
    }

    fun onSetupPinEntered(pin: String) {
        if (pin.length != 4 || !pin.all { it.isDigit() }) {
            _uiState.update { it.copy(setupErrorMessage = "يجب إدخال 4 أرقام عددية") }
            return
        }
        _uiState.update {
            it.copy(
                setupPin = pin,
                setupStep = SetupStep.CONFIRM_PIN,
                setupErrorMessage = null
            )
        }
    }

    fun onSetupPinConfirm(pinConfirm: String) {
        val originalPin = _uiState.value.setupPin
        if (pinConfirm != originalPin) {
            _uiState.update { it.copy(setupErrorMessage = "الأرقام غير متطابقة") }
            return
        }
        _uiState.update {
            it.copy(
                setupPinConfirm = pinConfirm,
                setupStep = SetupStep.RECOVERY_INFO,
                setupErrorMessage = null
            )
        }
    }

    fun onSetupRecoverySaved(phrase: String, hint: String) {
        if (phrase.isBlank()) {
            _uiState.update { it.copy(setupErrorMessage = "عبارة الاسترداد السري مطلوبة ومهمة") }
            return
        }
        
        viewModelScope.launch {
            val normalizedPhrase = normalizeArabic(phrase)
            val config = SecurityConfig(
                id = 0,
                isSecurityEnabled = true,
                passcodeHash = SecurityUtils.hashSha256(_uiState.value.setupPin),
                recoveryPhraseHash = SecurityUtils.hashSha256(normalizedPhrase),
                recoveryHint = hint.trim()
            )
            repository.saveConfig(config)
            _uiState.update {
                it.copy(
                    isSecurityConfigured = true,
                    setupStep = SetupStep.COMPLETED,
                    showSetupWizard = false,
                    setupErrorMessage = null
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
