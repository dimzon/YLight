# Third-party notices

YLight is distributed under GPL-3.0 (see LICENSE).

## MediaServiceCore (MIT)
The JSON-path DTO classes under `core/src/main/java/com/ylight/app/core/model/`
are vendored from https://github.com/yuliskov/MediaServiceCore (MIT License),
with mechanical changes only (package names, annotation imports, helper
stand-ins). The original license text follows.

MIT License

Copyright (c) yuliskov

Permission is hereby granted, free of charge, to any person obtaining a copy
of this software and associated documentation files (the "Software"), to deal
in the Software without restriction, including without limitation the rights
to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
copies of the Software, and to permit persons to whom the Software is
furnished to do so, subject to the following conditions:

The above copyright notice and this permission notice shall be included in all
copies or substantial portions of the Software.

THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
SOFTWARE.

## InnerTubeX (GPL-3.0)
The SABR/UMP protocol implementation in `core/src/main/java/com/ylight/app/sabr/`
is a Java port of https://github.com/MetrolistGroup/innertubex (GPL-3.0).

## AutoEq (MIT)
The parametric profiles under `core/src/main/resources/autoeq/` are taken
from https://github.com/jaakkopasanen/AutoEq (MIT License, Copyright (c)
2018-2022 Jaakko Pasanen); measurements by oratory1990. See
`core/src/main/resources/autoeq/README.txt`.

## OkHttp
Apache License 2.0 — https://square.github.io/okhttp/

## AndroidX Media3
Apache License 2.0 — https://github.com/androidx/media

## Fonts (SIL Open Font License 1.1)
The optional Play and PT Sans Narrow UI fonts in `app/src/main/res/font/`
are taken from the sibling Rutorushka project. Full license texts ship in
`app/src/main/assets/fonts/OFL-Play.txt` and
`app/src/main/assets/fonts/OFL-PT-Sans-Narrow.txt`.

## ytm-rs / Aeri (GPL-3.0)
Parts of YLight are Java ports of ytm-rs / Aeri (https://github.com/grapedjuice/ytm-rs,
v0.5.0, as combined in https://github.com/rzkydrk/Kinada, GPL-3.0-only):
- `library/DitheredShuffle.java` - port of `ui/shuffle.rs`.
- `dsp/LoudnessNormalization.java` - port of `audio.rs` Normalize levels/gain rule.
- `dsp/Reverb.java` - port of `audio/reverb.rs` (Freeverb).
- `player/Heatmap.java` - port of Kinada `heatmap.rs` ("Most replayed" graph shaping); legacy `decoratedPlayerBarRenderer.markersMap` shape as found in Foxtended (foxi69/youtube-webos).
- `innertube/Comments.java` - port of Kinada `comments.rs` (read-only comments parsing).
- `innertube/LiveChat.java` and the feedback/notification parsing in
  `innertube/AccountActions.java` - modeled on ytnative (https://github.com/danzig666/ytnative,
  GPL-3.0) `live_chat.rs` and `actions.rs`, reimplemented in Java.

## Better Lyrics / @braccato (MIT)
`lyrics/WordLyrics.java` parses Apple-style TTML word-synced lyrics in the
shape served by Unison / the Better Lyrics API (https://github.com/better-lyrics/braccato,
MIT License), reimplemented in Java (no code copied).
