package org.harmonia.player.data.local

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri
import android.os.ParcelFileDescriptor
import java.io.File
import java.io.FileNotFoundException

/**
 * Serves saved cover art at `content://org.harmonia.player.artwork/<hash>`.
 *
 * Songs sent to the playback service carry this address as their artwork. The media session loads
 * it (in our own process) and hands the picture to Android, which shows it on the lock screen and in
 * the notification. Before this provider existed the address led nowhere, so Android showed a
 * placeholder. Read-only; only plain hash names are accepted, so nothing outside the artwork folder
 * can be read. Not exported: other apps can't open it.
 */
class ArtworkContentProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    override fun openFile(uri: Uri, mode: String): ParcelFileDescriptor {
        if (mode != "r") throw SecurityException("Artwork is read-only")
        val file = artworkFileFor(uri) ?: throw FileNotFoundException("No artwork for $uri")
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
    }

    private fun artworkFileFor(uri: Uri): File? {
        val ctx = context ?: return null
        val hash = artworkHashFromUri(uri) ?: return null
        val file = File(File(ctx.filesDir, "artwork"), "$hash.jpg")
        return file.takeIf { it.isFile && it.length() > 0 }
    }

    override fun getType(uri: Uri): String? = if (artworkHashFromUri(uri) != null) "image/jpeg" else null

    override fun query(uri: Uri, projection: Array<out String>?, selection: String?, selectionArgs: Array<out String>?, sortOrder: String?): Cursor? = null
    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?): Int = 0

    companion object {
        const val AUTHORITY = "org.harmonia.player.artwork"

        private val HASH = Regex("^[a-fA-F0-9]{1,64}$")

        fun uriFor(hash: String?): Uri? =
            hash?.trim()?.takeIf { HASH.matches(it) }?.let { Uri.parse("content://$AUTHORITY/$it") }

        /** The hash in a valid artwork address, or null (wrong authority, extra path, odd characters). */
        fun artworkHashFromUri(uri: Uri): String? {
            if (uri.scheme != "content" || uri.authority != AUTHORITY) return null
            val segments = uri.pathSegments
            if (segments.size != 1) return null
            return segments[0].takeIf { HASH.matches(it) }
        }
    }
}
