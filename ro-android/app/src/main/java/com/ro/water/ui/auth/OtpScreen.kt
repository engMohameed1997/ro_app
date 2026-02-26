package com.ro.water.ui.auth

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ro.water.ui.theme.WaterBlue
import com.ro.water.ui.theme.WaterBlueDark
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpScreen(
        phone: String,
        onLoginSuccess: (isNewUser: Boolean) -> Unit,
        viewModel: AuthViewModel = hiltViewModel()
) {
    var otpCode by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    var countdown by remember { mutableIntStateOf(60) }
    var canResend by remember { mutableStateOf(false) }

    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val isLoading = uiState is AuthUiState.VerifyingOtp || uiState is AuthUiState.SendingOtp

    // Countdown timer for resend
    LaunchedEffect(canResend) {
        if (!canResend) {
            countdown = 60
            while (countdown > 0) {
                delay(1000)
                countdown--
            }
            canResend = true
        }
    }

    // React to ViewModel state changes
    LaunchedEffect(uiState) {
        when (val state = uiState) {
            is AuthUiState.LoginSuccess -> {
                onLoginSuccess(state.isNewUser)
            }
            is AuthUiState.OtpSent -> {
                // Resend was successful — reset countdown
                canResend = false
                isError = false
            }
            is AuthUiState.Error -> {
                isError = true
                errorMessage = state.message
            }
            else -> {}
        }
    }

    Box(
            modifier =
                    Modifier.fillMaxSize()
                            .background(
                                    Brush.verticalGradient(
                                            colors = listOf(WaterBlue, WaterBlueDark)
                                    )
                            )
    ) {
        Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
        ) {
            Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors =
                            CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                            ),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = WaterBlue
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                            text = "رمز التحقق",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                            text = "تم إرسال رمز التحقق إلى\n$phone",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                            textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    OutlinedTextField(
                            value = otpCode,
                            onValueChange = { input ->
                                if (input.length <= 6) {
                                    otpCode = input.filter { it.isDigit() }
                                    isError = false
                                    viewModel.resetState()
                                }
                            },
                            label = { Text("رمز التحقق") },
                            placeholder = { Text("XXXXXX") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            isError = isError,
                            supportingText =
                                    if (isError) {
                                        { Text(errorMessage) }
                                    } else null,
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp)
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                            onClick = {
                                if (otpCode.length != 6) {
                                    isError = true
                                    errorMessage = "الرمز يجب أن يكون 6 أرقام"
                                } else {
                                    // 🔥 Verify the OTP with Firebase
                                    viewModel.verifyOtp(otpCode)
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(56.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = WaterBlue),
                            enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    strokeWidth = 2.dp
                            )
                        } else {
                            Text(text = "تأكيد", style = MaterialTheme.typography.titleMedium)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    if (canResend) {
                        TextButton(
                                onClick = {
                                    canResend = false
                                    otpCode = ""
                                    // 🔥 Resend OTP via Firebase with force resending token
                                    viewModel.resendOtp(phone, context as Activity)
                                },
                                enabled = !isLoading
                        ) { Text("إعادة إرسال الرمز", color = WaterBlue) }
                    } else {
                        Text(
                                text = "إعادة الإرسال بعد $countdown ثانية",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
}
