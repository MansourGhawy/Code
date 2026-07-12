package com.example.security

import java.nio.charset.StandardCharsets
import java.security.MessageDigest

object SecurityUtils {
    private const val MASK_KEY: Byte = 0x5C

    // Obfuscated bytes of "MizanAlDarSecureSalt2026_Mansour" XORed with 0x5C.
    private val OBFUSCATED_SALT = byteArrayOf(
        0x11, 0x35, 0x26, 0x3D, 0x32, 0x1D, 0x30, 0x18, 0x3D, 0x2E,
        0x0F, 0x39, 0x3F, 0x29, 0x2E, 0x39, 0x0F, 0x3D, 0x30, 0x28,
        0x6E, 0x6C, 0x6E, 0x6A, 0x03, 0x11, 0x3D, 0x32, 0x2F, 0x33,
        0x29, 0x2E
    )

    /**
     * Decrypts the obfuscated salt from memory only when needed, then forgets it.
     */
    fun getSalt(): String {
        val resultBytes = ByteArray(OBFUSCATED_SALT.size)
        for (i in OBFUSCATED_SALT.indices) {
            resultBytes[i] = (OBFUSCATED_SALT[i].toInt() xor MASK_KEY.toInt()).toByte()
        }
        val saltStr = String(resultBytes, StandardCharsets.UTF_8)
        // Overwrite temp array immediately
        resultBytes.fill(0)
        return saltStr
    }

    /**
     * Hashes any string using SHA-256 for passcode verification and security checks.
     */
    fun hashSha256(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(input.toByteArray(StandardCharsets.UTF_8))
        return hashBytes.joinToString("") { "%02X".format(it) }
    }

    /**
     * Generates standard ACT-XXXX-XXXX key from device ID using first 8 chars of hash.
     */
    fun generateStandardKey(deviceId: String): String {
        val hash = calculateHash(deviceId) ?: return ""
        val part1 = hash.substring(0, 4)
        val part2 = hash.substring(4, 8)
        return "ACT-$part1-$part2"
    }

    /**
     * Generates extended ACT-XXXX-XXXX-XXXX key from device ID using first 12 chars of hash.
     */
    fun generateExtendedKey(deviceId: String): String {
        val hash = calculateHash(deviceId) ?: return ""
        val part1 = hash.substring(0, 4)
        val part2 = hash.substring(4, 8)
        val part3 = hash.substring(8, 12)
        return "ACT-$part1-$part2-$part3"
    }

    /**
     * Generates permanent key: ACT-P-[first 8 chars of hash of (permPart + salt)]
     */
    fun generatePermanentKey(deviceId: String): String {
        if (deviceId.isBlank()) return ""
        val cleaned = deviceId.uppercase().replace("MZ-", "").replace("MZ", "").replace("-", "").trim()
        val permPart = if (cleaned.length >= 8) cleaned.takeLast(8) else cleaned
        val salt = getSalt()
        val merged = permPart + salt
        val hash = hashSha256(merged).uppercase()
        val first8 = hash.take(8)
        return "ACT-P-$first8"
    }

    private fun calculateHash(deviceId: String): String? {
        if (deviceId.isBlank()) return null
        // 1. Clean the Device ID (strip dashes, uppercase)
        val cleanedDevice = deviceId.replace("-", "").trim().uppercase()
        // 2. Unpack the secret salt securely in RAM
        val salt = getSalt()
        // 3. Merged text
        val merged = cleanedDevice + salt
        // 4. SHA-256 Hash
        val hash = hashSha256(merged).uppercase()
        
        // Return hash to generate standard or extended key
        return hash
    }

    /**
     * Checks if the device is rooted by verifying common root binaries.
     */
    fun isRooted(): Boolean {
        val paths = arrayOf(
            "/system/app/Superuser.apk",
            "/sbin/su",
            "/system/bin/su",
            "/system/xbin/su",
            "/data/local/xbin/su",
            "/data/local/bin/su",
            "/system/sd/xbin/su",
            "/system/bin/failsafe/su",
            "/data/local/su"
        )
        for (path in paths) {
            if (java.io.File(path).exists()) return true
        }

        var process: Process? = null
        return try {
            process = Runtime.getRuntime().exec(arrayOf("which", "su"))
            val reader = java.io.BufferedReader(java.io.InputStreamReader(process.inputStream))
            reader.readLine() != null
        } catch (t: Throwable) {
            false
        } finally {
            process?.destroy()
        }
    }

    /**
     * Checks if a debugger is actively attached to the application process.
     */
    fun isDebuggerAttached(): Boolean {
        return android.os.Debug.isDebuggerConnected() || android.os.Debug.waitingForDebugger()
    }

    /**
     * Checks if the application runs in an insecure compromised environment.
     */
    fun isEnvironmentCompromised(): Boolean {
        return isRooted() || isDebuggerAttached()
    }
}

