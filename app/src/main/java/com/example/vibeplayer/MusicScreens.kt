package com.example.vibeplayer

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun MusicAppScreen() {
    val context = LocalContext.current
    val audioController = remember { AudioController(context) }

    val allPlaylists = ReformMusicRepository.playlists
    val allTracks = remember { allPlaylists.flatMap { it.tracks } }

    var selectedPlaylist by remember { mutableStateOf<EstatePlaylist?>(null) }
    var currentTrack by remember { mutableStateOf(allTracks.first()) }
    var isFullPlayerOpen by remember { mutableStateOf(false) }

    fun playNextTrack() {
        val currentIndex = allTracks.indexOfFirst { it.id == currentTrack.id }
        val nextTrack = allTracks[(currentIndex + 1) % allTracks.size]
        currentTrack = nextTrack
        audioController.playTrack(nextTrack) { playNextTrack() }
    }

    fun playPreviousTrack() {
        val currentIndex = allTracks.indexOfFirst { it.id == currentTrack.id }
        val prevIndex = if (currentIndex - 1 < 0) allTracks.lastIndex else currentIndex - 1
        val prevTrack = allTracks[prevIndex]
        currentTrack = prevTrack
        audioController.playTrack(prevTrack) { playNextTrack() }
    }

    LaunchedEffect(audioController.isPlaying) {
        while (audioController.isPlaying) {
            audioController.updateProgress()
            delay(500L)
        }
    }

    DisposableEffect(Unit) {
        onDispose { audioController.stopAndRelease() }
    }

    BackHandler(enabled = isFullPlayerOpen || selectedPlaylist != null) {
        when {
            isFullPlayerOpen -> isFullPlayerOpen = false
            selectedPlaylist != null -> selectedPlaylist = null
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(ImperialNavyBg)) {
        Scaffold(
            containerColor = ImperialNavyBg,
            bottomBar = {
                Column {
                    MiniPlayerBar(
                        track = currentTrack,
                        isPlaying = audioController.isPlaying,
                        onPlayPause = { audioController.togglePlayPause(currentTrack) { playNextTrack() } },
                        onOpenFullPlayer = { isFullPlayerOpen = true }
                    )
                    BottomNavBar(onHomeClick = { selectedPlaylist = null })
                }
            }
        ) { paddingValues ->
            val activePlaylist = selectedPlaylist
            if (activePlaylist != null) {
                PlaylistDetailScreen(
                    playlist = activePlaylist,
                    currentTrack = currentTrack,
                    modifier = Modifier.padding(paddingValues),
                    onBack = { selectedPlaylist = null },
                    onTrackClick = { track ->
                        currentTrack = track
                        audioController.playTrack(track) { playNextTrack() }
                        isFullPlayerOpen = true
                    }
                )
            } else {
                HomeReformScreen(
                    playlists = allPlaylists,
                    currentTrack = currentTrack,
                    isFlowPlaying = audioController.isPlaying,
                    modifier = Modifier.padding(paddingValues),
                    onToggleFlow = { audioController.togglePlayPause(currentTrack) { playNextTrack() } },
                    onPlaylistClick = { playlist -> selectedPlaylist = playlist },
                    onTrackClick = { track ->
                        currentTrack = track
                        audioController.playTrack(track) { playNextTrack() }
                        isFullPlayerOpen = true
                    }
                )
            }
        }

        if (isFullPlayerOpen) {
            FullScreenPlayer(
                track = currentTrack,
                isPlaying = audioController.isPlaying,
                currentPositionMs = audioController.currentPositionMs,
                durationMs = audioController.durationMs,
                onPlayPause = { audioController.togglePlayPause(currentTrack) { playNextTrack() } },
                onSeek = { fraction -> audioController.seekToFraction(fraction) },
                onNext = { playNextTrack() },
                onPrevious = { playPreviousTrack() },
                onClose = { isFullPlayerOpen = false }
            )
        }
    }
}

@Composable
fun HomeReformScreen(
    playlists: List<EstatePlaylist>,
    currentTrack: Track,
    isFlowPlaying: Boolean,
    modifier: Modifier = Modifier,
    onToggleFlow: () -> Unit,
    onPlaylistClick: (EstatePlaylist) -> Unit,
    onTrackClick: (Track) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    text = "1861 • ВЕЛИКІЯ РЕФОРМЫ",
                    color = ImperialGold,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                Text(
                    text = "Императорскій Фонографъ",
                    color = ParchmentWhite,
                    fontSize = 24.sp,
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        item { MyFlowHeroSection(isPlaying = isFlowPlaying, onTogglePlay = onToggleFlow) }

        item {
            Text(
                text = "Сословія и Личности эпохи",
                color = ParchmentWhite,
                fontSize = 19.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                items(playlists) { playlist ->
                    EstatePlaylistCard(playlist = playlist, onClick = { onPlaylistClick(playlist) })
                }
            }
        }

        item {
            Text(
                text = "Избранныя сочиненія",
                color = ParchmentWhite,
                fontSize = 19.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Bold
            )
        }

        items(playlists.flatMap { it.tracks }) { track ->
            TrackRowItem(
                track = track,
                isSelected = track.id == currentTrack.id,
                onClick = { onTrackClick(track) }
            )
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
fun PlaylistDetailScreen(
    playlist: EstatePlaylist,
    currentTrack: Track,
    modifier: Modifier = Modifier,
    onBack: () -> Unit,
    onTrackClick: (Track) -> Unit
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(playlist.gradientColors + ImperialNavyBg))
                    .padding(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(modifier = Modifier.fillMaxWidth()) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.clip(CircleShape).background(ImperialNavyBg.copy(alpha = 0.6f))
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = ImperialGold)
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .border(2.dp, ImperialGold, RoundedCornerShape(16.dp))
                            .background(VelvetBlueSurface),
                        contentAlignment = Alignment.Center
                    ) {
                        if (playlist.coverResId != null) {
                            Image(
                                painter = painterResource(id = playlist.coverResId),
                                contentDescription = playlist.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Icon(Icons.Default.AccountBalance, contentDescription = null, tint = ImperialGold, modifier = Modifier.size(64.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = playlist.title,
                        color = ParchmentWhite,
                        fontSize = 24.sp,
                        fontFamily = FontFamily.Serif,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = playlist.eraNote,
                        color = MutedSilver,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { playlist.tracks.firstOrNull()?.let { onTrackClick(it) } },
                        colors = ButtonDefaults.buttonColors(containerColor = ImperialGold),
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, tint = ImperialNavyBg)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Слушать собраніе", color = ImperialNavyBg, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        items(playlist.tracks) { track ->
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                TrackRowItem(track = track, isSelected = track.id == currentTrack.id, onClick = { onTrackClick(track) })
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
fun FullScreenPlayer(
    track: Track,
    isPlaying: Boolean,
    currentPositionMs: Int,
    durationMs: Int,
    onPlayPause: () -> Unit,
    onSeek: (Float) -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onClose: () -> Unit
) {
    val sliderProgress = if (durationMs > 0) {
        (currentPositionMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }

    Surface(modifier = Modifier.fillMaxSize(), color = ImperialNavyBg) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF102A63), ImperialNavyBg, ImperialNavyBg)))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose) {
                    Icon(Icons.Default.KeyboardArrowDown, contentDescription = "Свернуть", tint = ParchmentWhite, modifier = Modifier.size(32.dp))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("СЕЙЧАСЪ ИГРАЕТЪ", color = ImperialGold, fontSize = 10.sp, letterSpacing = 1.5.sp)
                    Text("Мой потокъ • 1861", color = ParchmentWhite, fontSize = 13.sp)
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Default.MoreVert, contentDescription = null, tint = ParchmentWhite)
                }
            }

            Box(
                modifier = Modifier
                    .size(290.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .border(2.dp, ImperialGold.copy(alpha = 0.7f), RoundedCornerShape(24.dp))
                    .background(VelvetBlueSurface),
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
                    Icon(Icons.Default.Album, contentDescription = null, tint = ImperialGold, modifier = Modifier.size(110.dp))
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = track.title,
                            color = ParchmentWhite,
                            fontSize = 22.sp,
                            fontFamily = FontFamily.Serif,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(text = track.artist, color = MutedSilver, fontSize = 15.sp)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.FavoriteBorder, contentDescription = "Любо", tint = ImperialGold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Slider(
                    value = sliderProgress,
                    onValueChange = { newFraction -> onSeek(newFraction) },
                    colors = SliderDefaults.colors(
                        thumbColor = ImperialGold,
                        activeTrackColor = ImperialGold,
                        inactiveTrackColor = VelvetBlueSurface
                    )
                )
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(formatMillis(currentPositionMs), color = MutedSilver, fontSize = 12.sp)
                    Text(if (durationMs > 0) formatMillis(durationMs) else track.duration, color = MutedSilver, fontSize = 12.sp)
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { }) { Icon(Icons.Default.Shuffle, contentDescription = null, tint = MutedSilver) }
                    IconButton(onClick = onPrevious, modifier = Modifier.size(48.dp)) {
                        Icon(Icons.Default.SkipPrevious, contentDescription = "Назад", tint = ParchmentWhite, modifier = Modifier.size(36.dp))
                    }
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(ImperialGold)
                            .clickable { onPlayPause() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isPlaying) Icons.Default.Pause else Icons.Rounded.PlayArrow,
                            contentDescription = "Пауза",
                            tint = ImperialNavyBg,
                            modifier = Modifier.size(40.dp)
                        )
                    }
                    IconButton(onClick = onNext, modifier = Modifier.size(48.dp)) {
                        Icon(Icons.Default.SkipNext, contentDescription = "Вперед", tint = ParchmentWhite, modifier = Modifier.size(36.dp))
                    }
                    IconButton(onClick = { }) { Icon(Icons.Default.Repeat, contentDescription = null, tint = MutedSilver) }
                }
            }
        }
    }
}


