package org.harmonia.player

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.harmonia.player.data.local.HarmoniaDatabase
import org.harmonia.player.data.local.TagTextRepair
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TagTextRepairTest {

    private lateinit var database: HarmoniaDatabase

    @Before
    fun setup() {
        database = HarmoniaDatabase.buildInMemory(ApplicationProvider.getApplicationContext())
    }

    @After
    fun tearDown() = database.close()

    private fun names(sql: String): List<String> =
        database.openHelper.readableDatabase.query(sql).use { c -> buildList { while (c.moveToNext()) add(c.getString(0)) } }

    @Test
    fun dirtyArtistMergesIntoCleanOneAndTextIsCleaned() {
        val db = database.openHelper.writableDatabase
        db.execSQL("INSERT INTO mobile_artists (id, name, sort_name, created_at, updated_at) VALUES ('clean', 'Sai Abhyankkar', 'Sai Abhyankkar', 0, 0)")
        db.execSQL("INSERT INTO mobile_artists (id, name, sort_name, created_at, updated_at) VALUES ('dirty', 'Sai Abhyankkar&#8236;', 'Sai Abhyankkar&#8236;', 0, 0)")
        db.execSQL("INSERT INTO mobile_artists (id, name, sort_name, created_at, updated_at) VALUES ('amp', 'Simon & Garfunkel', 'Simon & Garfunkel', 0, 0)")
        db.execSQL("INSERT INTO mobile_albums (id, title, artist_id, created_at, updated_at) VALUES ('a1', 'Katchi Sera', 'clean', 0, 0)")
        db.execSQL("INSERT INTO mobile_albums (id, title, artist_id, artwork_hash, created_at, updated_at) VALUES ('a2', 'Katchi Sera', 'dirty', 'abc', 0, 0)")
        db.execSQL("INSERT INTO mobile_tracks (id, album_id, artist_id, title, disc_number, duration_sec, genre, created_at, updated_at, is_provisional) VALUES ('t1', 'a1', 'clean', 'One', 1, 60, NULL, 0, 0, 0)")
        db.execSQL("INSERT INTO mobile_tracks (id, album_id, artist_id, title, disc_number, duration_sec, genre, created_at, updated_at, is_provisional) VALUES ('t2', 'a2', 'dirty', 'Two&#8236;', 1, 60, 'Tamil &amp; Pop', 0, 0, 0)")

        TagTextRepair.repair(db)

        assertEquals(listOf("Sai Abhyankkar", "Simon & Garfunkel"), names("SELECT name FROM mobile_artists ORDER BY name"))
        assertEquals(listOf("clean", "clean"), names("SELECT artist_id FROM mobile_tracks ORDER BY id"))
        // The two copies of the album became one, keeping the artwork.
        assertEquals(listOf("a1"), names("SELECT id FROM mobile_albums"))
        assertEquals(listOf("abc"), names("SELECT artwork_hash FROM mobile_albums"))
        assertEquals(listOf("a1", "a1"), names("SELECT album_id FROM mobile_tracks ORDER BY id"))
        assertEquals(listOf("One", "Two"), names("SELECT title FROM mobile_tracks ORDER BY id"))
        assertEquals(listOf("Tamil & Pop"), names("SELECT genre FROM mobile_tracks WHERE genre IS NOT NULL"))

        // Running again changes nothing.
        TagTextRepair.repair(db)
        assertEquals(2, names("SELECT id FROM mobile_artists").size)
    }
}
