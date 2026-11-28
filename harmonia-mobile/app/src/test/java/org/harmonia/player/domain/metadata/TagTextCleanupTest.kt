package org.harmonia.player.domain.metadata

import org.junit.Assert.assertEquals
import org.junit.Test

class TagTextCleanupTest {

    @Test
    fun `HTML codes written out as text become characters or disappear`() {
        assertEquals("Sai Abhyankkar", MetadataNormalizer.normalizeText("Sai Abhyankkar&#8236;"))
        assertEquals("Tom & Jerry", MetadataNormalizer.normalizeText("Tom &amp; Jerry"))
        assertEquals("Don't", MetadataNormalizer.normalizeText("Don&#39;t"))
        assertEquals("Don't", MetadataNormalizer.normalizeText("Don&#x27;t"))
        assertEquals("\"Live\"", MetadataNormalizer.normalizeText("&quot;Live&quot;"))
    }

    @Test
    fun `invisible direction marks are removed`() {
        assertEquals("Anirudh", MetadataNormalizer.normalizeText("‪Anirudh‬"))
        assertEquals("Song", MetadataNormalizer.normalizeText("﻿Song‎"))
        assertEquals(null, MetadataNormalizer.normalizeText("&#8236;"))
    }

    @Test
    fun `ordinary text, ampersands and joiners are kept exactly`() {
        assertEquals("R&B", MetadataNormalizer.cleanTagText("R&B"))
        assertEquals("Simon & Garfunkel", MetadataNormalizer.cleanTagText("Simon & Garfunkel"))
        assertEquals("AT&T; jingle", MetadataNormalizer.cleanTagText("AT&T; jingle"))
        // Zero-width joiner/non-joiner shape Indic scripts and emoji; they must survive.
        val malayalam = "ന്‍"
        assertEquals(malayalam, MetadataNormalizer.cleanTagText(malayalam))
        assertEquals("👨‍👩", MetadataNormalizer.cleanTagText("👨‍👩"))
        assertEquals("தமிழ்", MetadataNormalizer.cleanTagText("தமிழ்"))
    }

    @Test
    fun `bad numeric codes are dropped rather than crashing`() {
        assertEquals("ab", MetadataNormalizer.cleanTagText("a&#0;b"))
        assertEquals("ab", MetadataNormalizer.cleanTagText("a&#xD800;b"))
        assertEquals("ab", MetadataNormalizer.cleanTagText("a&#9999999;b"))
    }
}
