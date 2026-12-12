![Граммофонъ](docs/assets/banner-readme.png)

# Граммофонъ

A small, fast YouTube Music client for Android — just the music.
Search, home mixes, your library, offline cache and background
playback, with no ads and no premium walls. The release APK is
about 1.3 MB.

<p align="center">
  <img src="docs/assets/screens/home.png" width="240" alt="Home">
  <img src="docs/assets/screens/player.png" width="240" alt="Player">
  <img src="docs/assets/screens/settings.png" width="240" alt="Settings">
</p>

## Features

- **Instant playback** — tapping another track switches immediately;
  the title, artwork and queue update in the same moment. Shuffle,
  repeat, playback speed (0.75x–2x) and a sleep timer included.
- **A queue you control** — reorder with the drag handle, play next,
  move, remove, or download any track from its long-press menu.
  A **Radio** toggle keeps similar tracks coming after the queue ends.
- **Lyrics** — synced lyrics where available (tap a line to jump
  there); plain lyrics otherwise.
- **Offline, two ways** — tracks you listen to are cached
  automatically (2/4/8 GB or off, pinned downloads never evicted),
  and explicit downloads keep the original audio bytes with embedded
  tags and cover art in M4A or MKA. No transcoding, no quality loss.
- **Your account (optional)** — sign in with a device code to browse
  Liked videos, history, Watch later, your movies and playlists.
- **Controls everywhere** — a mini-player on every screen and a
  media card with artwork in the notification shade.
- **Looks like yours** — system/light/dark theme plus four accent
  colors (teal, gold, red, copper) that restyle the whole app,
  dialogs and switches included.
- **Works on restricted networks** — four network modes, including
  a built-in DPI bypass that gets YouTube through ISP filtering
  with no VPN or external proxy.

## Installation

Requirements: **Android 8.0 or newer**. No Google account and no
Play services are needed to start listening.

1. Get the APK from [Releases](https://github.com/dimzon/YLight/releases).
2. Open the downloaded file and allow installation from your
   browser or file manager when Android asks.
3. Launch Граммофонъ from the home screen — the gramophone icon.

To update later, just install the newer APK over the old one;
your library, cache and settings stay put.

## Quick start

- **Home** shows your daily mix and shelves. **Search** finds
  tracks, albums and artists. **Library** holds likes, history,
  downloads and (once signed in) your YouTube playlists.
- Tap a track to play it right away. The mini-player along the
  bottom opens the full player: artwork, seek bar with buffered
  progress, transport, speed, sleep timer and the queue.
- Links from your browser (`youtube.com`, `music.youtube.com`,
  `youtu.be`) and shares open in YLight and start playback directly.
- Background playback keeps going with the screen off; pause or
  skip from the notification shade media card.

## Settings, in plain words

### Appearance

- **Theme** — follow the system, always light, or always dark.
- **Accent color** — teal (default), gold, red or copper, in both
  light and dark variants. Tabs, seek bar, switches, dialogs and
  the highlighted lyric line all follow it.

### Network

| Mode        | When to use it |
| ----------- | -------------- |
| System      | A normal direct connection. |
| DPI bypass  | Your provider blocks YouTube by hostname filtering. The app resolves addresses over DoH and connects with a decoy TLS hostname — no VPN or proxy needed. |
| HTTP proxy  | Route everything through your own HTTP proxy (host and port in Settings). |
| SOCKS proxy | Same, with a SOCKS proxy. |

### Quality, cache and downloads

- **Audio quality** can differ on Wi-Fi and mobile data.
- **Auto-cache** stores what you have listened to, so replays are
  instant and work offline. Pick a size limit (2/4/8 GB or off),
  allow caching on mobile data, or clear the cache anytime.
  Pinned downloads are never evicted by the cache limit.
- **Download format** — M4A (AAC) or MKA (Opus), your choice in
  Settings. Either way the original bytes are kept, with title,
  artist and cover embedded.

### History and sign-in

Signing in is optional. **Settings → Sign in** shows a short code
and a link: open the link on any device, enter the code, done.
Until you sign in, everything plays as a guest — and you choose
in Settings whether plays are reported to your YouTube account
(it feeds your recommendations everywhere).

## FAQ

**Is it audio-only?**
Yes. The player shows artwork, not video — less battery, less
traffic, and the screen can stay off while music keeps playing.

**Where do downloads live?**
In **Library → Downloads**, stored by the app itself. They play
offline anytime, tags and covers included.

**YouTube is blocked or "not available in your country".**
Set **Settings → Network → DPI bypass**. If that is not enough,
route through a proxy or VPN exit outside the blocked region
(HTTP/SOCKS modes above).

**A track has no lyrics, or they are not synced.**
Not every track has lyrics in the source catalog. When there are
no timestamps you still get the plain text; synced tracks let you
tap a line to seek.

**Does YLight send my listening history anywhere?**
Only if you sign in *and* enable history reporting in Settings.
Local history always stays on your phone either way.

**How big is it?**
The release APK is roughly 1.3 MB. The cache is the only thing
that grows, and only up to the limit you pick.

## For developers

## Build

- JDK 17 and Android SDK (see build-debug.bat for host paths)
- `build-debug.bat` / `build-release.bat` — assemble APKs
- `core-test.bat` — JVM data-layer tests (fixtures from real InnerTube responses)

## Architecture

- `core/` — pure Java data layer (InnerTube client, YouTube Music parsers,
  vendored MediaServiceCore DTOs with @JsonPath binding, SABR/UMP port,
  device-code login with pluggable Storage). No Android APIs.
- `app/` — Classic Views UI, Media3 playback service, networking glue. Tabs
  use presenters/controllers (`LibraryPresenter`, `LoginController`,
  `HistoryController`); views only render and show dialogs.
- Networking has four explicit modes in Settings: System (plain networking,
  for normal networks or an OS-level tunnel), DPI bypass (DoH plus a decoy
  SNI per connection: the blocked name never appears in the ClientHello while
  the real Host/:authority still selects the site), HTTP proxy and SOCKS
  proxy. The bypass transport lives in `core/net/FakeSni*` and `DohClient`.

## Library and offline

- `LibraryRepository` is the swappable index interface. On Android the default
  implementation is `SqliteStore` (one `ylight.db`: liked/disliked/history/
  downloads/playlists/search history, WAL). Legacy JSON documents in
  SharedPreferences are imported once and removed. Auth tokens and scalar
  settings stay in SharedPreferences (single KV values).
  `JsonLibraryStore` remains as the JVM-tested reference implementation.
  `LibraryModel` builds the Library rows and resolves taps, `LibraryActions`
  owns all mutations — both pure Java and covered by JVM tests.
- Downloads keep the original bytes (M4A/itag 140 preferred), no transcoding.
  Transfers resume with HTTP Range and retry on slow networks. On completion
  the container is remuxed in pure Java: MP4 gets `ilst` title/artist/cover,
  WebM gets Matroska Tags/Attachments; media payloads are copied byte-for-byte
  and a remux failure falls back to the original file. Remuxers live in
  `core/.../remux/` and are covered by JVM tests on synthetic fixtures.
- Local files play through `FileDataSource`; `StreamResolver` checks the index
  before going to the network.
- Automatic cache lives in `files/cache` (`CacheStore` in `ylight.db`, LRU
  eviction, 2/4/8 GB or off). It fills 45 s into playback, prefers a direct
  googlevideo URL (so it can run while SABR playback is active), falls back to
  SABR, and is indexed with its quality tier. `CacheService` keeps a persistent
  queue in SQLite and exposes progress, pause/resume and cancel in its
  notification. Pinned downloads in `files/downloads` are never evicted.
  `StreamResolver` uses a cached copy when its quality is at least the requested
  one (Wi-Fi and mobile have separate settings); otherwise it streams and the
  cache is replaced after the play. “Cache all” in a playlist/album queues the
  whole list.
- Play history is always recorded locally. Reporting to the YouTube account
  (watch time plus pause/resume/clear history, MSC-style endpoints) is opt-in
  in Settings; likes and dislikes are synced to the account when signed in.
- Signed-in users get the YouTube account library (`FEmy_youtube` via the TV
  client) in the Library tab: History, Your videos, Watch later, Your movies,
  Liked videos and every saved playlist as browsable sections with playback
  (works even where YouTube Music is geo-blocked). Parsers are JVM-tested on
  captured fixtures.

## Links and languages

- VIEW deeplinks (`youtube.com`, `m.youtube.com`, `music.youtube.com`,
  `youtu.be`) and `ACTION_SEND` text shares start playback directly
  (`DeepLinks` parser is JVM-tested).
- UI localized in English, Russian, Ukrainian and Belarusian. The Settings
  theme picker (system/light/dark) applies per-app by overriding uiMode, so
  the same `-night` resources serve all three modes.

## Size

R8-minified release APK: **~1.3 MB** (about 2.1 MB uncompressed, mostly
`classes.dex`). Under the 3 MB sporting target with room to spare.
`proguard-rules.pro` keeps the reflectively bound MediaServiceCore DTOs
(fields, generic signatures, no-arg constructors) intact.

## Icons and 3D model

The launcher icon is rendered from the procedural Three.js gramophone in
`tools/gramophone/` (446,764 triangles, 12-petal horn). The same source
builds an offline interactive viewer.

- `npm ci && npm run build` — standalone `index.html` viewer.
- `npm run render:icon` — transparent 768×768 icon master.
- `python build_launcher_icons.py` — adaptive icon resources.

The foreground exists only at `mipmap-xxxhdpi`; the adaptive XML always wins,
so no screen density can fall back to a stale bitmap. Details:
`tools/gramophone/README.md`.

## Status and known limitations

- Music home/search/radio use the guest WEB_REMIX surface. Where YouTube
  Music is geo-blocked ("isn't available in your country"), search falls back
  to the TV search surface (including the new `lockupViewModel` items), radio
  falls back to the WEB watch-next playlist, and Home shows the YTM notice.
  With an exit outside the blocked country the WEB_REMIX surface answers
  normally: Home shelves, search with album cards (`MPRE…`) and a dedicated
  Albums filter, artist pages via `channelVideos()` (TV page first, YTM
  fallback), and album tracklists from the two-column browse response
  (`secondaryContents` shelf) are all exercised in the app. HTTP proxy
  settings (Settings → Proxy) route the OkHttp clients through the chosen
  exit; YouTube Music's own signed-in library still needs WEB_REMIX auth
  (which rejects the TV bearer), so the regular YouTube account library
  (`FEmy_youtube`) covers server playlists, history and likes. Server
  playlist rename goes through TV `browse/edit_playlist`; create/delete stay
  blocked for the TV OAuth token (see PLAN).
- Direct `IOS_PRODUCER` URLs are the primary audio source; SABR/UMP remains a
  fallback for clients that only return a manifest. PoToken/attestation
  hardening can break SABR first — direct URLs are unaffected.
- Device-code login uses the public TV OAuth client; Google can revoke it
  upstream, credentials live in one place for replacement.
- Downloads keep the original audio bytes and remux only the container so
  tags and cover art ride along: M4A/AAC (default, ilst tags) or MKA/Opus
  (Matroska Tags + Attachments), selectable in Settings. No transcoding.

## License

GPL-3.0. Third-party components: see THIRD_PARTY_NOTICES.md.
