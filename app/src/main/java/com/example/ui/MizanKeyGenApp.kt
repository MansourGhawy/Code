package com.example.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardBackspace
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.ui.theme.MizanNavyDark
import com.example.ui.theme.MizanNavyPrimary
import com.example.ui.theme.MizanGoldAccent
import com.example.ui.theme.MizanOliveAccent
import com.example.ui.theme.MizanBackgroundLight
import com.example.ui.theme.MizanSurfaceLight
import com.example.ui.theme.MizanTextDark
import com.example.ui.theme.MizanTextLight
import com.example.ui.theme.MizanSoftGreen
import com.example.ui.theme.MizanSoftGray
import com.example.ui.theme.MizanDarkBackground
import com.example.ui.theme.MizanDarkSurface
import com.example.ui.theme.MizanDarkInput
import com.example.ui.theme.MizanGoldGlow
import com.example.viewmodel.AppViewModel
import com.example.viewmodel.SetupStep
import com.example.viewmodel.UiState
import com.example.viewmodel.ActivationType

@Composable
fun MizanKeyGenApp(viewModel: AppViewModel) {
    val state by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    // Force Arabic RTL layout direction for pristine Arabized branding and typography alignment
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Box(modifier = Modifier.fillMaxSize()) {
            
            // --- MAIN GENERATION WORKSPACE (Light Premium Theme) ---
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color(0xFFF0F4F4)
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    
                    // 1. Minimalist Header Row (Raised to top, clean, no bulky banner)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 520.dp)
                            .padding(top = 24.dp, bottom = 16.dp, start = 20.dp, end = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "منظومة التفعيل الدائم 💎",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = MizanNavyPrimary
                        )

                        IconButton(
                            onClick = { viewModel.toggleSettings(true) },
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = Color.White
                            ),
                            modifier = Modifier
                                .size(40.dp)
                                .shadow(2.dp, CircleShape)
                                .testTag("settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Settings,
                                contentDescription = "الإعدادات ضبط الأمان",
                                tint = MizanNavyPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // 2. Main Generation Controls Workspace Panel
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 520.dp)
                            .padding(horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        
                        // Workspace Card (Keep only inputs and main trigger button)
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = MizanSurfaceLight),
                            shape = RoundedCornerShape(24.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(20.dp)
                            ) {
                                // OutlinedTextField for entering Device ID
                                OutlinedTextField(
                                    value = state.deviceIdInput,
                                    onValueChange = { viewModel.onDeviceIdChange(it) },
                                    placeholder = {
                                        Text(
                                            text = "أدخل رمز العميل الطويل (مثال: MZ-A78CD29B-E91EF2B9)",
                                            fontSize = 13.sp,
                                            color = MizanTextDark.copy(alpha = 0.4f)
                                        )
                                    },
                                    singleLine = true,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("device_id_input"),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = MizanNavyPrimary,
                                        unfocusedBorderColor = MizanSoftGray,
                                        focusedContainerColor = Color.Transparent,
                                        unfocusedContainerColor = Color.Transparent,
                                        focusedTextColor = MizanTextDark,
                                        unfocusedTextColor = MizanTextDark
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                // Generate Activation Button with Glowing Blue/Neon Tint
                                Button(
                                    onClick = { 
                                        viewModel.generateActivationKeys() 
                                    },
                                    enabled = state.deviceIdInput.length >= 5,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .shadow(8.dp, RoundedCornerShape(12.dp))
                                        .testTag("generate_button"),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MizanNavyPrimary,
                                        disabledContainerColor = MizanNavyPrimary.copy(alpha = 0.45f),
                                        contentColor = MizanTextLight,
                                        disabledContentColor = MizanTextLight.copy(alpha = 0.7f)
                                    )
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.FlashOn,
                                            contentDescription = "برق",
                                            tint = MizanGoldAccent
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "توليد مفتاح التفعيل ⚡",
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // 3. GENERATED CODES CONTAINER SECTION
                        AnimatedVisibility(
                            visible = state.generatedKey.isNotBlank(),
                            enter = fadeIn() + slideInVertically(initialOffsetY = { 60 }),
                            exit = fadeOut() + slideOutVertically(targetOffsetY = { 60 })
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "مفتاح التفعيل المتولد بنجاح:",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MizanNavyPrimary,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )

                                // Beautiful, high contrast Result design (Permanent only)
                                KeyResultCard(
                                    title = "كود التفعيل الدائم المتولد (يبدأ بـ ACT-P)",
                                    keyText = state.generatedKey,
                                    tag = "copy_key_btn",
                                    onCopy = {
                                        copyToClipboard(context, state.generatedKey)
                                        viewModel.triggerCopyFeedback("الدائم")
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))
                }
            }

            // --- GLOBAL FLOATING NOTIFICATION (COPY CONFIRMATION) ---
            AnimatedVisibility(
                visible = state.showCopyFeedback,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 30.dp),
                enter = fadeIn() + slideInVertically(initialOffsetY = { 40 }),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { 40 })
            ) {
                Card(
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = MizanOliveAccent),
                    modifier = Modifier.shadow(16.dp, CircleShape)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "تم نسخ كود التفعيل (${state.copiedKeyType}) بنجاح! ⚡",
                            color = Color.White,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // --- FULLSCREEN LOCK SCREEN OVERLAY (Premium Sophisticated Dark Theme) ---
            AnimatedVisibility(
                visible = state.isAppLocked,
                modifier = Modifier.fillMaxSize(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                // Prevent exiting locked app with system Back button
                BackHandler { /* Do nothing - Secure Shield is active */ }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MizanDarkBackground)
                ) {
                    AnimatedVisibility(
                        visible = !state.showRecoveryScreen,
                        modifier = Modifier.fillMaxSize(),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        PasscodeEntryWorkspace(
                            state = state,
                            onKeyPress = { viewModel.onPasscodeKeyPress(it) },
                            onDelete = { viewModel.onDeletePasscodeChar() },
                            onForgotPinClick = { viewModel.toggleRecoveryScreen(true) }
                        )
                    }

                    AnimatedVisibility(
                        visible = state.showRecoveryScreen,
                        modifier = Modifier.fillMaxSize(),
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        RecoveryWorkspace(
                            state = state,
                            onPhraseChange = { viewModel.onRecoveryInputPhraseChange(it) },
                            onTriggerHint = { viewModel.toggleRecoveryHint() },
                            onSubmit = { viewModel.verifyRecoveryPhraseAndUnlock() },
                            onClose = { viewModel.toggleRecoveryScreen(false) }
                        )
                    }
                }
            }

            // --- VERIFICATION GATE DIALOG OVERLAY (Security confirmation before settings alteration) ---
            if (state.isVerificationGateActive) {
                Dialog(
                    onDismissRequest = { viewModel.closeGate() },
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.82f))
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 420.dp)
                                    .shadow(24.dp, RoundedCornerShape(24.dp))
                                    .background(MizanDarkSurface, RoundedCornerShape(24.dp))
                                    .border(1.dp, MizanGoldAccent.copy(alpha = 0.25f), RoundedCornerShape(24.dp))
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "بوابة التحقق الأمني 🔒",
                                        color = MizanGoldAccent,
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    IconButton(
                                        onClick = { viewModel.closeGate() },
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = Color.White.copy(alpha = 0.05f)
                                        ),
                                        modifier = Modifier.size(36.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "إغلاق",
                                            tint = Color.White.copy(alpha = 0.6f),
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = "الرجاء إدخال رمز الأمان الحالي المكون من 4 أرقام للمطور للسماح بتعديل خيارات الحماية والتنبيهات.",
                                    color = Color.White.copy(alpha = 0.7f),
                                    fontSize = 13.sp,
                                    lineHeight = 22.sp,
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                // Indicator Dots representing typed passcode entries
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    for (i in 0 until 4) {
                                        val entered = state.verificationPasscodeInput.length > i
                                        Box(
                                            modifier = Modifier
                                                .size(14.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (entered) MizanGoldAccent else Color.White.copy(
                                                        alpha = 0.15f
                                                    )
                                                )
                                                .border(
                                                    1.dp,
                                                    if (entered) MizanGoldAccent else Color.White.copy(
                                                        alpha = 0.3f
                                                    ),
                                                    CircleShape
                                                )
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(8.dp))

                                if (state.isVerificationIncorrect) {
                                    Text(
                                        text = "الرمز الذي أدخلته غير صحيح. حاول مجدداً.",
                                        color = Color.Red,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(24.dp))

                                // Minimal Dark Keypad
                                CompactNumericKeypad(
                                    onKeyPress = { viewModel.onVerificationGatePinInput(it) },
                                    onDelete = { viewModel.onDeleteVerificationGateChar() }
                                )
                            }
                        }
                    }
                }
            }

            // --- SETTINGS CONTROLS PANEL DIRECT OVERLAY (White/Navy Luxury Sheet) ---
            AnimatedVisibility(
                visible = state.showSettings,
                enter = fadeIn() + slideInVertically(initialOffsetY = { it }),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { it }),
                modifier = Modifier.fillMaxSize()
            ) {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MizanBackgroundLight,
                    topBar = {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MizanNavyPrimary)
                                .padding(top = 16.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { viewModel.toggleSettings(false) },
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = Color.White.copy(alpha = 0.15f)
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Default.KeyboardBackspace,
                                    contentDescription = "الرجوع للمولد الرئيسي",
                                    tint = MizanGoldAccent
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Text(
                                text = "إعدادات الأمان وقفل التطبيق 🔐",
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = MizanTextLight
                            )
                        }
                    }
                ) { settingsPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(settingsPadding)
                            .padding(24.dp)
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 500.dp),
                            verticalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            
                            // Security Warning and Configuration Info Card
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MizanSurfaceLight),
                                shape = RoundedCornerShape(16.dp),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp)
                                ) {
                                    Text(
                                        text = "المطور المهندس منصور قطينه 🔑",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = MizanNavyPrimary
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "إن تنشيط قفل التطبيق يمنع المتطفلين والعملاء من توليد أكواد تفعيل غير مصرح بها في حال وصولهم لهاتفك الشخصي مؤقتاً.",
                                        fontSize = 12.sp,
                                        color = MizanTextDark.copy(alpha = 0.65f),
                                        lineHeight = 20.sp
                                    )
                                }
                            }

                            // Interactive Toggle Card for Enabling PIN lock
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = MizanSurfaceLight),
                                border = if (state.isSecurityConfigured) borderStroke(MizanNavyPrimary.copy(alpha = 0.15f)) else null,
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(20.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = if (state.isSecurityConfigured) Icons.Default.Lock else Icons.Default.LockOpen,
                                            contentDescription = "أمان وقفل الرمز",
                                            tint = if (state.isSecurityConfigured) MizanNavyPrimary else Color.Gray,
                                            modifier = Modifier.size(26.dp)
                                        )
                                        Spacer(modifier = Modifier.width(14.dp))
                                        Column {
                                            Text(
                                                text = "قفل التحقق من الهوية (PIN Code)",
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MizanTextDark
                                            )
                                            Text(
                                                text = if (state.isSecurityConfigured) "نشط ومؤمن بالكامل" else "معطل وغير مفعل حالياً",
                                                fontSize = 11.sp,
                                                color = if (state.isSecurityConfigured) MizanSoftGreen else Color.Gray,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }

                                    Switch(
                                        checked = state.isSecurityConfigured,
                                        onCheckedChange = { viewModel.onSecurityToggleChange(it) },
                                        colors = SwitchDefaults.colors(
                                            checkedThumbColor = Color.White,
                                            checkedTrackColor = MizanNavyPrimary,
                                            uncheckedThumbColor = MizanSoftGray,
                                            uncheckedTrackColor = Color.LightGray.copy(alpha = 0.3f)
                                        ),
                                        modifier = Modifier.testTag("security_toggle_switch")
                                    )
                                }
                            }

                            // Stored metadata parameters summary layout inside settings Card
                            if (state.isSecurityConfigured && state.securityConfig != null) {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    colors = CardDefaults.cardColors(containerColor = MizanSurfaceLight),
                                    shape = RoundedCornerShape(16.dp)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(20.dp),
                                        verticalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Text(
                                            text = "بيانات استرداد القفل النشط:",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MizanNavyPrimary
                                        )

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "تلميح الذاكرة السري:",
                                                fontSize = 12.sp,
                                                color = MizanTextDark.copy(alpha = 0.6f)
                                            )
                                            val hintText = if (state.securityConfig?.recoveryHint.isNullOrBlank()) "غير محدد" else state.securityConfig?.recoveryHint ?: "غير محدد"
                                            Text(
                                                text = hintText,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MizanGoldAccent
                                            )
                                        }

                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text(
                                                text = "حالة تشفير عبارة الطوارئ:",
                                                fontSize = 12.sp,
                                                color = MizanTextDark.copy(alpha = 0.6f)
                                            )
                                            Text(
                                                text = "مؤمنة بهاش SHA-256 محلياً",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MizanSoftGreen
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // --- SETUP SECURITY WIZARD OVERLAY DIALOG (Step-by-step custom wizard layout) ---
            if (state.showSetupWizard) {
                Dialog(
                    onDismissRequest = { viewModel.closeSetupWizard() },
                    properties = DialogProperties(usePlatformDefaultWidth = false)
                ) {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.82f))
                                .padding(20.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .widthIn(max = 440.dp)
                                    .shadow(24.dp, RoundedCornerShape(20.dp))
                                    .background(MizanSurfaceLight, RoundedCornerShape(20.dp))
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "معالج إعداد رمز الحماية 🔐",
                                        fontSize = 17.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MizanNavyPrimary
                                    )
                                    IconButton(
                                        onClick = { viewModel.closeSetupWizard() }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "إغلاق المعالج",
                                            tint = MizanTextDark.copy(alpha = 0.5f)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                when (state.setupStep) {
                                    SetupStep.ENTER_PIN -> {
                                        SetupPinForm(
                                            title = "الخطوة 1: أدخل رمز أمان مكون من 4 أرقام",
                                            description = "اختر رمز قفل قوي وسهل التذكر بالنسبة لك لمنع العبث.",
                                            errorMessage = state.setupErrorMessage,
                                            onSubmit = { viewModel.onSetupPinEntered(it) }
                                        )
                                    }
                                    SetupStep.CONFIRM_PIN -> {
                                        SetupPinForm(
                                            title = "الخطوة 2: تأكيد رمز الدخول PIN",
                                            description = "أعد كتابة الرمز المكون من 4 أرقام الذي اخترته تماماً للتأكيد.",
                                            errorMessage = state.setupErrorMessage,
                                            onSubmit = { viewModel.onSetupPinConfirm(it) }
                                        )
                                    }
                                    SetupStep.RECOVERY_INFO -> {
                                        SetupRecoveryDetailsForm(
                                            errorMessage = state.setupErrorMessage,
                                            onSubmit = { phrase, hint -> viewModel.onSetupRecoverySaved(phrase, hint) }
                                        )
                                    }
                                    SetupStep.COMPLETED -> {
                                        // Auto-closes upon success triggered in ViewModel state sequence
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// --- REUSABLE CARD WRAPPERS FOR KEYGEN RESULTS ---

@Composable
fun KeyResultCard(
    title: String,
    keyText: String,
    tag: String,
    onCopy: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MizanNavyPrimary.copy(alpha = 0.05f)),
        shape = RoundedCornerShape(24.dp),
        border = borderStroke(MizanNavyPrimary.copy(alpha = 0.15f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MizanNavyPrimary.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Activation Key Display and Clipboard trigger
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Key text badge box
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .border(1.dp, MizanNavyPrimary.copy(alpha = 0.08f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 20.dp, vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = keyText,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = MizanNavyPrimary,
                        letterSpacing = 1.sp,
                        textAlign = TextAlign.Center
                    )
                }

                // Copy button
                IconButton(
                    onClick = onCopy,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = Color.White,
                        contentColor = MizanNavyPrimary
                    ),
                    modifier = Modifier
                        .size(46.dp)
                        .shadow(2.dp, RoundedCornerShape(12.dp))
                        .clip(RoundedCornerShape(12.dp))
                        .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(12.dp))
                        .testTag(tag)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "نسخ الكود",
                        modifier = Modifier.size(18.dp),
                        tint = MizanNavyPrimary
                    )
                }
            }
        }
    }
}

// --- SUB-WIDGET COMPONENTS: PASSCODE SCREEN & KEYPAD (Pristine Dark Theme) ---

@Composable
fun PasscodeEntryWorkspace(
    state: UiState,
    onKeyPress: (Char) -> Unit,
    onDelete: () -> Unit,
    onForgotPinClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Shield-and-Lock Secure Emblem
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(MizanNavyPrimary.copy(alpha = 0.35f))
                    .border(2.dp, MizanGoldAccent, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "أمان مغلق",
                    tint = MizanGoldAccent,
                    modifier = Modifier.size(36.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "رمز حماية المطور منصور قطينه 🔑",
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "المنظومة مقفلة بشكل آمن بالكامل. أدخل رمز التفعيل ذو الـ 4 أرقام للمتابعة.",
                color = Color.White.copy(alpha = 0.5f),
                fontSize = 11.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 24.dp),
                lineHeight = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Custom PIN Indicator Dots representing progress input
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                for (i in 0 until 4) {
                    val filled = state.inputPasscode.length > i
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(if (filled) MizanGoldAccent else Color.White.copy(alpha = 0.1f))
                            .border(
                                1.dp,
                                if (filled) MizanGoldAccent else Color.White.copy(alpha = 0.25f),
                                CircleShape
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Soft-red highlighted error alert
            if (state.isIncorrectPasscode) {
                Text(
                    text = "رمز الأمان المدخل غير مطابق للهاش. حاول مجدداً.",
                    color = Color.Red,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // Large Premium Keypad layout
        CompactNumericKeypad(
            onKeyPress = onKeyPress,
            onDelete = onDelete
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Forgot PIN text anchor
        TextButton(
            onClick = onForgotPinClick,
            colors = ButtonDefaults.textButtonColors(contentColor = MizanGoldAccent),
            modifier = Modifier.testTag("forgot_pin_trigger")
        ) {
            Text(
                text = "نسيت رمز المرور؟ (منظومة الاسترداد للطوارئ) 📡",
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = MizanGoldAccent
            )
        }
    }
}

// --- SUB-WIDGET COMPONENTS: RECOVERY VIEW ---

@Composable
fun RecoveryWorkspace(
    state: UiState,
    onPhraseChange: (String) -> Unit,
    onTriggerHint: () -> Unit,
    onSubmit: () -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "منظومة استرداد الأمان 📡",
                color = MizanGoldAccent,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )

            IconButton(
                onClick = onClose,
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color.White.copy(alpha = 0.05f)
                ),
                modifier = Modifier.testTag("close_recovery_btn")
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "إلغلاق واسترجاع الشاشة",
                    tint = Color.White.copy(alpha = 0.6f)
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MizanDarkSurface),
            border = borderStroke(MizanGoldAccent.copy(alpha = 0.2f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(18.dp)
            ) {
                Text(
                    text = "استرجاع الحماية والتحكم",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "عند نسيان الرمز، أدخل عبارة الاسترداد السري التي قمت بحفظها لإعادة تعيين الحماية وإلغاء قفل التطبيق فوراً.",
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.6f)
                )
            }
        }

        // OutlinedTextField for Input of the Recovery Phrase
        Column(modifier = Modifier.fillMaxWidth()) {
            OutlinedTextField(
                value = state.recoveryInputPhrase,
                onValueChange = onPhraseChange,
                placeholder = {
                    Text(
                        text = "أدخل عبارة الاسترداد السري (مثال: فاطمة)",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.35f)
                    )
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("recovery_phrase_input"),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MizanGoldAccent,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.15f),
                    focusedContainerColor = MizanDarkInput,
                    unfocusedContainerColor = MizanDarkInput,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // --- Luminous Interactive Golden bulb 💡 button "عرض التلميح المساعد ليتذكر العبارة" ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.05f))
                    .clickable { onTriggerHint() }
                    .padding(horizontal = 14.dp, vertical = 10.dp)
                    .testTag("trigger_hint_button"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = "مصباح المساعدة",
                    tint = MizanGoldGlow,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "عرض التلميح المساعد ليتذكر العبارة 💡",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MizanGoldAccent
                )
            }

            // High contrast displaying of the recovery hint above the dark background
            AnimatedVisibility(visible = state.showRecoveryHint) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(MizanGoldAccent.copy(alpha = 0.15f))
                        .border(1.dp, MizanGoldAccent.copy(alpha = 0.3f), RoundedCornerShape(10.dp))
                        .padding(14.dp)
                ) {
                    Text(
                        text = "💡 التلميح المساعد: ${state.securityConfig?.recoveryHint?.ifBlank { "لم تقم بتحديد تلميح" } ?: "لم تقم بتحديد تلميح"}",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        lineHeight = 18.sp
                    )
                }
            }
        }

        if (state.isIncorrectRecoveryPhrase) {
            Text(
                text = "عبارة الاسترداد السري المدخلة غير صحيحة.",
                color = Color.Red,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Start)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onSubmit,
            enabled = state.recoveryInputPhrase.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .shadow(12.dp, RoundedCornerShape(12.dp))
                .testTag("submit_recovery_btn"),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MizanGoldAccent,
                disabledContainerColor = MizanGoldAccent.copy(alpha = 0.4f),
                contentColor = MizanNavyDark,
                disabledContentColor = MizanNavyDark.copy(alpha = 0.6f)
            )
        ) {
            Text(
                text = "التحقق وإعادة ضبط الأمان ⚡",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// --- COMPACT NUMERIC KEYPAD COMPONENT (Shared global utility component) ---

@Composable
fun CompactNumericKeypad(
    onKeyPress: (Char) -> Unit,
    onDelete: () -> Unit
) {
    Column(
        modifier = Modifier
            .widthIn(max = 280.dp)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        val keys = listOf(
            listOf('1', '2', '3'),
            listOf('4', '5', '6'),
            listOf('7', '8', '9')
        )

        for (row in keys) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                for (key in row) {
                    KeypadDigitButton(
                        text = key.toString(),
                        onClick = { onKeyPress(key) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Specific Bottom Row matching the structural constraints:
        // Column 1 (Left): Completely Empty Spacer
        // Column 2 (Center): Zero digit button "0"
        // Column 3 (Right): Delete action button "حذف"
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Left Empty Spacer
            Spacer(modifier = Modifier.weight(1f).height(56.dp))

            // Center "0" Button
            KeypadDigitButton(
                text = "0",
                onClick = { onKeyPress('0') },
                modifier = Modifier.weight(1f)
            )

            // Right "Delete"/ "حذف" Button
            KeypadDigitButton(
                text = "حذف",
                onClick = onDelete,
                isAction = true,
                modifier = Modifier.weight(1f).testTag("delete_key")
            )
        }
    }
}

@Composable
fun KeypadDigitButton(
    text: String,
    onClick: () -> Unit,
    isAction: Boolean = false,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1.24f)
            .clip(RoundedCornerShape(40.dp))
            .background(
                if (isAction) Color.White.copy(alpha = 0.08f) else Color.White.copy(alpha = 0.12f)
            )
            .border(
                1.dp,
                if (isAction) Color.White.copy(alpha = 0.15f) else Color.White.copy(alpha = 0.25f),
                RoundedCornerShape(40.dp)
            )
            .clickable { onClick() }
            .sizeIn(minWidth = 56.dp, minHeight = 48.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isAction) MizanGoldAccent else Color.White,
            fontSize = if (isAction) 13.sp else 21.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}

// --- SUB-WIDGET COMPONENTS: SETUP WIZARD SCREENS ---

@Composable
fun SetupPinForm(
    title: String,
    description: String,
    errorMessage: String?,
    onSubmit: (String) -> Unit
) {
    var code by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MizanNavyPrimary,
            textAlign = TextAlign.Center
        )

        Text(
            text = description,
            fontSize = 11.sp,
            color = MizanTextDark.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = code,
            onValueChange = { input ->
                if (input.length <= 4 && input.all { it.isDigit() }) {
                    code = input
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            modifier = Modifier
                .width(160.dp)
                .testTag("pin_setup_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MizanNavyPrimary,
                unfocusedBorderColor = MizanSoftGray,
                focusedContainerColor = MizanBackgroundLight,
                unfocusedContainerColor = MizanBackgroundLight
            ),
            shape = RoundedCornerShape(12.dp),
            textStyle = MaterialTheme.typography.titleLarge.copy(
                textAlign = TextAlign.Center,
                letterSpacing = 12.sp
            )
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = { onSubmit(code) },
            enabled = code.length == 4,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("setup_pin_submit"),
            colors = ButtonDefaults.buttonColors(containerColor = MizanNavyPrimary),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(text = "متابعة الخطوة التالية ⚡", fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
fun SetupRecoveryDetailsForm(
    errorMessage: String?,
    onSubmit: (String, String) -> Unit
) {
    var phrase by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "الخطوة الأخيرة: طوارئ الاسترداد",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = MizanNavyPrimary,
            textAlign = TextAlign.Center
        )

        Text(
            text = "قم بكتابة عبارة استرداد تضمن استعادة الهاتف عند نسيان الرمز (مثال: فاطمة). واكتب تلميحاً يذكرك بها.",
            fontSize = 11.sp,
            color = MizanTextDark.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            lineHeight = 18.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        OutlinedTextField(
            value = phrase,
            onValueChange = { phrase = it },
            placeholder = { Text("أدخل عبارة الاسترداد السري (مثال: فاطمة)", fontSize = 12.sp) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("setup_recovery_phrase_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MizanNavyPrimary,
                unfocusedBorderColor = MizanSoftGray,
                focusedContainerColor = MizanBackgroundLight,
                unfocusedContainerColor = MizanBackgroundLight
            ),
            shape = RoundedCornerShape(10.dp)
        )

        OutlinedTextField(
            value = hint,
            onValueChange = { hint = it },
            placeholder = { Text("أدخل تلميحاً مساعداً ليتذكر العبارة (مثال: اسم الزوجة)", fontSize = 12.sp) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("setup_recovery_hint_input"),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MizanNavyPrimary,
                unfocusedBorderColor = MizanSoftGray,
                focusedContainerColor = MizanBackgroundLight,
                unfocusedContainerColor = MizanBackgroundLight
            ),
            shape = RoundedCornerShape(10.dp)
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = Color.Red,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { onSubmit(phrase, hint) },
            enabled = phrase.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("setup_recovery_submit"),
            colors = ButtonDefaults.buttonColors(containerColor = MizanNavyPrimary),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(text = "تنشيط وإغلاق معالج الأمان ⚡", fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

// --- HELPER WRAPPERS TO PREVENT DEPRECATED API CALLS OR OUTMODED SYNTAX ---

@Composable
fun borderStroke(color: Color) = androidx.compose.foundation.BorderStroke(1.dp, color)

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Mizan Al-Dar Activation Code", text)
    clipboard.setPrimaryClip(clip)
}
