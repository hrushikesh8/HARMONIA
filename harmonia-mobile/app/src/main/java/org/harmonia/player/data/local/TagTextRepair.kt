package org.harmonia.player.data.local

import androidx.sqlite.db.SupportSQLiteDatabase
import org.harmonia.player.domain.metadata.MetadataNormalizer

/**
 * Cleans tag text that was saved before [MetadataNormalizer.cleanTagText] existed, so songs already
 * in the library lose leftovers like "Sai Abhyankkar&#8236;" without a rescan (a scan skips files
 * that haven't changed, so it would never re-read them).
 *
 * Runs every time the database opens but only touches rows that still contain an "&" or an invisible
 * direction mark, so after the first run it's a few cheap lookups. When a cleaned artist name matches
 * an artist that already exists ("Sai Abhyankkar&#8236;" and "Sai Abhyankkar"), the two are merged:
 * songs and albums move to the existing artist and the leftover entry is removed. Albums are merged
 * the same way.
 */
object TagTextRepair {

    private val STRAY_CHARS = listOf(0x200B, 0x200E, 0x200F, 0x061C, 0xFEFF) + (0x202A..0x202E) + (0x2066..0x2069)

    /** SQL that is true when [column] might need cleaning. */
    private fun dirty(column: String): String =
        "(instr($column, '&') > 0 OR " + STRAY_CHARS.joinToString(" OR ") { "instr($column, char($it)) > 0" } + ")"

    fun repair(db: SupportSQLiteDatabase) {
        db.beginTransaction()
        try {
            val artistsMerged = repairArtists(db)
            repairAlbums(db)
            if (artistsMerged) mergeDuplicateAlbums(db)
            repairTracks(db)
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    private fun clean(value: String?): String? = value?.let { MetadataNormalizer.normalizeText(it) }

    private fun repairArtists(db: SupportSQLiteDatabase): Boolean {
        var merged = false
        val rows = db.query("SELECT id, name, sort_name FROM mobile_artists WHERE ${dirty("name")} OR ${dirty("sort_name")}").use { c ->
            buildList { while (c.moveToNext()) add(Triple(c.getString(0), c.getString(1), c.getString(2))) }
        }
        for ((id, name, sortName) in rows) {
            val cleanName = clean(name) ?: continue
            val cleanSort = clean(sortName) ?: cleanName
            if (cleanName == name && cleanSort == sortName) continue // e.g. "Simon & Garfunkel"
            val existing = db.query("SELECT id FROM mobile_artists WHERE name = ? AND id != ? LIMIT 1", arrayOf(cleanName, id))
                .use { c -> if (c.moveToFirst()) c.getString(0) else null }
            if (existing != null) {
                db.execSQL("UPDATE mobile_tracks SET artist_id = ? WHERE artist_id = ?", arrayOf(existing, id))
                db.execSQL("UPDATE mobile_albums SET artist_id = ? WHERE artist_id = ?", arrayOf(existing, id))
                db.execSQL("DELETE FROM mobile_artists WHERE id = ?", arrayOf(id))
                merged = true
            } else {
                db.execSQL(
                    "UPDATE mobile_artists SET name = ?, sort_name = ? WHERE id = ?",
                    arrayOf(cleanName, cleanSort, id)
                )
            }
        }
        return merged
    }

    private fun repairAlbums(db: SupportSQLiteDatabase) {
        val rows = db.query("SELECT id, title, artist_id FROM mobile_albums WHERE ${dirty("title")}").use { c ->
            buildList { while (c.moveToNext()) add(Triple(c.getString(0), c.getString(1), if (c.isNull(2)) null else c.getString(2))) }
        }
        for ((id, title, artistId) in rows) {
            val cleanTitle = clean(title) ?: continue
            if (cleanTitle == title) continue
            val existing = db.query(
                "SELECT id FROM mobile_albums WHERE title = ? AND artist_id IS ? AND id != ? LIMIT 1",
                arrayOf(cleanTitle, artistId, id)
            ).use { c -> if (c.moveToFirst()) c.getString(0) else null }
            if (existing != null) mergeAlbumInto(db, from = id, into = existing)
            else db.execSQL("UPDATE mobile_albums SET title = ? WHERE id = ?", arrayOf(cleanTitle, id))
        }
    }

    /** After artists merge, one artist can own two albums with the same title; keep one. */
    private fun mergeDuplicateAlbums(db: SupportSQLiteDatabase) {
        val pairs = db.query(
            """
            SELECT a.id, b.id FROM mobile_albums a
            JOIN mobile_albums b ON a.title = b.title AND a.artist_id IS b.artist_id AND a.id < b.id
            """.trimIndent()
        ).use { c -> buildList { while (c.moveToNext()) add(c.getString(0) to c.getString(1)) } }
        val removed = mutableSetOf<String>()
        for ((keep, drop) in pairs) {
            if (keep in removed || drop in removed) continue
            mergeAlbumInto(db, from = drop, into = keep)
            removed += drop
        }
    }

    private fun mergeAlbumInto(db: SupportSQLiteDatabase, from: String, into: String) {
        db.execSQL(
            """
            UPDATE mobile_albums SET
                artwork_hash = COALESCE(artwork_hash, (SELECT artwork_hash FROM mobile_albums WHERE id = ?)),
                year = COALESCE(year, (SELECT year FROM mobile_albums WHERE id = ?))
            WHERE id = ?
            """.trimIndent(),
            arrayOf(from, from, into)
        )
        db.execSQL("UPDATE mobile_tracks SET album_id = ? WHERE album_id = ?", arrayOf(into, from))
        db.execSQL("DELETE FROM mobile_albums WHERE id = ?", arrayOf(from))
    }

    private fun repairTracks(db: SupportSQLiteDatabase) {
        val rows = db.query("SELECT id, title, genre FROM mobile_tracks WHERE ${dirty("title")} OR ${dirty("genre")}").use { c ->
            buildList { while (c.moveToNext()) add(Triple(c.getString(0), c.getString(1), if (c.isNull(2)) null else c.getString(2))) }
        }
        for ((id, title, genre) in rows) {
            val cleanTitle = clean(title) ?: title
            val cleanGenre = clean(genre)
            if (cleanTitle == title && cleanGenre == genre) continue
            db.execSQL("UPDATE mobile_tracks SET title = ?, genre = ? WHERE id = ?", arrayOf(cleanTitle, cleanGenre, id))
        }
    }
}
