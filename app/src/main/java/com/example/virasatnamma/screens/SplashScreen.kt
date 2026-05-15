package com.example.virasatnamma.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.virasatnamma.ui.theme.TempleGold
import com.example.virasatnamma.ui.theme.TempleBrown
import com.example.virasatnamma.ui.theme.TempleCream
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToHome: () -> Unit) {
    var startAnimation by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1200),
        label = "splash_alpha"
    )

    LaunchedEffect(Unit) {
        startAnimation = true
        delay(2500)
        onNavigateToHome()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF3E1F10),
                        Color(0xFF6D3B2E),
                        Color(0xFF8B4513)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Decorative top border
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(TempleGold)
                .align(Alignment.TopCenter)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .alpha(alpha)
                .padding(32.dp)
        ) {
            // Temple icon placeholder
            Text(
                text = "🛕",
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "ವಿರಾಸತ್",
                color = TempleGold,
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Virasat",
                color = TempleCream,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Gold divider
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .height(2.dp)
                    .background(TempleGold)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Namma Guide",
                color = TempleCream.copy(alpha = 0.9f),
                fontSize = 20.sp,
                fontFamily = FontFamily.Serif,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Explore Karnataka's Heritage",
                color = TempleGold.copy(alpha = 0.8f),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                letterSpacing = 2.sp
            )
        }

        // Decorative bottom border
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .background(TempleGold)
                .align(Alignment.BottomCenter)
        )
    }
}
