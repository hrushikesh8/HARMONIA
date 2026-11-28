# Harmonia Android: UI Revamp Tracker

This tracks the Android UI/UX revamp: what is planned, in what order, and a short
"what + why" note for every change that lands. It is meant to be read without
needing anyone to walk you through it.

## Design direction

- **Structure and behaviour (UX): Apple Music.** Simple bottom tabs, a Library that
  opens as a list (Playlists, Artists, Albums, Songs...), big artwork headers on
  album/artist/playlist pages, Now Playing as a full screen you swipe down to close.
- **Look (theme): Spotify-style.** Near-black neutral background, layered grey
  surfaces, and one accent colour used only where it means something (play,
  progress, the active tab, the song that is playing).
- **Accent: Soft Lavender.** `#A99BFF` on dark, deepened to `#5B4BC4` on light so it
  stays readable on white. Picked because the big players already own green
  (Spotify), red/pink (Apple Music, YouTube Music) and saturated purple (Deezer);
  a soft lavender is distinctive, calm and works with any album cover.

Areas: **UI** = how it looks, **UX** = how it behaves / is organised,
**BE** = data, playback engine or Android plumbing needed underneath.

Status: `Done` · `In progress` · `Planned`

## Phase 1: Foundation (everything else builds on this)

| # | Task | Area | Status |
|---|------|------|--------|
| 1.1 | Soft Lavender accent, Spotify-style dark neutrals, properly designed light theme | UI | Done |
| 1.2 | Theme choice: Follow system / Dark / Light | UX, BE | Done |
| 1.3 | Replace developer jargon in screen copy with plain language | UI, UX | Done |
| 1.4 | New font family: Figtree (bundled), no more monospace labels | UI | Done |
| 1.5 | Move to Compose Navigation, Apple-style bottom tabs, back keeps scroll position | UX, BE | Done |
| 1.6 | App icon and splash refreshed to the lavender identity | UI | Done |

## Phase 2: Signature screens

| # | Task | Area | Status |
|---|------|------|--------|
| 2.1 | Now Playing redesign: big artwork, swipe down to close, queue toggle, volume slider (lyrics toggle arrives with 4.3) | UI, UX | Done |
| 2.2 | Mini player restyle to match | UI | Done |
| 2.3 | Library landing list (Playlists, Artists, Albums, Songs, Folders, Favorites); sort is remembered and visible (Genres row arrives with 4.2) | UI, UX, BE | Done |
| 2.4 | Home sections: Recently played, Recently added, Rediscover, Top this month | UI, UX, BE | Done |
| 2.5 | Album page: hero artwork, Play / Shuffle buttons, Disc 1 / Disc 2 headers | UI, UX | Done |
| 2.6 | Artist page: hero header, top songs, albums | UI, BE | Done |
| 2.7 | Playlist page: artwork collage header, drag to reorder | UI, UX | Done |
| 2.8 | Search restyle and recent searches | UI, UX, BE | Done |

## Phase 3: Supporting screens and partly-working features

| # | Task | Area | Status |
|---|------|------|--------|
| 3.1 | Settings regrouped into clear sections, plain language | UI, UX | Done |
| 3.2 | Profile becomes "Your listening": readable stats, rated songs list | UI, UX, BE | Done |
| 3.3 | Equalizer works without music playing; save your own presets | UI, UX, BE | Done |
| 3.4 | Car Mode: progress/seek, favorite, landscape | UI, UX | Done |
| 3.5 | Format filter chips generated from your library (OGG, Opus, ALAC...) | UI, BE | Done |
| 3.6 | Album grid adapts to screen width / landscape / tablets | UI | Done |
| 3.7 | Queue: auto-scroll while dragging; strict "Play next" with shuffle on | UX, BE | Done |
| 3.10 | Restyle song / album / artist rows in category lists (still the older bordered cards) | UI | Done |
| 3.9 | Instrumented UI tests (`androidTest`) were already out of date before the revamp (expect a Settings tab, old copy); refresh them | BE | Done |
| 3.8 | Fix "not responding" on cold start (playback service started during app launch) | BE | Done |
| 3.11 | Faster first launch: Baseline Profile so the first screen appears quicker | BE | Done |

## Phase 4: New features

Build order chosen by Sagar: **4.1 → 4.4 → 4.5 → 4.2 → 4.3**, then the rest.

| # | Task | Area | Status |
|---|------|------|--------|
| 4.1 | Now Playing background tinted from album art | UI, BE | Done |
| 4.2 | Browse by genre and year | UI, UX, BE | Done |
| 4.3 | Lyrics (embedded tags or `.lrc` files, synced scrolling; LRCLIB as an optional online source) | UI, UX, BE | Planned |
| 4.4 | A-Z fast scroll, multi-select, undo after removing | UX, BE | Done |
| 4.5 | Playback options: crossfade, gapless, speed, volume normalisation | UX, BE | Done |
| 4.6 | Home-screen widget, app shortcuts, "Open with Harmonia" | UI, BE | Planned |
| 4.7 | Smart playlists, M3U import/export | UI, UX, BE | Planned |
| 4.8 | Move all text to `strings.xml` (translations) | BE | Planned |
| 4.9 | MusicBrainz enrichment (currently hidden) | UI, BE | Planned |

## Change log (what we did and why)

### 1.1 Soft Lavender theme
- **What:** Replaced the "Obsidian & Sonic Amber" palette in `design/theme/Color.kt`.
  Dark: neutral near-black `#121212` with grey surface steps (`#181818`, `#242424`),
  white/grey text, lavender `#A99BFF` accent. Light: white and soft lavender-grey
  surfaces with a deeper `#5B4BC4` lavender so it passes contrast on white.
- **Why:** The old blue-black + amber looked like a technical instrument. Neutral
  greys let album artwork carry the colour, the way Spotify does, and one accent
  makes "this is tappable / playing" obvious. All text/accent pairs are WCAG AA or better.
- Old colour names are kept as aliases, so no screen code had to change for this step.

### 1.2 Follow system theme
- **What:** Settings now offers Follow system / Dark / Light (default: Follow system).
  The old dark-mode switch value is migrated automatically.
- **Why:** Most people expect apps to follow the phone's dark mode; a hard dark/light
  toggle only made sense when the light theme was an afterthought.

### 1.4 Figtree font
- **What:** Bundled Figtree (one 62 KB variable font, SIL Open Font License, licence in
  `harmonia-mobile/third_party/figtree/OFL.txt`) and set it for every text style in
  `design/theme/Typography.kt`, including the styles Material buttons and dialogs use.
  Small labels ("Jump back in", "MP3") were monospace; they are now Figtree bold.
  Numbers use tabular figures so timers don't jitter.
- **Why:** Roboto plus monospace made the app feel like a technical tool. Figtree is a
  friendly geometric font, close in spirit to Spotify's, and bundling it means it looks
  the same on every phone and works offline.

### 1.3 Plain-language copy
- **What:** Rewrote about 95 on-screen strings across Home, Library, Search, Album, Artist,
  Playlists, Profile, Settings and Car Mode. Examples: "Sovereign Offline Audio Vault" became
  "Your music, on your phone"; "telemetry events logged locally" became "plays recorded on
  this phone"; all-caps headings like "LOCAL MEDIA CATALOG" became sentence-style ("Your music").
- **Why:** The old copy read like engineering docs (ADR numbers, SQLite, SAF). A music app
  should talk like one, the way Apple Music and Spotify do.

### 1.5 Compose Navigation
- **What:** Replaced the hand-rolled screen switching in `MainActivity` (a stack of boolean
  flags) with Navigation Compose 2.9.8 and the typed routes in
  `presentation/navigation/HarmoniaNavDestination.kt`. Each bottom tab is its own nested graph.
  Album, artist, playlist, profile, settings and car mode pages are pushed onto the open tab, and
  the tab bar stays visible on them. Re-tapping the open tab returns to its first screen.
- **Why:** Before, going back rebuilt screens from scratch and lost scroll position, and adding
  a screen meant touching a long chain of flags. Now every tab remembers where you were (open an
  album in Library, switch to Search, come back: the album is still open), which is the Apple
  Music behaviour, and new screens are one `composable<Route>` entry.

### 1.6 App icon
- **What:** Kept Hrushikesh's "H" resonance mark (`assets/brand/harmonia-mark.svg`) and recoloured it:
  lavender pillars and nodes, deeper lavender inner bars, white bridge, on an ink (`#121212`)
  tile. The mark is scaled into the adaptive-icon safe zone so no launcher shape clips it.
  Added a single-colour `ic_launcher_monochrome` for Android 13+ themed icons, and deleted
  the old pre-rendered `mipmap-*dpi/*.webp` icons, which are never used with `minSdk 26`.
  The launch splash picks the new icon up automatically.
- **Why:** The old background was Android Studio's default green grid template, and the mark
  was still in the pre-lavender blues. An ink tile matches the dark app and Spotify-style look.

### 2.1 Now Playing
- **What:** Replaced the bottom sheet with a full-screen Now Playing that slides up over the tab
  bar (`presentation/playback/NowPlayingSheet.kt`). Layout follows Apple Music: grabber and
  "Playing from <album>" header, artwork as large as the screen allows (eases back slightly while
  paused), title/artist with a heart, slim scrubber with elapsed / quality badge / remaining time,
  big lavender play button between previous/next with shuffle and repeat at the edges, a volume
  slider, and sleep timer / rating / queue along the bottom. The queue swaps in place of the
  artwork with a compact "now playing" header. Close with the chevron, Back, or a swipe down.
- **Volume:** New `MediaVolume.kt` drives the phone's media volume (the same one the hardware
  keys change) and listens for volume changes so the slider stays in sync. Unit tested.
- **Why:** The old sheet looked like a settings panel: medium artwork, all-caps labels, and
  rating/format crammed next to the title. Music apps make this screen the hero; this gives
  the artwork room and keeps the controls in the places people already know from Apple/Spotify.
- **Not yet:** lyrics (task 4.3) and artwork-tinted background (task 4.1).

### 2.2 Mini player
- **What:** The mini player (`presentation/playback/MiniPlayer.kt`) is now a floating rounded card
  with a small gap above the tab bar, instead of a full-width bar glued to it. Slightly bigger
  artwork, Figtree title, plain white play/pause (no lavender circle), and the progress shown as a
  thin lavender line along the card's bottom edge. Heart, previous, play/pause, next and the swipe
  gestures (left/right to skip, up to open Now Playing) are unchanged. Light mode gets a soft shadow.
- **Why:** Matches the new Now Playing and the floating mini players in Apple Music and Spotify.
  Keeping play/pause neutral leaves the lavender for progress, so the accent isn't overused.

### 2.3 Library landing list
- **What:** The Library tab now opens on a list (new `presentation/library/LibraryHomeScreen.kt`):
  Playlists, Artists, Albums, Songs, Folders and Favorites with counts, then a "Recently added"
  album grid. Each row opens that category as its own page with a back arrow (the existing
  `LibraryScreen` in a single-category mode, route `LibraryCategory`), so no list logic was
  rewritten. Each page shows "Sorted by ..." and tapping it changes the sort.
- **Remembered sort:** Songs, Albums and Artists sort orders are saved in user preferences
  (`getLibrarySort` / `setLibrarySort`) and survive leaving the page and restarting the app.
- **Playlists moved into Library:** the bottom bar is now Home, Search and Library (Apple Music
  style). Home's playlist shortcuts open Playlists inside the Library tab.
- **Why:** Five tabs plus a row of sub-tabs was a lot to scan. Apple Music's list makes each
  category one tap away, and a sort that resets every visit was a common annoyance.

### 3.8 "Isn't responding" on cold start
- **What:** The app used to connect to the playback service inside `HarmoniaApp.onCreate`, so the
  service built its audio player (ExoPlayer) on the main thread at the same moment the first screen
  was being drawn. Android's ANR reports showed the main thread stuck in exactly those two places,
  and the service missed its 20-second start deadline. Now `HarmoniaPlayerController` waits:
  `MainActivity` calls the new `PlaybackPort.ensureConnected()` once the first frame is drawn,
  `play()` / `setQueue()` connect immediately if needed, and a 5-second fallback connects when there's no
  UI at all (Android Auto, headset buttons) so listening history still works there.
- **Result:** 3 out of 3 cold starts on the emulator with no "not responding" (before: almost every
  launch). Playback verified working afterwards.
- **Still slow on the emulator:** the first screen takes ~20 s there because it's a debug build on
  software rendering. Real phones with a release build are much faster; task 3.11 would speed up
  the first launch further.

### 2.4 Home sections
- **What:** Home gains two sections. **Top this month**: your 5 most played songs in the last 30
  days, as a numbered list. **Rediscover**: songs played 3+ times that you haven't played in over
  a month. Order is now Recently played, Top this month, Recently added, Rediscover, Albums,
  Artists, Playlists, with sentence-case headings. Also fixed the "View Library" link, which sat
  above its heading instead of beside it.
- **Backend:** one new grouped SQL query, `ListeningEventDao.observeTrackPlayStats`, counts song
  starts per track (all-time, last 30 days, last played) from existing listening history; no
  schema change or migration. The selection rules live in `presentation/home/HomeSections.kt`
  and are unit tested.
- **Why:** The listening history was already being recorded but only fed "Recently played".
  These are the sections people expect from Apple Music / Spotify Home, built purely from what
  you played on this phone (no recommendations, nothing leaves the device).

### 2.5 Album page
- **What:** Rebuilt `presentation/album/AlbumDetailScreen.kt` in the Apple Music layout: large
  centred artwork with a soft shadow, title, artist (lavender, opens the artist page), year,
  then Play (lavender) and Shuffle (grey) side by side. Songs are a clean numbered list
  (artist shown under a title only when it differs from the album artist, e.g. features), with
  "Disc 1 / Disc 2" headers for multi-disc albums and a summary at the end
  ("12 songs, 48 min", formats, "Released 2014").
- **Behaviour:** The page now follows the library live (`AlbumDetailViewModel`), so a rescan or
  removed file updates it without leaving. A load failure now says "Couldn't load this album" with
  Try again, instead of the misleading "Album not found".
- **Also fixed (app-wide):** button labels ignored their button's colours because the `labelLarge`
  text style had a fixed colour. Removed it, so every Material button gets the right label colour
  (seen as white-on-lavender text in dark mode / dark-on-deep-lavender in light mode).
- **Why:** The album page is where people start most listening; Apple Music's layout puts the
  artwork and Play first and keeps the list quiet.

### 2.6 Artist page
- **What:** Rebuilt `presentation/artist/ArtistDetailScreen.kt` in the Apple Music layout: a large
  artwork header (artist image, or their newest album cover) that fades into the page, the name
  over it and a round lavender Play button; then "1 album · 3 songs" with Shuffle, **Top songs**
  (numbered, with "Show all N songs"), **Albums** (newest first) and **Appears on** (other
  artists' albums where they're featured, e.g. "feat.").
- **Backend:** Top songs reuse the play-count query from Home (`observeTrackPlayStats`), so they're
  your most played songs by that artist; with no plays yet they fall back to album order.
  `ArtistDetailViewModel` now follows the library live and shows a real error with Try again.
- **Why:** The old page was a long flat list. Apple Music leads with the artist, then the songs
  you actually play, then the discography, which makes big artists much easier to browse.

### 2.7 Playlist page
- **What:** Rebuilt `presentation/playlists/PlaylistDetailScreen.kt` in the Apple Music layout: a
  cover that becomes a 2x2 collage once the playlist has four different album covers, the name,
  description and "12 songs, 48 min", then Play / Shuffle. Songs show artwork, artist and length.
  Rename, delete and the new "Add songs" live in the ⋮ menu (plus an "Add songs" link above the list).
- **Reordering:** Drag the ≡ handle to move a song anywhere (saved once you let go, via the new
  `PlaylistDetailViewModel.moveTrack`), swipe a song sideways to remove it. Replaces the old
  up/down arrow buttons. Screen-reader users get "Move up" / "Move down" actions on each song.
- **Why:** Up/down arrows meant many taps to move a song more than one place; drag is what people
  expect from Apple Music, Spotify and our own queue editor.

### 2.8 Search
- **What:** Restyled `presentation/search/SearchScreen.kt`: big "Search" title, a filled rounded
  search box (keyboard Search key runs the search), pill filters (All, Songs, Albums, Artists,
  Playlists) shown only while searching. Before you type: **Recent searches** (tap to search again,
  ✕ to remove, Clear for all) and **Browse your library** tiles for Songs, Albums, Artists, Playlists
  and Favorites that open those pages.
- **Backend:** Up to 8 recent searches are saved in user preferences (`getRecentSearches` /
  `setRecentSearches`); a search is remembered when you press Search or open one of its results.
  Also fixed playlist results always saying "0 songs": the search query now counts songs
  (`PlaylistDao.searchPlaylistsWithCount`).
- **Why:** Apple Music's Search starts with your recent searches and browse categories instead of
  an empty page, which makes it useful even before you type.

### 3.1 Settings
- **What:** Rebuilt `presentation/settings/SettingsScreen.kt` as Apple-style grouped lists:
  **Appearance** (theme, keep screen on), **Playback** (shuffle and repeat defaults as
  Off / All / One song, sleep timer, Car Mode), **Sound** (equalizer), **Music library**
  (song count and size, add a folder, scan for new music, your sources, rescan everything) and
  **About** (version, privacy note). Each group has a short grey title and, where useful, a
  footnote. The developer spec rows (database, Media3, SDK levels) are kept but folded under
  "Technical details". Source types now read "Phone music library", "SD card or USB drive",
  "Folder you added" instead of "Internal MediaStore" / "SAF Folder Tree".
- **Why:** The old screen was five tall cards with all-caps titles and engineering terms; people
  scan settings by section and want short labels with a one-line explanation.

### 3.2 Your listening (Profile)
- **What:** Rebuilt `presentation/profile/ProfileHubScreen.kt` as "Your listening", like Apple
  Music Replay: stat tiles for minutes listened and plays in the last 30 days, songs and favorites;
  **Top artists** (tap to open the artist), **Top songs**, **Recently played** with real song names
  and "45 min ago" style times (the old dialog showed raw track IDs), **Your ratings** as a real
  list with stars (was just a count), and a "More" list for Favorites, Car Mode, Settings, Help
  and About. Removed the placeholder "Harmonia Listener" identity and the jargon-heavy dialogs.
- **Backend:** `ListeningSummary.kt` builds all of this from data already on the phone (the
  play-count query, recent listening events, ratings); minutes are approximate (song length x plays).
  Unit tested.
- **Why:** The listening history was being recorded but shown as a debug log. This turns it into
  something people actually want to look at.

### 3.3 Equalizer
- **What:** Your band levels are now saved (keyed by band frequency) and re-applied every time
  playback starts; before, any adjustment was lost when the audio session restarted. The phone's
  real band layout is remembered the first time music plays, so the bands can be adjusted even
  while nothing is playing (changes apply on the next play). You can **save your own presets**
  ("+ Save", name it, tap to apply, long-press to delete), shown before the phone's presets.
  Restyled the block: plain "Equalizer / On / Off" with a switch, pill presets, slim sliders with
  frequency and dB on one line; no all-caps status badge.
- **Code:** `EqualizerPersistence.kt` (layout, levels, presets + plain-text codec),
  new default methods on `EqualizerUserIntentSource` (stored in
  `SharedPreferencesEqualizerUserIntentSource`), `DefaultAudioEffectManager` records the layout,
  re-applies saved levels on attach and saves levels after band/preset changes,
  `SettingsViewModel` adds offline editing and user presets. Unit tested at all three layers.
- **Note for Hrushikesh (design change):** the intent store previously documented that *only* the
  master switch is persisted and "custom frequency profiles are explicitly excluded". This task
  needed that to change. To keep it safe: levels are matched by centre frequency (a different
  output device with other bands just ignores them), clamped to the device's range, and the engine
  still never invents a band layout — it only shows one the phone actually reported. Easy to revert
  if you prefer the old rule.
- **Why:** An equalizer that forgets your settings, and can only be touched while music plays,
  isn't really usable; saved presets are standard in every music player.

### 3.4 Car Mode
- **What:** Rebuilt `presentation/carmode/CarModeScreen.kt` from the mockup we agreed on. Bigger
  artwork, song title and artist with a large **favorite** button (56dp), a thick **progress bar
  you can drag to seek** (8dp track, big thumb, elapsed and "-remaining" time), and the same large
  previous / play / next buttons (play is 96dp). It now has a real **landscape layout** for phones
  mounted sideways: artwork on the left, title, progress and controls on the right. A small "Exit"
  pill replaces the old header.
- **Fix found while testing:** after the app restarted, pressing play could do nothing. The last
  song showed on screen, but the player service had connected before the saved queue finished
  loading from the database, so the service had an empty queue. `HarmoniaPlayerController` now
  loads the saved queue into the service when the restore finishes, and `play()` loads it first
  if the service is still empty. This affected the mini player and Now Playing too, not just Car
  Mode.
- **Why:** In a car you need a glance-and-tap screen: big targets, the time left in the song, and
  one tap to like a song. Most car mounts hold the phone sideways, so landscape matters.

### 3.10 Song, album and artist rows
- **What:** New shared rows in `presentation/components/MediaRows.kt`: `SongListRow`,
  `AlbumListRow`, `ArtistListRow`, `CollectionListRow` and `AlbumGridItem`. They follow the Apple
  Music style: no card or border, 48dp artwork, a regular-weight title and a grey "Artist · Album"
  line. Albums show as cover + title + artist with nothing behind them; artists get round photos
  and a chevron. Used by every Library category (Songs, Albums, Artists, Folders, Favorites) and by
  Search results, which still had the old bordered cards too. Folders became a flat row ("6 songs ·
  Music/...") that expands into normal song rows.
- **Removed from song rows:** duration, the "#3" track number and the tiny format tag. Apple Music
  lists don't show them, and the format is still visible through the format chips. The missing-
  storage labels ("Storage Unmounted" etc.) now show in place of the artist line, coloured.
  `TrackRowCard` keeps its name and parameters so the instrumented tests still compile.
- **Why:** Library and Search were the last places that looked like the old app; now every list
  uses one style.

### 3.5 Format chips from your library
- **What:** The format filter used a fixed list (ALL, MP3, FLAC, M4A, WAV), so OGG and Opus songs
  could never be filtered and empty chips showed for formats you don't have. Chips now come from
  the songs on screen, most common first, with counts ("MP3  120", "FLAC  14"). The row hides when
  there's only one format, and if the chosen format isn't in the list (e.g. after switching to
  Favorites) it falls back to "All" instead of showing an empty list. Chips restyled as pills.
- **Code:** `presentation/library/FormatFilters.kt` (`formatFilterOptions`,
  `effectiveFormatFilter`, `matchesFormat`), unit tested.
- **Not done:** ALAC can't get its own chip yet: it is stored in `.m4a` files and the scanner
  records the file extension, not the codec.

### 3.6 Album grid adapts to the screen
- **What:** The album grids (Library → Albums and "Recently added") used a fixed 2 columns, so
  covers became huge in landscape and on tablets. They now fit as many columns as allow 150dp each
  (`AlbumGridMinCellWidth`): 2 on a phone held upright, 5 sideways on a Pixel 8, more on tablets.
- **Why:** Same reason as Car Mode landscape: phones get turned sideways, and tablets exist.

### 3.7 Queue: auto-scroll while dragging, strict "Play next" with shuffle
- **Auto-scroll:** dragging a song in the queue (Now Playing) or in a playlist now scrolls the
  list when your finger reaches the top or bottom edge, faster the closer you get. Before, you
  could only move a song within the part of the list on screen. Shared helper
  `presentation/components/DragAutoScroll.kt`.
- **Play next with shuffle on:** ExoPlayer's default shuffle puts every added song at a random
  place, so "Play next" could play twenty songs later. The playback service now uses
  `service/PlayNextShuffleOrder.kt`: the queue you start is still shuffled, but songs inserted
  right after the current one play next, and songs added to the end play after everything already
  queued. Reordering the queue keeps who-plays-when intact (the default did not handle moves at all).
- **Tested:** unit tests for the shuffle order (insert, play next, add to queue, remove, move,
  clear) and the scroll speed. Not checked by hand on the emulator: the six 19-second test songs
  fit on one screen and end too fast to show either change.
- **Known gap:** with shuffle on, the queue list still shows songs in queue order, not play order.
  Showing the real shuffled order is a bigger change; worth doing as its own task.

### 3.9 Instrumented UI tests refreshed
- **What:** Ran all 117 instrumented tests (`app/src/androidTest`) on the emulator: 19 failed.
  Every failure was the test still expecting the old app: a Settings tab, "NOW PLAYING" /
  "TRACK RATING" headings, "PLAYING QUEUE (2)", the old error banner text, "Tracks (N)" counts
  written as "N tracks". Updated 8 test files to the current screens. Tests now reach Settings
  through Library → Profile → Settings, find tabs by their icon description, and open Now
  Playing by its close button. One test file was rewritten to test three tabs instead of five.
- **Real bug found:** the Settings folder rows said "1 songs". Fixed (`SettingsScreen.kt`).
- **Heads-up for whoever runs them:** several tests wipe the app's real database in their setup
  (`deleteAllTracks`), so run them on an emulator, not your own phone, and rescan afterwards.
  Run them with `adb shell am instrument` (or `connectedDebugAndroidTest`, which also uninstalls
  the app at the end).

### 3.11 Faster first launch: Baseline Profile
- **What:** New `:baselineprofile` module. `BaselineProfileGenerator` launches the app and walks
  Home → Search → Library → Songs; the plugin turns the code that ran into
  `app/src/release/generated/baselineProfiles/baseline-prof.txt` (about 26,500 rules, 2,500 of them for Harmonia code) plus `startup-prof.txt`, which ship inside the release APK.
  `androidx.profileinstaller` (added to `:app`) installs it on first launch, so Android runs
  that code pre-compiled instead of interpreting it while it warms up.
- **Regenerate** after big UI changes: `./gradlew :app:generateBaselineProfile` with a device or
  emulator (API 28+) connected. It is not regenerated on every build.
- **Measure:** `StartupBenchmark` compares cold start with no pre-compiled code against the
  profile. Run `./gradlew :baselineprofile:connectedBenchmarkReleaseAndroidTest` on a real phone
  (emulator timings are not trustworthy, so no numbers are recorded here yet). Google reports
  typical gains of around 30% on first launch.
- **Build notes:** Benchmark / Baseline Profile 1.5.0, profileinstaller 1.4.1, UiAutomator 2.4.1.
  The plugin adds `nonMinifiedRelease` and `benchmarkRelease` build types; only those two are
  signed with the debug key so they can be installed for profiling. The real release build's
  signing is unchanged.

### 4.1 Now Playing tinted from the album art
- **What:** Now Playing's background now takes its colour from the cover: a gradient from the
  cover's colour at the top fading into the normal background by the controls, cross-fading when
  the song changes. Dark mode gets a deep, muted version of the colour; light mode a pale one, so
  text contrast stays the same as before. Covers with no real colour (black-and-white, grey) and
  songs without art keep the plain background.
- **How:** `presentation/playback/ArtworkTint.kt`. The cover is loaded at 64px, pixels are grouped
  by hue, grey / near-black / near-white pixels are ignored (so a white border or black background
  doesn't pick the colour), and the most common vivid hue wins. Results are cached per cover. No
  new library (we didn't add AndroidX Palette). Unit tested.
- **Why:** It's the most recognisable touch of Apple Music and Spotify's player and makes each
  song feel different, for very little code.
- **Also (Sagar's feedback):** the volume slider looked as heavy as the song progress bar. Volume
  is now a quieter 3dp grey track with a smaller thumb; the lavender progress bar leads. Both
  thicken while you drag them so it's clear you've grabbed them.

### 4.4 A–Z fast scroll, multi-select, undo
- **A–Z bar:** when Songs, Favorites, Albums or Artists are sorted alphabetically (by title,
  artist or name), an A–Z strip appears on the right like Apple Music. Tap or drag over it to jump;
  a bubble shows the letter under your finger and the phone ticks as you pass letters. Letters
  with songs are lavender, empty ones grey (tapping an empty letter goes to the next one with
  songs). Accents are ignored (É files under E) and numbers/symbols go under #. Screen readers get
  a "Jump to X" action per letter. `presentation/components/AlphabetScroller.kt`, unit tested.
- **Multi-select:** a **Select** button next to "Sorted by" in Songs and Favorites. Tap songs to
  tick them ("3 songs selected", Select all / Clear, Done; Back also exits), then: Play, Play next,
  Add to queue, Add to playlist (the playlist dialog now takes several songs: "Add 3 songs to
  playlist") and Add to / Remove from favorites. Hearts and menus hide while selecting.
- **Undo:** removing a song from the queue (swipe in Now Playing) or from a playlist (swipe) now
  shows "Removed "Song"" with an **Undo** button, which puts the song back exactly where it was.
  The player gained `insertIntoQueue(index, songs)` for this; playlists re-add and move the song.
  New `QueueEditingTest` drives the real player controller against a fake player and checks the
  app's queue and the player's own list stay identical through remove, undo, add and play-next.
- **Also:** the snackbar was Material's white bar with grey text (hard to read); it now uses
  Harmonia colours with a lavender action. Volume/progress slider dots now sit exactly on the line.
- **Seen once, not reproduced:** on the emulator, rapid queue edits right at a song change left the
  player one song out of step with the queue list. The unit tests above don't reproduce it; keep an
  eye out on a real phone.

### 4.5 Playback options: speed, fades, volume levelling, gapless
- **What (Settings → Playback):** **Playback speed** 0.75× to 2× (voices keep normal pitch),
  **Fade between songs** Off / 3s / 6s / 10s, **Volume levelling** (on/off) and a **Gapless
  playback** row showing On, or "Off while fading" when a fade is chosen. Changes apply straight away, even mid-song.
- **How:** a small gain stage (`service/audio/GainAudioProcessor.kt`) sits inside ExoPlayer's
  audio pipeline, in front of ExoPlayer's own speed processing. Levelling and fades multiply the
  audio there and glide smoothly (no clicks). It is separate from the player volume (which the sleep
  timer fades) and from the system equalizer, so none of them fight. `PlaybackOptionsBinder`
  in the playback service applies the saved options, reads each song's tags and steps the fade.
- **Volume levelling** uses ReplayGain tags from the files (MP3 TXXX, FLAC/Ogg comments, MP4
  freeform atoms, Opus R128), track gain first, album gain if that's all there is, and never boosts a
  song past its peak (no clipping). **Songs without these tags play unchanged.** Many libraries
  are tagged by tools like foobar2000, MusicBrainz Picard or beets; measuring loudness ourselves
  during the library scan would be a later improvement.
- **Fades, honestly:** ExoPlayer plays one song at a time, so this is a fade-out then fade-in, not
  an overlapping crossfade (that would need two players and a mixer). With 3s: the last 3 seconds
  of a song fade to silence, the next song starts straight away (no gap added) and its first 3
  seconds fade in. Fades happen whenever a song plays on into the next, **including tracks of the
  same album** (Sagar's call; the first version skipped those to keep gapless albums seamless).
  No fade after a manual skip, on repeat-one, or for songs shorter than 3x the fade.
- **Gapless:** ExoPlayer already removes encoder gaps (MP3 LAME/iTunes info, AAC); nothing to
  switch on. Settings shows it as On, or "Off while fading" since fades now apply to every song.
- **Checked:** on the emulator the player reported speed 1.5 and played on into the next song with
  fades and levelling on. The emulator has no sound, so how the fades and levelling *sound* still
  needs a listen on a real phone. 11 unit tests: tag reading, gain maths, fade curve, the gain
  stage on real sample buffers (scaling, clamping, smooth glide) and the Settings labels.

### 4.2 Browse by genre and year
- **What:** two new rows in the Library list, **Genres** and **Years**, and matching tiles in
  Search → Browse. **Genres** is an alphabetical list with the A–Z bar ("Rock · 12 songs · 3
  albums"); a genre opens with Play / Shuffle, its albums in a row, then its songs. **Years** shows a
  tile per decade ("1990s · 24 songs"); a decade opens with Play / Shuffle and its songs grouped by
  year, newest first. Songs with no year are counted underneath ("6 songs without a year aren't
  shown here").
- **Messy tags handled:** genres and years were already saved from the files' tags (no database
  change), but tags are inconsistent, so `presentation/browse/BrowseGrouping.kt` cleans them up when
  grouping: "Rock; Pop", "Rock/Pop", "Rock, Pop" count as two genres (the song appears in both);
  old numeric ID3 codes like "(17)" become "Rock"; "rock" and "Rock" merge (shown with the
  capitalised spelling); placeholders like "Unknown"/"Other" are ignored; a song with no year uses
  its album's year; impossible years are ignored. Unit tested.
- **Checked** on the emulator with six extra test songs tagged with different genres (including
  "Jazz/Blues", "(8)" and "rock") and years 1959/1986/1994 (emulator-only test files, not in the
  repo).
- **Why:** with a big local library, "what kind of music" and "music from when" are the two most
  natural ways to dig in after artist and album.

### Follow-up fixes (before the first phone build)
- **Playlists list:** flat rows like every other list, with each playlist's cover (its own art, else
  its first song's), "songs" instead of "tracks", and an Apple-style **New Playlist…** first row in
  place of the "New" button.
- **Permission, scan and empty screens:** one plain message style (round icon, title, one line,
  pill button), no bordered cards. Wording rewritten: "Let Harmonia find your music … Nothing leaves
  your phone" / "Allow access"; "Turn on music access in Settings" with the exact path; "Couldn't
  look for songs" / "Try again"; "No songs found"; "Browse songs". Technical scan errors ("3
  file(s) failed during reconciliation") are shown in plain words ("Some songs couldn't be read.
  The rest of your library is fine."). Status lines above lists lost their borders.
- **Queue with shuffle on:** now lists songs in the order they will actually play (read from the
  player's shuffle order), says "11 up next · shuffled", and hides drag handles (reordering a
  shuffled list would be confusing; swipe to remove still works). Checked: pressing Next plays the
  songs in exactly the listed order.
- **Library refills itself if emptied:** the launch scan is incremental ("what changed since the
  last checkpoint?"). If the song list was ever emptied while the checkpoint survived (cleared
  data, a failed migration, or the instrumented tests), it never refilled. An empty library now
  always gets a full scan. Found while testing the first optimized build; unit tested.
- **Small wording:** the playlist "Add songs" picker's "Search catalog" box is now "Find a song".
- **First optimized (release-style) build checked on the emulator:** R8-shrunk, with the Baseline
  Profile, 3.5 MB; launched, scanned, played, Now Playing / Genres / Years opened, no crashes or
  missing-class errors.

### How to build for a phone
- **Test build (optimized, installs anywhere):** `.\gradlew :app:assembleBenchmarkRelease` →
  `app/build/outputs/apk/benchmarkRelease/app-benchmarkRelease.apk`. This is the release build
  (shrunk + Baseline Profile) signed with the debug key, like `flutter build apk --release`.
- **Debug build (fastest to build, slower to run):** `.\gradlew :app:assembleDebug` →
  `app/build/outputs/apk/debug/app-debug.apk`.
- **Real release (for sharing / Play Store):** set `HARMONIA_KEYSTORE_PATH`,
  `HARMONIA_KEYSTORE_PASSWORD`, `HARMONIA_KEY_ALIAS`, `HARMONIA_KEY_PASSWORD`, then
  `.\gradlew :app:assembleRelease`. Without them the release APK is unsigned and won't install.
- Install over USB with `adb -d install -r <apk>` or copy the APK to the phone and open it.

### Phone-test feedback (Sagar and Hrushikesh)
- **Home buttons wrapped mid-word** ("Track" / "s"): the three buttons had fixed width shares, so on
  narrower phones or with bigger system font the label didn't fit. Buttons are now as wide as their
  label, never wrap, and the row scrolls sideways if it ever runs out of room. Checked at 1.3x font.
  "Tracks" is now **"Songs"**, matching the rest of the app.
- **"Songs" opened the last Library page** (e.g. Genres) instead of the song list: it switched to the
  Library tab, which restores wherever you left it. It now opens the Songs list directly, with Back
  going to the Library list. (The Library tab itself still remembers your place, like Apple Music.)
- **Swipe actions on songs (agreed behaviour):**
  - **Right to left → Play next** in every song list (Songs, Favorites, Search, album, artist,
    genre, decade, playlist). The row springs back; a message confirms ""Song" plays next" (or
    starts playing if nothing is queued).
  - **Left to right → Remove from playlist**, playlists only, with **Undo**.
  - A coloured hint shows behind the row while swiping; both actions are also available to screen
    readers. Shared component: `presentation/components/SongSwipeActions.kt`. Swiping is off while
    selecting songs. The Now Playing queue keeps its own swipe-to-remove.

### Phone-test feedback, round 2
- **No cover on the lock screen / notification:** every song told Android its cover was at
  `content://org.harmonia.player.artwork/<hash>`, but nothing in the app answered that address,
  so Android showed a placeholder. Added `ArtworkContentProvider` (read-only, not exported, only
  plain hash names accepted) and made in-app songs carry the same address, using the file's hash
  when a song has no separate art hash. Checked: the media notification now carries the cover
  bitmap. (This also gives Android Auto a working address later.)
- **Playlist thumbnails:** a playlist with no cover of its own shows a **2x2 collage of four
  different song covers** (Amazon Music / Spotify style), or the first song's cover if it has fewer
  than four. Shared `presentation/components/PlaylistCover.kt`, used on Home, the Playlists list and
  the playlist page. Checked with a 4-song playlist.
- **Home order:** Recently played → **Playlists** → Top this month → Recently added → Rediscover →
  Albums → Artists (Playlists used to be last). "1 playlists" / "1 albums" plurals fixed.
- **Cut-off first letter under Home cards** ("3 tracks" showed half a "3", "Samsung" lost its "S"):
  the song, album and playlist cards rounded the corners of the *whole card*, so the rounded
  bottom-left corner sliced the last line of text. Only the artwork is rounded now. Playlist cards
  say "songs".

### Phone-test feedback, round 3
- **Leftover HTML codes in tags** (an artist showed as "Sai Abhyankkar&#8236;"): some files carry
  web text pasted into their tags. `MetadataNormalizer.cleanTagText` now turns HTML codes back into
  characters (`&amp;` → `&`, `&#39;` → `'`) and drops invisible text-direction marks (U+200E/F,
  U+202A–E, U+2066–9, U+061C, BOM, zero-width space). Zero-width joiner/non-joiner are kept on
  purpose: Indic scripts (Tamil, Malayalam, Hindi) and emoji need them. Plain "R&B" / "AT&T" stay
  as they are.
  Songs already in the library are fixed by `data/local/TagTextRepair.kt`, which runs when the
  database opens (a rescan wouldn't help: it skips files that haven't changed). It only touches
  rows that still contain "&" or a direction mark, and if a cleaned artist name matches an existing
  artist, the two are merged (songs and albums move over, duplicate albums merge keeping the cover).
  No schema change, so no migration. Device test: `TagTextRepairTest`.
- **Single years, not just decades:** the Years page now has a **Decades** section and a **Years**
  section (a pill per year with its song count, newest first). Tapping a year, or a year heading
  inside a decade page (now with a ›), opens a page with just that year's songs, Play and Shuffle.
  New route `YearDetail(year)`.
- **Search tab reopened the last page** (open Playlists from Search, go Home, tap Search → still on
  Playlists). Home and Library still come back where you left them (Apple Music behaviour), but
  Search now always opens on the Search page itself: `NavigationTab.keepsPlace` is false for Search,
  so its pages aren't saved when you leave and aren't restored when you come back.

## Decisions and ideas checked

### Telegram music bot as a song source (checked, not adopted)
- **Idea:** Use a Telegram bot (e.g. @Shazam_music_downloader_bot) to fetch songs and lyrics
  instead of YouTube extraction.
- **Finding:** Bots can't talk to bots, so the app would have to log in as the user's own
  Telegram account (TDLib/MTProto) and script chats with an anonymous bot. That risks the
  user's account under Telegram's API terms, breaks whenever the bot changes or disappears,
  and the audio is almost certainly unlicensed, which Google Play treats as a policy violation
  (same problem as YouTube extraction).
- **Decision:** Keep Harmonia playing files the user already has. For lyrics, look at LRCLIB
  (open synced-lyrics database) in task 4.3; for metadata, MusicBrainz (4.9).

## Done before this tracker (PR #1)
Song menu (Play next, Add to queue, Add to playlist, Go to album/artist), queue editor
(drag to reorder, swipe to remove), mini player swipe gestures and Previous button,
faster artwork loading while scrolling, plus fixes for search, folders, artist credits,
profile counts and light-theme text colours.
