# Внешние референсы и репозитории

Зафиксировано 2026-12-10; дополнено 2026-12-20. Локальные клоны для изучения (в сборку не входят):

- `C:\Work\YM\firetube-ref`
- `C:\Work\YM\freetube-android-ref`
- `C:\Work\YM\quietplay-ref`
- `C:\Work\YM\reacttube-ref`
- `C:\Work\YM\ybmusictv-ref`
- `C:\Work\YM\youtubejs-ref`
- `C:\Work\YM\googlevideo-ref`
- `C:\Work\YM\kira-ref`
- `C:\Work\YM\tizentube-ref`
- `C:\Work\YM\youthub-ref`
- `C:\Work\YM\yts-poofingstream-ref`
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
- **googlevideo** — https://github.com/LuanRT/googlevideo
  MIT, TypeScript. Справочник протокола UMP/SABR: `.proto` `video_streaming`/`misc`
  (полный `UMPPartId` 0–72, `VideoPlaybackAbrRequest`, `ClientAbrState`,
  `StreamerContext`, `MediaHeader`, `FormatInitializationMetadata`,
  `BufferedRange`, `PartialSegment`, `SabrContextUpdate`/`SabrContextSendingPolicy`,
  `SabrSeek`, `SsapPlaybackInfo`, Onesie), `SabrStream`, `SabrStreamingAdapter`,
  `SabrUmpProcessor`, `getNextFallbackUrl` (`fvip`/`mn`), декодер `FormatXTags`
  (`drc`, `vb`, `lang`, `acont`). Использовать для сверки и тест-оракула нашего
  `SabrCodec`/`UmpReader`, не как эталон поведения. Кандидаты на проверку проводом:
  часть 59 `SABR_CONTEXT_SENDING_POLICY` + `write_policy` + `unsent_sabr_contexts`
  и очистка контекстов при reload/redirect; поля `ClientAbrState`
  (`elapsed_wall_time_ms`, `time_since_last_seek/action`, `media_capabilities`,
  `enable_sabr_host_fallback`); `partial_segments`/`media_start_time_ms` и новые поля
  `MediaHeader` (16–18) для докачки SABR; Onesie (`examples/onesie-request`:
  `/tv_config` → `onesieHotConfig`, AES-CTR+HMAC, `/initplayback`) как резервный
  путь получения player response.
- **Kira** — https://github.com/LuanRT/kira
  MIT, Vue + Shaka, демо на YouTube.js и googlevideo. End-to-end SABR для веба:
  `SabrStreamingAdapter` + `ShakaPlayerAdapter` (свой http/https scheme,
  синтетический DASH `toDash({is_sabr:true})`, `SabrUmpProcessor`, обрыв
  UMP-запроса после нужного сегмента), SABR-загрузчик на `SabrStream`, Onesie
  player-запрос с fallback на InnerTube `/player` и `reloadPlaybackContext` через
  Onesie, BotGuard без WebView (`Create`/`GenerateIT`/WebPoMinter, cold-start
  token), `proxy/deno.ts`. Полезно как карта связки reload/redirect/PoToken;
  код не переносить (web/Shaka, JS).
- **TizenTube** — https://github.com/reisxd/TizenTube
  GPL-3.0-only, userscript в YouTube TV web-app (TizenBrew/Cobalt), не клиент
  и не реализация плеера: SABR/PoT/`n` там нет. Полезно: актуальная TV-схема
  JSON (`lockupViewModel`, `tileRenderer`, `adSlotRenderer`, Shorts-маркеры),
  чек-лист рекламных полей TVHTML5 (`adPlacements`, `playerAds`, `adSlots`),
  flow «Not interested / Don't recommend channel» (`onLongPressCommand.
  showEngagementPanelEndpoint` → `panelId`/`params` → `/youtubei/v1/get_panel`
  → `feedbackToken` в `engagementPanelSectionListRenderer.content.listViewModel.
  listItems` → `/youtubei/v1/feedback` с `feedbackTokens`, затем
  `feedbackResponses[0].followUpDialog.dismissalFollowUpRenderer.reasons[]`),
  API SponsorBlock (`skipSegments/<sha256(videoID)[:4]>?categories=`) и DeArrow
  (`branding?videoID=`). `TizenTubeCobalt` — форк Cobalt с `h5vcc_tizentube`
  (`InstallAppFromURL`, `SetUserAgent`, …) — для нас бесполезен. Поведение
  проверять по проводу, не по коду TizenTube.
- **YouHub** — https://github.com/HelpFreedom/youthub
  GPL-3.0, Python/Node (ffplay-yt, kitty TUI). Консольный YouTube-клиент с
  SABR/PO-token/OAuth; полезен как набор практик и утилит, не как эталон:
  `sabr.py` — ранний чистый Python-клиент SABR (наблюдения: поля playhead/
  elapsed 28/29/36/39, width/height/bandwidth/max_height 18/19/23/59, вложенный
  UMP в MEDIA; имена/часть id устарели относительно googlevideo — сверять по
  проводу); `po_token.mjs`/`po_minter.mjs` — BotGuard без браузера (InnerTube
  `/att/get` `ENGAGEMENT_TYPE_UNBOUND`, bgutils-js+jsdom, GenerateIT
  `jnn-pa.googleapis.com`, content-binding по videoId vs visitor-bound, нюансы
  jsdom UA/`instanceof Function`); `scripts/patch_googlevideo.mjs` — патч
  `options.startAtMs` для перезапуска SABR с произвольной позиции (seek вне
  буфера); `sabr_bridge.mjs` — персистентный мост, n-decipher через youtubei.js,
  PR-кэш, fallback `/watch` → кэш; `pr_fetch.py` — 24 стратегии ротации
  TLS-отпечатков curl_cffi × прокси (HTML `/watch` + InnerTube ANDROID_VR/IOS/
  MWEB/TVHTML5/WEB_EMBEDDED_PLAYER), sticky state, bot-wall эвристики;
  `watchstats.py` — cookie-пинги `videostatsPlaybackUrl`/`videostatsWatchtimeUrl`
  (старт `state=playing`, 10/20/30 с, далее ~40 с с джиттером, финал
  `state=ended`; Bearer не атрибутирует историю — нужны cookie); `youthub/auth.py`
  (TV OAuth device grant) и `youthub/innertube.py`/`feed.py` (TVHTML5 home/search/
  next, `lockupViewModel`); `ump_extract.py`/`ump_inspect.py`/`proto_edit.py`/
  `proto_dump.py` — утилиты разбора UMP/protobuf для проб на проводе;
  `sponsorblock.py` — GET `/api/skipSegments?videoID=...&categories=...`,
  фильтр `actionType=skip`, кэш 24 ч.
- **YTSpoofingStream** — https://github.com/alithw/YTSpoofingStream
  Apache-2.0, Chrome MV3-расширение (vanilla JS). Про качество аудио YouTube:
  ITAG 774 — Opus ~256–301 kbps, >20 кГц — по их наблюдениям выдаётся только
  authenticated Premium через TVHTML5 (и мобильные YTM-клиенты); десктопный
  web / YTM web получают максимум 251 (~145–160 kbps) / AAC 141 (~256 kbps).
  Полезно как карта качества и TVHTML5-запроса (проверять проводом):
  TVHTML5 `/player` с OAuth Bearer несёт `context.user.audioQuality =
  AUDIO_QUALITY_HIGH`, `context.request.internalExperimentFlags`
  (`tv_high_quality_audio=true`, `html5_audio_quality=high`),
  `playbackContext.contentPlaybackContext.audioQualityPreference =
  AUDIO_QUALITY_HIGH` (+ `html5Preference: HTML5_PREF_WANTS`),
  `deviceCategory: TV`, `clientFormFactor: LARGE_FORM_FACTOR`, `deviceMake:
  Samsung`, `deviceModel: SmartTV`; visitorData не парить с web-сессией
  (иначе InnerTube срезает Premium-форматы). Их TV-клиент
  `clientVersion 7.20260728.17.00`, key `AIzaSyC9XL3ZjWddXya6X74dJoCTL-WEYFDNX30`;
  также ANDROID_MUSIC `7.27.52` (clientId 21), ANDROID `21.04.223`,
  ANDROID_VR `1.58.1`, WEB_REMIX `1.20260901.12.00`. SABR-запрос их TV-плеера:
  `ClientAbrState` поля 28 (playerTimeMs) и 40=1 (AUDIO_ONLY), init format f2,
  selected audio f16, ustreamer f5, streamerContext f19; URL `alr=yes&rn=N`;
  TV_RELAY-режим правит f16/f2 (251→774, подменяя lastModified); UMP parts:
  20/21/22/35, NextRequestPolicy f7 (playback cookie), redirect f1 — их id
  redirect (42/43/33) расходятся с googlevideo, не копировать. YTM Harvester
  (offscreen-iframe `music.youtube.com`, глушение `/api/stats/` и
  `/youtubei/v1/playback/` против TOO_MANY_STREAMS_PER_USER, hook `/player` и
  `videoplayback?itag=774`, удаление `serverAbrStreamingUrl`) — только идея,
  в нативном клиенте не нужен. Сверка с нашим TV `/player`: `pickSabrAudio`
  при HIGH (без капа) выберет 774, если он придёт в ответе; в нашем запросе
  сейчас нет `audioQualityPreference`/`context.user.audioQuality`/
  `internalExperimentFlags` — кандидат на проверку на проводе против
  SmartTube, не добавлять вслепую.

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
