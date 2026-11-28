package org.harmonia.player.presentation.components

import org.harmonia.player.domain.model.LocalFile
import org.harmonia.player.domain.model.PlaylistItem
import org.harmonia.player.domain.model.StorageType
import org.harmonia.player.domain.model.Track
import org.junit.Assert.assertEquals
import org.junit.Test

class PlaylistCoverTest {

    private fun item(id: String, art: String?, fileHash: String = "file$id") = PlaylistItem(
        id = "i$id", playlistId = "p", trackId = id, position = 0,
        track = Track(
            id = id, title = id, durationSec = 60.0, artworkHash = art,
            localFile = LocalFile(id = "f$id", trackId = id, storageType = StorageType.MEDIA_STORE_PRIMARY,
                fileUri = "content://$id", fileSize = 1, fileHash = fileHash, format = "mp3")
        )
    )

    @Test
    fun `four different covers make a collage, fewer show the first`() {
        val four = listOf(item("1", "a"), item("2", "b"), item("3", "a"), item("4", "c"), item("5", "d"))
        assertEquals(listOf("a", "b", "c", "d"), playlistCoverHashes(null, four))
        assertEquals(listOf("a"), playlistCoverHashes(null, four.take(3)))
        assertEquals(listOf("own"), playlistCoverHashes("own", four))
        assertEquals(emptyList<String>(), playlistCoverHashes(null, emptyList()))
    }

    @Test
    fun `songs without their own art hash use the file's`() {
        assertEquals(listOf("file9"), playlistCoverHashes(null, listOf(item("9", null))))
    }
}
