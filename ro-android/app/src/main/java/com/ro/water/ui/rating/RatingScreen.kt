package com.ro.water.ui.rating

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.ro.water.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RatingScreen(
    orderId: Long,
    onDone: () -> Unit,
    viewModel: RatingViewModel = hiltViewModel()
) {
    var rating by remember { mutableIntStateOf(0) }
    var comment by remember { mutableStateOf("") }
    val state by viewModel.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Navigate on successful submission
    LaunchedEffect(state.submitted) {
        if (state.submitted) onDone()
    }

    LaunchedEffect(state.error) {
        state.error?.let { snackbarHostState.showSnackbar(it) }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Default.CheckCircle, null, Modifier.size(80.dp), tint = SuccessGreen)
            Spacer(Modifier.height(16.dp))
            Text("تم التوصيل بنجاح!", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text("كيف كانت تجربتك؟", style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(32.dp))

            // Star Rating
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                for (i in 1..5) {
                    IconButton(onClick = { rating = i }, modifier = Modifier.size(48.dp)) {
                        Icon(
                            if (i <= rating) Icons.Default.Star else Icons.Default.StarBorder,
                            "$i نجوم", Modifier.size(40.dp),
                            tint = if (i <= rating) StarYellow else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                when (rating) { 1 -> "سيء"; 2 -> "مقبول"; 3 -> "جيد"; 4 -> "جيد جداً"; 5 -> "ممتاز!"; else -> "" },
                style = MaterialTheme.typography.titleMedium, color = StarYellow
            )

            Spacer(Modifier.height(24.dp))
            OutlinedTextField(
                value = comment, onValueChange = { comment = it },
                label = { Text("تعليق (اختياري)") },
                placeholder = { Text("شاركنا رأيك عن الخدمة...") },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), maxLines = 3
            )

            Spacer(Modifier.height(32.dp))
            Button(
                onClick = { viewModel.submitRating(rating, comment) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = WaterBlue),
                enabled = rating > 0 && !state.isSubmitting
            ) {
                if (state.isSubmitting) {
                    CircularProgressIndicator(Modifier.size(24.dp), color = OnPrimaryLight)
                } else {
                    Text("إرسال التقييم", style = MaterialTheme.typography.titleMedium)
                }
            }

            Spacer(Modifier.height(12.dp))
            TextButton(onClick = onDone) {
                Text("تخطي", color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
        }
    }
}
