# YLight — статус и план (2026-12-08)

Минимальный GPL-3.0 клиент YouTube Music: чистая Java, без натив-кода и WebView в UI,
Classic Views, minSdk 26, device-code логин, fake-SNI DPI-bypass, офлайн-кэш без транскодинга.

## Сделано (коммиты)
- Скелет, плеер + SABR-ядро, fake-SNI DPI-bypass (KVN удалён)
- Логин device-code, аккаунт-библиотека, подсказки поиска, тема (system/light/dark)
- Home fallback: ТВ-рекомендации при geo-блоке Music
- Иконка (adaptive vinyl), опция скачивания M4A/MKA
- SABR: next-request-policy backoff (350b6bb)

## Сделано ранее (2026-12-07..10, всё в коммитах)
- **POT-инфраструктура (core)**: `PoTokenProvider`/`PoTokenStore` — кэш по identifier,
  TV-identity геттеры (`tvVisitorData()`, `livingRoomPoTokenId()`), JVM-тесты
- **SabrBootstrap**: `visitorData` + `poToken` в стример-контексте (поле 2),
  X-Goog-Visitor-Id, backoff
- **WebViewPoToken (app/potweb, изолированный кусок)**: TV-флоу SmartTube
  (TvPoTokenWebView4): tv_config requestKey → /tv livingRoomId+visitor →
  po_token2.html (локальная страница) → att/get(TVHTML5) challenge → GenerateIT →
  минт до ≤120 символов (trusted). **Проверено на стенде**: доверенный токен 120
  симв. с первой попытки, сессия ~12 ч, кэшируется между запросами
- **YtMusic**: two-token flow в SABR-pass; сейчас первичный путь скачивания
  переключён на **TVHTML5_SIMPLY** (работает без POT) — ещё не проверен end-to-end
- **InnerTube**: visitorData propagation (responseContext), `callRaw` для нестандартных
  тел, TV watch-referer
- **Debug TestDownloadActivity**: `am start -n com.ylight.app/com.ylight.app.debug.TestDownloadActivity
  --es videoId … --es format mka` — закачка без прокликивания UI (только debug-сборка)

## Закрыто 2026-12-10 — MKA >60s / LOGIN_REQUIRED

Причина была не в SABR и не в PoToken: `InnerTube.call` подписывал bearer-токеном
только не-playback TV-запросы (`!playback`), поэтому TV `/player` уходил
анонимным и получал `LOGIN_REQUIRED`. Референс SmartTube 32.93
(`smarttube-lab`, `experiment/webview`) с тем же токеном, треком и сетью
подписывает `/player` и получает `200 OK` + `serverAbrStreamingUrl`
(см. `smarttube-lab/docs/player-js.md`, `mitm/st-ref-login.log`,
`mitm/ref-player-request.json`).

Исправлено: bearer прикрепляется ко всем TVHTML5-запросам, включая `/player`.
Проверка end-to-end: `TestDownloadActivity --es videoId WjqYTpE6Qdg --es format mka`
→ TV `/player` 200 (attested), SABR до `seq=24`/`endMs=239221`, все ответы
`200`, `protection=1`; файл `WjqYTpE6Qdg.mka` 4 124 618 Б (полный трек).

## Дальше (roadmap)
1. Дожать MKA >60s (SIMPLY-путь или TV+pot как у 32.80) → проверить закачку
2. Воспроизведение 251 через тот же источник (музыка/рекомендации/миксы)

### Плеер и очередь
- Очередь воспроизведения: текущая очередь на экране (список, текущий трек)
- shuffle / repeat (один/все) / next-prev — проверки и полировка
- «Далее из…» / радио по треку (похожие), автопереход по миксам
- Переупорядочивание очереди, удаление из очереди, «играть следующим»
- Аудио-фокус/наушники, восстановление очереди после kill процесса
- **«Микс дня»** (e57f146): кнопка на главной, до 3 сидов из истории/лайков
  (разные исполнители) → радио → round-robin без дизлайков, до 25 треков
- **Миксы аккаунта «Музыка»** (22cad34): секция из TV `FEtopics_music`
  (`tileRenderer.watchEndpoint`), точный RD id (`RDGMEM…`/`RDEM…`, не `RD`+
  videoId). Watch-next: TV и WEB_REMIX дают 403, обычный WEB next отдаёт
  ~24 трека; очередь играет с сида

### Плейлисты
- Локальные плейлисты: создать/переименовать/удалить, добавить трек
  (из «…»-меню трека), сортировка, обложка плейлиста
- «Понравившиеся»: лайк/дизлайк трека (сервер + локальный кэш)
- **Серверные YT-плейлисты (67c0e0a)**: раздел «Плейлисты YouTube» в
  библиотеке (TV `FEplaylist_aggregation`, `tileRenderer`), открытие
  `VL<id>` и треки из `tileRenderer.watchEndpoint`; добавление/удаление через
  `browse/edit_playlist` (ACTION_ADD_VIDEO / ACTION_REMOVE_VIDEO_BY_VIDEO_ID).
  YTM-библиотека на стенде отдаёт пустое состояние, поэтому основной путь — TV,
  как у референса. Liked videos редактируется через `like/like`, не
  `edit_playlist`.
- **Создание/удаление серверных плейлистов — заблокировано (2026-12-10,
  MITM официального YTM 9.35.54)**: снят реальный запрос. `playlist/create` —
  REST+protobuf на `youtubei.googleapis.com` (`Content-Type:
  application/x-protobuf`, `X-GOOG-API-FORMAT-VERSION: 2`, UA
  `com.google.android.apps.youtube.music/9.35.54…`, app key в URL нет), тело
  `field1=context`, `field2=title`, опционально `field3=videoIds`; ответ 200,
  `field2=playlistId`. `playlist/delete` — `field1=context`,
  `field2=playlistId`; 200. Официальный токен + его полный context создаёт и
  удаляет (проверено, тестовый плейлист `YLightGBCreate1щ` создан и удалён).
  Но тот же context с нашим TV-OAuth-токеном → `400 invalid argument`
  (context/сессия привязаны к токену), а наш TV-context (с visitor и без) →
  `400 Precondition check failed`; WEB/ANDROID_MUSIC-контексты и шаблон
  SmartTube с нашим токеном — тоже 400, в том числе через GB-exit (гео тут
  ни при чём). Вывод: create/delete разрешены только токену того OAuth-
  клиента/сессии, которым они выданы; device-code TV-токен YLight для этого
  не годится. Rename работает: TV `browse/edit_playlist`
  (`ACTION_SET_PLAYLIST_NAME`, поле `playlistName`) проверен на живом
  `PLRRQ-1N181dA` и через приложение (123→124→123), add/remove там же — 200.
  Варианты для create/delete: OAuth-вход браузерным клиентом (installed app)
  с включённым YouTube Data API, либо оставить add/remove/rename/сортировку.
  Python-пробы: `C:\Work\YM\probe\ytm_playlist_probe.py`,
  `ytm_playlist_proto_probe.py`, `ytm_playlist_json2.py`
- История прослушивания (watch-history, если включено)

### Контент
- **Фильтры поиска (d684058)**: чипы Все/Треки/Каналы/Плейлисты поверх одного
  TV-ответа; карточки каналов и плейлистов в результатах
- **Каналы/артисты**: карточка канала открывает его страницу; исправлен
  `channelVideos()` — browse по `UC…`, а не `FEsubscriptions` (Adele: 48 видео).
  Артисты YTM (`UC…`) теперь открываются через `channelVideos()` с fallback
  на `musicPlaylist()` (страница артиста — singleColumn с shelf).
- **Альбомы (2026-12-11)**: поиск YTM отдаёт альбомные строки
  (`musicResponsiveListItemRenderer` с `navigationEndpoint.browseEndpoint` =
  `MPRE…`); они собираются в `SearchResult.albums`, есть фильтр «Альбомы»,
  открытие — `CollectionActivity.albumIntent()`; треки альбома лежат в
  `twoColumnBrowseResultsRenderer.secondaryContents` (`musicShelfRenderer`),
  что теперь разбирает `parseMusicPlaylist()`.

### Оболочка
6. Deeplink'и + share (youtube.com / music.youtube.com / youtu.be) — сделано
7. **Офлайн-кэш (2026-12-10)**: автоматический кэш в `files/cache`, лимит
   2/4/8 ГБ/выкл, LRU-вытеснение, кэш-хит при проигрывании, офлайн-fallback;
   явные загрузки в `files/downloads` не вытесняются. Проверено: играет
   закэшированный трек при заблокированной сети (iptables для uid).
8. Настройки: качество по Wi-Fi/моб. сети, размер кэша, очистка, авто-кэш,
   кэш в моб. сети — сделано (см. раздел ниже)
9. **Сетевые режимы (2026-12-11)**: вместо булева «прокси» — явный выбор:
   `Системно (напрямую)` / `Обход DPI` / `HTTP-прокси` / `SOCKS-прокси`
   (`network_mode` 0..3; старый `proxy_enabled=true` миграцией становится
   HTTP-режимом). System — чистый OkHttp: системный DNS, настоящий SNI,
   штатная проверка сертов, без DoH/подмены SNI; tricks — fake-SNI транспорт
   (DoH + decoy SNI), прокси-режимы — HTTP CONNECT или SOCKS. Проверено на боксе 21: system грузит данные и
   отдаёт гео-фолбэк, HTTP прокси 21000 — нативный Music, SOCKS через
   тестовую цепочку SOCKS5→HTTP(2080) — данные идут.
10. **Fake-SNI исследования (2026-12-11)**: DPI режет TLS по SNI, но Google/
    Cloudflare маршрутизируют по `Host`/`:authority`, поэтому запрос с левым
    SNI проходит: `music.youtube.com` 200, `youtubei.googleapis.com` 405/400,
    `googlevideo` 206 с реальным стримом (2 МБ за 0.31 с, ~6.6 МБ/с; URL,
    выданный другому IP, Googlevideo сам редиректит с `ipbypass=yes`).
    DoH с левым SNI: Cloudflare (1.1.1.1/1.0.0.1/104.16.x/162.159.x) и
    Google только 8.8.8.8/8.8.4.4 (на GFE-IP `Host: dns.google` → 404).
    Серты под левым SNI: `cloudflare-dns.com`, `dns.google`, `*.google.com`
    (покрывает `music.youtube.com`, `*.ytimg.com`), `*.googleapis.com`
    (`youtubei`) — проверка по домену из URL проходит; исключение —
    googlevideo (отдаётся `*.google.com` без `*.googlevideo.com`, настоящий
    SNI режется DPI) → для медиа нужна проверка цепочки с пином GTS.
    Правило SNI: `<rand>.google.com` для YouTube/ytimg/dns.google,
    `<rand>.io` для Cloudflare-youtubei (не-google SNI даёт googleapis-серт).
    **Транспорт внедрён (2026-12-11)**: `FakeSni` (выбор decoy), `DohClient`
    (wire-DoH через CF/Google с кэшем), `FakeSniDns`, `FakeSniSocketFactory`
    (sslSocketFactory с платформенным trust manager), `FakeSniHostnameVerifier`
    (медиа/аватары принимают related Google-серт). KVN-фрагментатор удалён.
    Проверено на боксе 21 в режиме «Обход DPI» без прокси: Home грузится,
    обложки i.ytimg.com идут, TV/WEB player 200, player JS 2.6 МБ скачан,
    SABR-сессии качают сегменты с googlevideo (seq 1/2), трек играет.
11. Релиз: R8-правила (есть), **release 2,16 МБ** (цель ≤3 МБ), smoke-тест
    release на боксе (SABR itag 251 играет), README/LICENSE/NOTICES есть,
    CI-релиз (`.github/workflows/release.yml`, Rutorushka-конвенция).

## Сделано 2026-12-10 — кэш и качество

- **Модель**: `core/cache/CacheEntry`, `CacheJob`, `CacheStore`,
  `CachePolicy`, `CacheProvider`; SQLite v3 добавляет `cache` и `cache_jobs`
  без потери библиотеки/загрузок/очереди.
- **Скачивание**: `MediaDownloader` общий для загрузок и кэша; direct URL
  через клиентов `PLAYBACK_ORDER` (IOS/ANDROID_VR/...), SABR — fallback.
  Для кэша выбирается лучший direct-битрейт под текущий tier; при
  необходимости — `resolveDownload(..., true)`.
- **Очередь**: `CacheService` (foreground dataSync) последовательно качает
  задания из SQLite; прогресс в уведомлении, пауза/продолжить/отмена,
  `.part` для direct; после kill процесса `RUNNING` возвращаются в очередь.
- **Авто-кэш**: через 45 с прослушивания (только играющий трек), по умолчанию
  на Wi-Fi; на моб. сети — отдельный переключатель. Уже закэшированный
  трек с достаточным качеством не качается; при повышении качества старый
  файл заменяется.
- **Плейлист/альбом**: кнопка «Кэшировать всё» в `CollectionActivity`;
  одиночный трек — «Кэшировать офлайн» в меню.
- **Качество**: `quality_wifi`/`quality_mobile` (0/1/2), эффективное
  качество берётся из активной сети; кэш используется, если
  `cachedQuality <= requested`; иначе играет сеть, а авто-кэш заменит файл.
  Pinned-загрузка играет всегда и не вытесняется.
- **Ограничения**: пауза SABR-загрузки начинается заново (direct
  продолжается с `.part`); авто-кэш стартует dataSync-сервис из фона —
  на Android 12+ это может быть запрещено, задание останется в очереди.
  Переключение сети во время трека не подменяет уже играющий файл.

## Тестовая инфраструктура
- Стенды: AOSP-13-5555 / **5556** (сеть через `adb reverse tcp:2080`), TVBOX-22
  (SmartTube 31.63 → 32.80, гость, ARM; его VPN-сеть — не наш инструмент)
- Debug-лаунчер закачки: TestDownloadActivity (см. выше)
- JVM-проб SABR: `/c/Work/YM/probe/jvm-sabr/SabrProbe.java` (proxy 2080)
- SmartTube 32.80: APK `C:\Work\YM\smarttube-32.80.apk`, декомпиляция
  `/c/Work/YM/st3280-src`; рабочая референс-логика POT: MediaServiceCore master
  (`/c/Work/smarttube-gh/smarttube/MediaServiceCore`, potokennp2)
- Бэкап SmartTube на боксе: `/sdcard/smarttube-stable-backup-1796697280.tgz`
  (перед сбросом; восстановление: untar + chown u0_a122)

## Кэш и качество (спецификация; реализовано 2026-12-10)

- **Автоматический кэш музыки** с жёстким лимитом объёма (настройка, например
  2/4/8 ГБ). Наполняется по мере прослушивания, вытесняет самое старое/реже
  используемое.
- **Явные загрузки и «закрепить в кэше»** не вытесняются автоматикой; удаляются
  только вручную. Хранить признак pinned отдельно от автоматического кэша.
- **«Закэшировать альбом/плейлист»** — ставит в очередь весь список целиком
  (с прогрессом, паузой/отменой, докачкой после обрыва).
- **Разное качество для мобильной сети и Wi-Fi** (настройка). При выборе
  качества сравнивать с тем, что уже лежит в кэше:
  - запрошенное **выше** закэшированного — кэш не считается, качать заново;
  - запрошенное **ниже или равно** — можно играть из кэша.
- Учитывать это и для автоматического кэша, и для pinned-загрузок; при смене
  сети переключаться на подходящую копию без разрыва (по возможности).

## На подумать: gapless playback

- ExoPlayer умеет gapless для одного контейнера/кодека; у нас каждый трек —
  отдельный MediaItem с сетевой загрузкой, поэтому бесшовность ограничена
  подготовкой следующего элемента.
- Варианты: предзагрузка следующего трека (уже есть `appendNextIfNeeded`) +
  `setPauseAtEndOfMediaItems(false)`; для локальных MKA/M4A — единая очередь
  без паузы; для сетевых — оценить реальный разрыв на стыке (лог/аудиозапись).
- Не обещать gapless для всех источников; сначала замерить зазор.



- Пункт «Текст песни» в меню трека; экран с прокруткой и подсветкой текущей
  строки по `currentPositionMs()` (обновление 250–500 мс); тап по строке — seek.
- Основной источник — **LRCLIB** (`/api/get`, synced LRC, без ключа; проверено:
  200, ~24 КБ, `hasWordSync=true`). Fallback: plain-текст LRCLIB → lyrics.ovh.
- Внутренний lyrics-эндпоинт YouTube Music — отдельно проверить под аккаунтом.
- Кэш по `videoId` в локальном хранилище (~5–20 КБ на трек).
- Стоимость: сеть только при открытии, CPU <1%, память десятки КБ,
  разрешений не требует.
- Юридически: тексты не бандлить в APK, указывать источник, кэшировать только
  полученное пользователем.

## После релиза: визуализация

- **Ambient от обложки** (первый шаг): градиент из цветов арта, медленное
  свечение/пульс, без анимации спектра. Без разрешений, <1% CPU,
  +1–3 МБ памяти.
- **Реальный спектр** через `android.media.audiofx.Visualizer` и
  `ExoPlayer.getAudioSessionId()`: FFT 512/1024 при 30 fps, ~2–5% CPU,
  <1 МБ, требует `RECORD_AUDIO`; только опцией в настройках (по умолчанию выкл),
  с fallback на ambient, если эффект не поддержан.
- PCM-tap через собственный `AudioProcessor` — не рекомендуется: сложно и
  риск задержек/щелчков.
- Стоимость замерить на боксе 21 после прототипа (`dumpsys cpuinfo`,
  `dumpsys meminfo`).

