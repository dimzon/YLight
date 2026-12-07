# YLight

Minimal GPL-3.0 YouTube Music client for Android: search, home
recommendations/mixes, playlists, offline cache, background playback.
No ads, no premium gating, no WebView, no native code beyond the platform.

## Build

- JDK 17 and Android SDK (see build-debug.bat for host paths)
- `build-debug.bat` / `build-release.bat` — assemble APKs
- `core-test.bat` — JVM data-layer tests (fixtures from real InnerTube responses)

## Architecture

- `core/` — pure Java data layer (InnerTube client, YouTube Music parsers,
  vendored MediaServiceCore DTOs with @JsonPath binding, SABR/UMP port,
  device-code login with pluggable Storage). No Android APIs.
- `app/` — Classic Views UI, Media3 playback service, DPI-bypass ("KVN")
  networking glue.

## License

GPL-3.0. Third-party components: see THIRD_PARTY_NOTICES.md.
