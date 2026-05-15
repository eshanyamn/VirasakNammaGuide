package com.example.virasatnamma.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.virasatnamma.ui.theme.*
import com.example.virasatnamma.utils.AudioPlayer
import com.example.virasatnamma.viewmodel.HeritageViewModel
import com.example.virasatnamma.viewmodel.UiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    siteId: String,
    viewModel: HeritageViewModel,
    onBack: () -> Unit
) {
    val detailState by viewModel.detailState.collectAsState()
    val checkInResult by viewModel.checkInResult.collectAsState()
    val context = LocalContext.current
    val audioPlayer = remember { AudioPlayer(context) }
    var isPlaying by remember { mutableStateOf(false) }
    var isPaused by remember { mutableStateOf(false) }
    var showCheckInSuccess by remember { mutableStateOf(false) }

    LaunchedEffect(siteId) {
        viewModel.loadSiteDetail(siteId)
    }

    LaunchedEffect(checkInResult) {
        if (checkInResult == true) {
            showCheckInSuccess = true
            viewModel.resetCheckInResult()
        }
    }

    DisposableEffect(Unit) {
        onDispose { audioPlayer.release() }
    }

    if (showCheckInSuccess) {
        AlertDialog(
            onDismissRequest = { showCheckInSuccess = false },
            icon = {
                Icon(Icons.Default.CheckCircle, null, tint = TempleGreen, modifier = Modifier.size(40.dp))
            },
            title = { Text("Check-In Successful!", fontFamily = FontFamily.Serif) },
            text = { Text("This site has been added to your travel passport.") },
            confirmButton = {
                TextButton(onClick = { showCheckInSuccess = false }) {
                    Text("Great!", color = TempleBrown)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Heritage Detail", fontFamily = FontFamily.Serif) },
                navigationIcon = {
                    IconButton(onClick = {
                        audioPlayer.stop()
                        onBack()
                    }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (val state = detailState) {
                is UiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                is UiState.Error -> {
                    Text(
                        text = "Failed to load site details.",
                        modifier = Modifier.align(Alignment.Center),
                        color = MaterialTheme.colorScheme.error
                    )
                }
                is UiState.Success -> {
                    val site = state.data
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        // Hero image
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                        ) {
                            AsyncImage(
                                model = site.imageUrl,
                                contentDescription = site.name,
                                modifier = Modifier.fillMaxSize(),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.6f)),
                                            startY = 120f
                                        )
                                    )
                            )
                            // Site name overlay
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(16.dp)
                            ) {
                                Text(
                                    text = site.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "📍 ${site.location}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = TempleGold
                                )
                            }
                            // Gold top accent
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(4.dp)
                                    .background(TempleGold)
                            )
                        }

                        // Content
                        Column(modifier = Modifier.padding(16.dp)) {

                            // Audio Guide
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = TempleDark),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "🎵  Audio Guide",
                                        color = TempleGold,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Serif
                                    )
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        IconButton(
                                            onClick = {
                                                if (!isPlaying) {
                                                    audioPlayer.play(site.audioName)
                                                    isPlaying = true
                                                    isPaused = false
                                                } else if (isPaused) {
                                                    audioPlayer.resume()
                                                    isPaused = false
                                                }
                                            }
                                        ) {
                                            Icon(Icons.Default.PlayArrow, "Play", tint = TempleGold)
                                        }
                                        IconButton(
                                            onClick = {
                                                audioPlayer.pause()
                                                isPaused = true
                                            }
                                        ) {
                                            Icon(Icons.Default.Pause, "Pause", tint = TempleGold)
                                        }
                                        IconButton(
                                            onClick = {
                                                audioPlayer.stop()
                                                isPlaying = false
                                                isPaused = false
                                            }
                                        ) {
                                            Icon(Icons.Default.Stop, "Stop", tint = Color.White)
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Info sections
                            DetailSection(title = "📜 History", content = site.history)
                            DetailSection(title = "🏛 Architecture", content = site.architecture)
                            DetailSection(title = "🌙 Legends", content = site.legends)
                            DetailSection(title = "🌏 Cultural Importance", content = site.culturalImportance)

                            // Location card
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                colors = CardDefaults.cardColors(containerColor = TempleGold.copy(alpha = 0.1f)),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("📍", fontSize = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp))
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text("Location", fontWeight = FontWeight.Bold, color = TempleBrown, fontFamily = FontFamily.Serif)
                                        Text(site.location, style = MaterialTheme.typography.bodyMedium)
                                        Text(site.distance, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Check-in button
                            Button(
                                onClick = { viewModel.performCheckIn(site) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(54.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = TempleBrown)
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = TempleGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "Check In Here",
                                    color = Color.White,
                                    fontFamily = FontFamily.Serif,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailSection(title: String, content: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(TempleGold.copy(alpha = 0.4f))
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
            lineHeight = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp)
        )
        Spacer(modifier = Modifier.height(8.dp))
    }
}
