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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.ui.res.painterResource
import com.example.R
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MizanNavyDark
import com.example.ui.theme.MizanNavyPrimary
import com.example.ui.theme.MizanGoldAccent
import com.example.ui.theme.MizanOliveAccent
import com.example.ui.theme.MizanSurfaceLight
import com.example.ui.theme.MizanTextDark
import com.example.ui.theme.MizanTextLight
import com.example.ui.theme.MizanSoftGray
import com.example.ui.theme.MizanDarkBackground
import com.example.ui.theme.MizanDarkSurface
import com.example.ui.theme.MizanDarkInput
import com.example.ui.theme.MizanGoldGlow
import com.example.viewmodel.AppViewModel
import com.example.viewmodel.UiState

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
                    
                    Spacer(modifier = Modifier.height(32.dp))

                    // Title Header
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 520.dp)
                            .padding(horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "منظومة التفعيل الدائم 💎",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = MizanNavyPrimary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "الدفتر الذكي برو",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            color = MizanNavyPrimary.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    // 2. Main Generation Controls Workspace Panel
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 520.dp)
                            .padding(horizontal = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        
                        // Workspace Card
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

                                // Generate Activation Button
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
                                    Text(
                                        text = "توليد مفتاح التفعيل ⚡",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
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
                                    text = "مفتاح التفعيل الدائم المتولد بنجاح:",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MizanNavyPrimary,
                                    modifier = Modifier.padding(horizontal = 4.dp)
                                )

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

            // --- FULLSCREEN LOCK SCREEN OVERLAY (Permanent Master Security Cipher) ---
            AnimatedVisibility(
                visible = state.isAppLocked && !state.isEnvironmentCompromised,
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
                    PasscodeEntryWorkspace(
                        state = state,
                        onPasscodeChange = { viewModel.onPasscodeChange(it) },
                        onSubmit = { viewModel.verifyPasscode() }
                    )
                }
            }

            // --- FULLSCREEN SECURITY COMPROMISED SHIELD (Anti-Hack / Anti-Root Detection Active) ---
            AnimatedVisibility(
                visible = state.isEnvironmentCompromised,
                modifier = Modifier.fillMaxSize(),
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                // Block hacker from bypassing using standard system buttons
                BackHandler { /* Active Security Shield Bypass Intercepted */ }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MizanDarkBackground)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .size(90.dp)
                                .clip(CircleShape)
                                .background(Color.Red.copy(alpha = 0.15f))
                                .border(2.dp, Color.Red, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Lock,
                                contentDescription = "تنبيه الحماية",
                                tint = Color.Red,
                                modifier = Modifier.size(40.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Text(
                            text = "تم تنشيط درع الحماية 🛡️",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "تم رصد بيئة تشغيل غير آمنة!",
                            color = Color.Red,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "تم تفعيل الإغلاق الأمني التلقائي للتطبيق لوجود صلاحيات روت (Root) أو اتصال بمصحح أخطاء نشط (Debugger). هذا الإجراء يمنع محاولات سحب كود التطبيق أو تفكيكه أو تعديله بالذاكرة.",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 13.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 22.sp,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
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

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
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
                        painter = painterResource(id = R.drawable.ic_copy),
                        contentDescription = "نسخ الكود",
                        modifier = Modifier.size(18.dp),
                        tint = MizanNavyPrimary
                    )
                }
            }
        }
    }
}

// --- SUB-WIDGET COMPONENTS: PASSCODE SCREEN (Pristine Dark Theme) ---

@Composable
fun PasscodeEntryWorkspace(
    state: UiState,
    onPasscodeChange: (String) -> Unit,
    onSubmit: () -> Unit
) {
    var passwordVisible by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(28.dp))

        // Shield-and-Lock Secure Emblem
        Box(
            modifier = Modifier
                .size(90.dp)
                .clip(CircleShape)
                .background(MizanNavyPrimary.copy(alpha = 0.35f))
                .border(2.dp, MizanGoldAccent, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Lock,
                contentDescription = "قفل الأمان",
                tint = MizanGoldAccent,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "الدفتر الذكي برو 🛡️",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "نظام حماية المطور فائق الأمان",
            color = MizanGoldAccent,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "المنظومة مقفلة بشكل دائم ومحمي بالكامل. يرجى إدخال شيفرة الأمان الخاصة بالمطور للمتابعة والدخول.",
            color = Color.White.copy(alpha = 0.6f),
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 16.dp),
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp),
            colors = CardDefaults.cardColors(containerColor = MizanDarkSurface),
            shape = RoundedCornerShape(20.dp),
            border = borderStroke(MizanGoldAccent.copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                OutlinedTextField(
                    value = state.inputPasscode,
                    onValueChange = onPasscodeChange,
                    label = { 
                        Text(
                            text = "أدخل شيفرة الأمان المخصصة", 
                            color = MizanGoldAccent.copy(alpha = 0.8f),
                            fontSize = 12.sp
                        ) 
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("passcode_text_input"),
                    trailingIcon = {
                        TextButton(
                            onClick = { passwordVisible = !passwordVisible },
                            colors = ButtonDefaults.textButtonColors(contentColor = MizanGoldAccent)
                        ) {
                            Text(
                                text = if (passwordVisible) "إخفاء" else "إظهار",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    },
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

                if (state.isIncorrectPasscode) {
                    Text(
                        text = "شيفرة الأمان المدخلة غير صحيحة. حاول مجدداً.",
                        color = Color.Red,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Button(
                    onClick = onSubmit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("passcode_submit_btn"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MizanGoldAccent,
                        contentColor = MizanNavyDark
                    )
                ) {
                    Text(
                        text = "تأكيد ومتابعة ⚡",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

fun borderStroke(color: Color) = androidx.compose.foundation.BorderStroke(1.dp, color)

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Copied Activation Key", text)
    clipboard.setPrimaryClip(clip)
}
