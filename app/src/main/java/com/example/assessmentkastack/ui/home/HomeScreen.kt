package com.example.assessmentkastack.ui.home

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Keyboard
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import com.example.assessmentkastack.navigation.Routes
import com.example.assessmentkastack.ui.chat.ChatInput
import com.example.assessmentkastack.ui.chat.ChatMessageItem
import com.example.assessmentkastack.ui.chat.ChatViewModel
import com.example.assessmentkastack.ui.chat.PipelineStatusCard
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

val BackgroundDark = Color(0xFF0F0D0C)
val SurfaceDark = Color(0xFF1E1B18)
val AccentPeach = Color(0xFFE89A7A)
val TextMuted = Color(0xFF9E9189)

@Composable
fun HomeScreen(
    navController: NavHostController,
    homeViewModel: HomeViewModel,
    chatViewModel: ChatViewModel
) {
    val context = LocalContext.current
    val homeState by homeViewModel.homeState.collectAsState()
    val pipelineState by chatViewModel.pipelineState.collectAsState()
    val pagedMessages = chatViewModel.pagedMessages.collectAsLazyPagingItems()

    val listState = rememberLazyListState()

    // Upward scroll parallax & fade calculation for Aura Circle
    val firstItemOffset by remember { derivedStateOf { listState.firstVisibleItemScrollOffset.toFloat() } }
    val auraAlpha by remember { derivedStateOf { (1f - (firstItemOffset / 280f)).coerceIn(0f, 1f) } }

    // Intercept back navigation safely
    BackHandler {
        if (homeState.isKeyboardVisible) {
            homeViewModel.toggleKeyboard()
        } else {
            navController.navigate(Routes.Personality.route) {
                popUpTo(Routes.Home.route) { inclusive = true }
            }
        }
    }

    // Audio recording runtime permission launcher
    val micPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            homeViewModel.toggleAuraMode()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundDark)
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // Header Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = AccentPeach,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Aura AI",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AccentPeach
                    )
                }
                IconButton(onClick = { /* Settings Action */ }) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = AccentPeach
                    )
                }
            }

            // Scrollable Content
            Box(modifier = Modifier.weight(1f)) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    // Parallax & Fading Aura Header Section
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(380.dp)
                                .graphicsLayer {
                                    alpha = auraAlpha
                                    translationY = -firstItemOffset * 0.35f
                                },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1f),
                                contentAlignment = Alignment.Center
                            ) {
                                // Standalone AuraCircle component driven by pipelineState & real-time amplitude
                                AuraCircle(
                                    state = pipelineState,
                                    amplitude = homeState.audioAmplitude
                                )
                            }

                            // Interactive Mic & Keyboard trigger buttons
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 12.dp),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                ActionIconButton(
                                    icon = Icons.Default.Mic,
                                    label = if (homeState.isListening) "Stop" else "Voice",
                                    onClick = {
                                        val hasPermission = ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.RECORD_AUDIO
                                        ) == PackageManager.PERMISSION_GRANTED

                                        if (hasPermission) {
                                            homeViewModel.toggleAuraMode()
                                        } else {
                                            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                )
                                ActionIconButton(
                                    icon = Icons.Default.Keyboard,
                                    label = "Type",
                                    onClick = { homeViewModel.toggleKeyboard() }
                                )
                            }

                            // Swipe gesture transition hint
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.KeyboardArrowUp,
                                    contentDescription = null,
                                    tint = TextMuted,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "SWIPE UP FOR HISTORY",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = TextMuted,
                                    letterSpacing = 1.sp
                                )
                            }
                        }
                    }

                    // Active State Machine Pipeline Status Banner
                    item {
                        PipelineStatusCard(state = pipelineState)
                    }

                    // Room Database Paginated History Items
                    items(
                        count = pagedMessages.itemCount,
                        key = pagedMessages.itemKey { it.id }
                    ) { index ->
                        val item = pagedMessages[index]
                        if (item != null) {
                            ChatMessageItem(
                                sender = item.sender,
                                message = item.message,
                                timestamp = formatTimestamp(item.timestamp)
                            )
                        }
                    }
                }
            }
        }

        // Custom Sliding Bottom Input Overlay
        AnimatedVisibility(
            visible = homeState.isKeyboardVisible,
            enter = slideInVertically(initialOffsetY = { it }),
            exit = slideOutVertically(targetOffsetY = { it }),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            ChatInput(
                onSend = { text ->
                    chatViewModel.sendMessage(text)
                    homeViewModel.toggleKeyboard()
                }
            )
        }
    }
}

@Composable
fun ActionIconButton(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(SurfaceDark)
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = AccentPeach,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White
        )
    }
}

fun formatTimestamp(millis: Long): String {
    val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
    return sdf.format(Date(millis))
}