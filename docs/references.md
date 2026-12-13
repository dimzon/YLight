# Внешние референсы и репозитории

Зафиксировано 2026-12-10. Локальные клоны для изучения (в сборку не входят):

- `C:\Work\YM\firetube-ref`
- `C:\Work\YM\freetube-android-ref`
- `C:\Work\YM\quietplay-ref`
- `C:\Work\YM\reacttube-ref`
- `C:\Work\YM\ybmusictv-ref`
- `C:\Work\YM\youtubejs-ref`
- `C:\Work\YM\ytm-9.35.54` (распакованный XAPK и jadx-выгрузка)
- `C:\Work\YM\youtube-tv-7.12.300`
- `C:\Work\YM\probe` (HTTP/JSON/protobuf-пробы)
- `C:\Work\YM\js-probe` (YouTube.js), `C:\Work\YM\grpc-probe` (venv с grpcio)

## Поведение YouTube и извлечение

- **NewPipeExtractor** — https://github.com/TeamNewPipe/NewPipeExtractor
  GPL-3.0, Java. InnerTube WEB/WEB_REMIX/visionOS, деобфускация `signature`/`n`,
  direct/DASH/HLS, поиск, плейлисты, каналы, миксы, музыкальные экстракторы
  (альбомы/артисты/песни). SABR не реализован. Полезно: парсеры YTM, логика
  продолжений RD-миксов, consent/visitor.
- **yt-dlp** — https://github.com/yt-dlp/yt-dlp
  Unlicense, Python. Источник наблюдений о клиентах YouTube; в QuietPlay
  используется `player_client=tv_simply`, потому что web-клиент отдаёт 403 на
  Range для itag-18 после SABR/PO-token rollout.
- **SmartTube** — https://github.com/yuliskov/SmartTube
  GPL-3.0. Основной референс поведения (32.93, `smarttube-lab`,
  `experiment/webview`); см. `AGENTS.md` и `smarttube-lab/docs/player-js.md`.
- **MediaServiceCore** — https://github.com/yuliskov/MediaServiceCore
  GPL-3.0. Ядро SmartTube: TV-клиенты, POT, SABR, парсинг ответов.

## Приложения и архитектура

- **FireTube** — https://github.com/PalmerinTek/firetube
  GPL-3.0, Kotlin/Compose/Media3/NewPipeExtractor. Stable-URI
  `firetube://track/<id>` с resolve-on-open и повтором на 403/410; LRU-кэш
  стримов с лимитом + невытесняемый кэш загрузок, ключ `id@quality`; импорт
  YouTube-плейлиста по ссылке; Firebase только для синка библиотеки.
- **FreeTube (Android, unix14)** — https://github.com/unix14/FreeTube
  CC BY-NC-ND 4.0 — **несовместима с GPL, код не переносить**. WebView вокруг
  `youtube.com` + `android-youtube-player` (IFrame), JS-перехват ссылок.
- **FreeTube (desktop, официальный)** — https://github.com/FreeTubeApp/FreeTube
  GPL-3.0, Electron. Другой проект, с Android-обёрткой выше не связан.
- **QuietPlay** — https://github.com/adampickering/quietplay
  MIT, SwiftUI/AVPlayer + Node/Fastify/Postgres/Redis/yt-dlp. Курируемый
  детский ТВ-режим без алгоритма; Redis-кэш URL (OK 4 ч, fail 15 мин, SWR),
  лимит 2 параллельных резолва, prewarm, `tv_simply`, фильтр Shorts.
- **ReactTube** — https://github.com/Duell10111/ReactTube
  GPL-3.0, TypeScript/Expo/React Native (`react-native-tvos`) +
  `@duell10111/youtubei.js` (форк YouTube.js, MIT). Apple TV/Android TV/
  телефоны, QR-логин, YT Music с лирикой, SponsorBlock, аудио-загрузки.
  Плейбек-лестница: VLC → SABR-HLS → generated HLS → YouTube HLS →
  progressive; локальный Swift media-server отдаёт HLS/SABR-сегменты.
  Важные замеры в `docs/plans/PLAYBACK_REWORK_PLAN.md`: TV `/player` мёртв и
  анонимно, и с логином (а `/next` работает); `TV_SIMPLY`/`IOS`/`VISIONOS`/
  `ANDROID_VR` дают прямые URL, `WEB`/`ANDROID` — SABR-only; bearer нельзя
  вешать на не-TV клиенты (400) — нужны отдельные анонимная и signed-in
  сессии; SABR работает без PoToken на IOS/VISIONOS/ANDROID/ANDROID_VR;
  «Sign in to confirm you're not a bot» привязан к IP, а не к сессии.
- **YouTube.js** — https://github.com/LuanRT/YouTube.js
  MIT, JS/TS. Публичный InnerTube-клиент: context, OAuth, endpoint builders
  (`playlist/create`, `playlist/delete`), JSON-поля `privacyStatus`,
  `videoIds`, `sourcePlaylistId`. С нашим OAuth-токеном create возвращает 400 —
  то есть проблема не в нашем коде, а в precondition/идентичности.
- **YBMusicTV** — https://github.com/mcvo1705/YBMusicTV
  Kotlin/Compose for TV, Media3, Hilt, Room, DataStore, NewPipeExtractor через
  OkHttp-адаптер. Лицензия не указана (по умолчанию все права защищены —
  код не переносить). Выбирает progressive audio (Opus в приоритете), кэширует
  URL 2 ч; если audio-only нет (SABR), падает на **muxed-видео** минимального
  разрешения. ASM-инструментация для `URLEncoder`/`URLDecoder` на API <33 —
  цена интеграции NewPipeExtractor при низком minSdk.

## UI-паттерны сторонних клиентов

- **YMusic 3.9.25** (`com.kapp.youtube.final`, подпись CN=Khang NT; артефакты
  реверса — `C:\work\reverse\ymusic-3.9.25\app.apk`). Главный UI-референс для
  экранов плейлиста/поиска/библиотеки. Шапка чужого плейлиста: заголовок и
  счётчики слева, круглые иконки справа — Save (`playlist_add` →
  `playlist_add_check`, когда уже сохранён), Edit только для своих, Share,
  Download и акцентная shuffle-play. Строка плейлиста в поиске: превью с
  бейджем числа треков, overflow только Share, тап открывает детали.
  Переносить только визуальные паттерны: реклама, плагины, динамические
  загрузки ffmpeg/плагинов и сетевые решения YMusic не копируются.

## Официальные клиенты (APK, для реверса)

- **YouTube Music 9.35.54** — распакован в `C:\Work\YM\ytm-9.35.54`
  (arm64 XAPK, base APK 61 МБ). Java-слой настоящий: запросы плейлистов —
  protobuf-RPC. Найдено в `classes4.dex`:
  `CreatePlaylistServiceRequest` (context, title, videoIds[], privacy enum,
  description, sourcePlaylistId, доп. строка; videoIds XOR sourcePlaylistId),
  `playlist/delete` (playlistId), `playlist/get_add_to_playlist`
  (videoIds XOR playlistId), `browse/edit_playlist` (playlistId + actions +
  params/bytes). Ещё эндпоинты: `get_generated_thumbnails`,
  `get_settings_editor`, `get_suggested_playlist_videos`,
  `poll_playlist_freshness`. Транспорт — REST+protobuf на
  `youtubei.googleapis.com` (`Content-Type: application/x-protobuf`,
  `X-GOOG-API-FORMAT-VERSION: 2`) с app key
  `AIzaSyAOghZGza2MQSZkY_zfZ370N-PUdXEo8AI` и bearer; gRPC-библиотека в APK
  есть, но плейлисты идут не через неё. JSON-поля — `privacyStatus`,
  `videoIds`, `sourcePlaylistId` (см. YouTube.js). MITM 2026-12-10 снял
  успешные `playlist/create` и `playlist/delete`: тело — context (field 1) +
  title (field 2)/playlistId (field 2), опц. videoIds (field 3), ответ 200.
  Официальный токен работает только со своим полным context; наш TV-OAuth-
  токен с тем же context получает `invalid argument`, а с TV/WEB-контекстом —
  `Precondition check failed`. То есть create/delete привязаны к OAuth-
  клиенту/сессии, а не только к телу запроса.
  Для запуска на arm32-боксе нужен armeabi-v7a вариант (versionCode 93554230).
- **YouTube for Android TV 7.12.300** — `C:\Work\YM\youtube-tv-7.12.300`
  (armeabi-v7a, 82 МБ). Java-слой — тонкая оболочка: playlist-эндпоинтов в dex
  нет; 68 МБ занимает `libchrobalt.so` (Cobalt/Chromium), assets —
  `cobalt_shell.pak`, `icudtl.dat`. UI и логика плейлистов — удалённое TV-веб-
  приложение/нативный Cobalt, статический разбор бесполезен: нужен MITM
  (и Cobalt может не доверять пользовательскому CA). На боксе уже стоит
  старая 2.1 (2022).

## Правила использования

- Идеи и ссылки — можно; код — только с учётом лицензии. GPL-3.0 совместима с
  YLight; CC BY-NC-ND 4.0 — нет (запрещает модифицированные версии и
  коммерческое использование).
- Для вопроса «что делает YouTube» референс — SmartTube lab, а не сторонние
  приложения; см. `AGENTS.md`.
