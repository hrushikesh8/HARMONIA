package org.harmonia.player.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import org.harmonia.player.design.theme.HarmoniaIcons
import org.harmonia.player.design.theme.HarmoniaThemeTokens
import org.harmonia.player.domain.model.Playlist
import org.harmonia.player.domain.model.PlaylistItem
import org.harmonia.player.domain.repository.PlaylistRepository

/**
 * The covers to show for a playlist: its own cover if it has one; otherwise four different song
 * covers as a 2x2 collage (Amazon Music / Spotify style) when the songs have at least four, else
 * the first song's cover. Empty list = no art (a placeholder icon is shown).
 */
fun playlistCoverHashes(playlistArtwork: String?, items: List<PlaylistItem>): List<String> {
    if (!playlistArtwork.isNullOrBlank()) return listOf(playlistArtwork)
    val distinct = items.mapNotNull { item ->
        item.track?.let { it.artworkHash ?: it.localFile?.fileHash }
    }.distinct()
    return if (distinct.size >= 4) distinct.take(4) else distinct.take(1)
}

/** Covers for every playlist in [playlists], keyed by playlist id, kept up to date as songs change. */
@OptIn(ExperimentalCoroutinesApi::class)
fun PlaylistRepository.observeCovers(playlists: Flow<List<Playlist>>): Flow<Map<String, List<String>>> =
    playlists.flatMapLatest { list ->
        if (list.isEmpty()) {
            flowOf(emptyMap())
        } else {
            combine(list.map { playlist ->
                observePlaylistItems(playlist.id).map { items -> playlist.id to playlistCoverHashes(playlist.artworkHash, items) }
            }) { it.toMap() }
        }
    }

/** A playlist's cover: one picture, or a 2x2 collage of four song covers. */
@Composable
fun PlaylistCover(
    coverHashes: List<String>,
    size: Dp,
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 8.dp
) {
    val colors = HarmoniaThemeTokens.colors
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(colors.surfaceElevated)
    ) {
        if (coverHashes.size >= 4) {
            Column {
                for (row in 0 until 2) {
                    Row {
                        for (col in 0 until 2) {
                            HarmoniaArtwork(artworkHash = coverHashes[row * 2 + col], size = size / 2, cornerRadius = 0.dp)
                        }
                    }
                }
            }
        } else {
            HarmoniaArtwork(
                artworkHash = coverHashes.firstOrNull(),
                modifier = Modifier.fillMaxSize(),
                size = size,
                cornerRadius = 0.dp,
                placeholderIcon = HarmoniaIcons.Playlists
            )
        }
    }
}
