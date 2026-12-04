package com.example.vibeplayer

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyFlowHeroSection(isPlaying: Boolean, onTogglePlay: () -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isPlaying) 1.12f else 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(215.dp)
            .clip(RoundedCornerShape(24.dp))
            .border(1.5.dp, ImperialGold.copy(alpha = 0.6f), RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF0A1931), Color(0xFF1E3A8A), Color(0xFF1D4ED8))))
            .clickable { onTogglePlay() },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .scale(pulseScale)
                .clip(CircleShape)
                .background(ImperialGold.copy(alpha = 0.2f))
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(68.dp).clip(CircleShape).background(ImperialGold),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = "Мой поток",
                    tint = ImperialNavyBg,
                    modifier = Modifier.size(38.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Мой потокъ", color = ParchmentWhite, fontSize = 23.sp, fontFamily = FontFamily.Serif, fontWeight = FontWeight.Bold)
            Text(
                text = if (isPlaying) "Звучитъ музыка эпохи реформъ" else "Нажмите для запуска имперскаго потока",
                color = ParchmentWhite.copy(alpha = 0.85f),
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun EstatePlaylistCard(playlist: EstatePlaylist, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .width(175.dp)
            .height(190.dp)
            .clip(RoundedCornerShape(18.dp))
            .border(1.dp, ImperialGold.copy(alpha = 0.5f), RoundedCornerShape(18.dp))
            .background(Brush.verticalGradient(playlist.gradientColors))
            .clickable { onClick() }
    ) {
        if (playlist.coverResId != null) {
            Image(
                painter = painterResource(id = playlist.coverResId),
                contentDescription = playlist.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))))
            )
        }

        Column(modifier = Modifier.align(Alignment.BottomStart).padding(14.dp)) {
            Text(
                text = playlist.title,
                color = ParchmentWhite,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = playlist.subtitle,
                color = ImperialGold,
                fontSize = 11.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
@Composable
fun TrackRowItem(track: Track, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(if (isSelected) VelvetBlueSurface else Color.Transparent)
            .border(
                width = if (isSelected) 1.dp else 0.dp,
                color = if (isSelected) ImperialGold.copy(alpha = 0.5f) else Color.Transparent,
                shape = RoundedCornerShape(14.dp)
            )
            .clickable { onClick() }
            .padding(vertical = 8.dp, horizontal = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(Brush.linearGradient(listOf(SapphireAccent, Color(0xFF0A1931)))),
            contentAlignment = Alignment.Center
        ) {
            if (track.coverResId != null) {
                Image(
                    painter = painterResource(id = track.coverResId),
                    contentDescription = track.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(Icons.Default.MusicNote, contentDescription = null, tint = ImperialGold)
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = track.title,
                color = if (isSelected) ImperialGold else ParchmentWhite,
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(text = track.artist, color = MutedSilver, fontSize = 13.sp, maxLines = 1)
        }

        Text(text = track.duration, color = MutedSilver, fontSize = 12.sp, modifier = Modifier.padding(end = 8.dp))
    }
}

@Composable
fun MiniPlayerBar(
    track: Track,
    isPlaying: Boolean,
    onPlayPause: () -> Unit,
    onOpenFullPlayer: () -> Unit
) {
    Surface(
        color = VelvetBlueSurface,
        shape = RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp),
        tonalElevation = 8.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onOpenFullPlayer() }
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(42.dp).clip(RoundedCornerShape(8.dp)).background(SapphireAccent),
                contentAlignment = Alignment.Center
            ) {
                if (track.coverResId != null) {
                    Image(
                        painter = painterResource(id = track.coverResId),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Icon(Icons.Default.GraphicEq, contentDescription = null, tint = ImperialGold)
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = track.title, color = ParchmentWhite, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1)
                Text(text = track.artist, color = ImperialGold, fontSize = 12.sp, maxLines = 1)
            }

            IconButton(onClick = onPlayPause) {
                Icon(
                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = "Пауза",
                    tint = ParchmentWhite,
                    modifier = Modifier.size(28.dp)
                )
            }
        }
    }
}

@Composable
fun BottomNavBar(onHomeClick: () -> Unit) {
    NavigationBar(containerColor = ImperialNavyBg, contentColor = ParchmentWhite) {
        NavigationBarItem(
            selected = true,
            onClick = onHomeClick,
            icon = { Icon(Icons.Default.Waves, contentDescription = "Поток") },
            label = { Text("Потокъ") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = ImperialGold,
                selectedTextColor = ImperialGold,
                indicatorColor = VelvetBlueSurface
            )
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.Search, contentDescription = "Поиск") },
            label = { Text("Поискъ") },
            colors = NavigationBarItemDefaults.colors(unselectedIconColor = MutedSilver, unselectedTextColor = MutedSilver)
        )
        NavigationBarItem(
            selected = false,
            onClick = { },
            icon = { Icon(Icons.Default.LibraryMusic, contentDescription = "Собрание") },
            label = { Text("Собраніе") },
            colors = NavigationBarItemDefaults.colors(unselectedIconColor = MutedSilver, unselectedTextColor = MutedSilver)
        )
    }
}


