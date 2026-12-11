# YLight — статус и план (2026-12-11)

Минимальный GPL-3.0 клиент YouTube Music: чистая Java, без натив-кода и WebView в UI,
Classic Views, minSdk 26, device-code логин, fake-SNI DPI-bypass, офлайн-кэш без транскодинга.

## Сделано

### Ядро и сеть
- Скелет, плеер + SABR-ядро, next-request-policy backoff (350b6bb).
- **POT-инфраструктура (core)**: `PoTokenProvider`/`PoTokenStore` — кэш по identifier,
  TV-identity геттеры (`tvVisitorData()`, `livingRoomPoTokenId()`), JVM-тесты.
- **SabrBootstrap**: `visitorData` + `poToken` в стример-контексте (поле 2),
  X-Goog-Visitor-Id, backoff.
- **WebViewPoToken (app/potweb)**: TV-флоу SmartTube (TvPoTokenWebView4):
  tv_config requestKey → /tv livingRoomId+visitor → po_token2.html → att/get(TVHTML5)
  challenge → GenerateIT → минт до ≤120 символов (trusted). Проверено на стенде:
  доверенный токен 120 симв. с первой попытки, сессия ~12 ч, кэшируется.
- **InnerTube**: visitorData propagation (responseContext), `callRaw`, TV watch-referer,
  bearer на всех TVHTML5-запросах включая `/player`.
- **Сетевые режимы (2026-12-11, 25fbb71)**: явный выбор в настройках —
  `Системно (напрямую)` / `Обход DPI` / `HTTP-прокси` / `SOCKS-прокси`
  (`network_mode` 0..3; старый `proxy_enabled=true` мигрирует в HTTP).
  System — чистый OkHttp (системный DNS, настоящий SNI, штатная проверка сертов);
  tricks — fake-SNI транспорт; прокси-режимы — HTTP CONNECT или SOCKS.
- **Fake-SNI DPI-bypass (2026-12-11, 3a4ba0e)**: DPI режет TLS по SNI, но Google/
  Cloudflare маршрутизируют по `Host`/`:authority`, поэтому запрос с левым SNI
  проходит. Транспорт: `FakeSni` (decoy по хосту), `DohClient` (wire-DoH через
  Cloudflare 1.1.1.1/1.0.0.1/104.16.x/162.159.x и Google 8.8.8.8/8.8.4.4, сам идёт
  с decoy SNI, кэш 2 мин), `FakeSniDns` (DoH для Google-хостов, системный fallback),
  `FakeSniSocketFactory` (sslSocketFactory + платформенный trust manager, меняет
  только SNI в ClientHello), `FakeSniHostnameVerifier` (обычная проверка по домену
  из URL; для googlevideo/ggpht допускается related-серт `*.google.com`/
  `*.googleusercontent.com`, цепочка проверяется). KVN-фрагментатор удалён.
  Замеры: `music.youtube.com` 200, `youtubei` 405/400 (ожидаемо), `googlevideo` 206,
  2 МБ за 0.31 с (~6.6 МБ/с); URL, выданный другому IP, Googlevideo редиректит с
  `ipbypass=yes`. Проверено на боксе 21 без прокси: Home, обложки, TV/WEB player 200,
  player JS 2.6 МБ, SABR-сегменты (seq 1/2), трек играет.
- **Debug TestDownloadActivity**: закачка без прокликивания UI (только debug-сборка).

### Плеер и очередь
- Экран очереди (список, текущий трек), shuffle/repeat (один/все), next-prev — есть.
- «Играть следующим», удаление из очереди, перестановка вверх/вниз — есть.
- Радио по треку (`requestRadio`) — есть.
- Аудио-фокус и `ACTION_AUDIO_BECOMING_NOISY` — включены; очередь восстанавливается
  после kill процесса (`restoreQueue`).
- **«Микс дня»** (e57f146): кнопка на главной, до 3 сидов из истории/лайков
  (разные исполнители) → радио → round-robin без дизлайков, до 25 треков.
- **Миксы аккаунта «Музыка»** (22cad34): секция из TV `FEtopics_music`
  (`tileRenderer.watchEndpoint`), точный RD id (`RDGMEM…`/`RDEM…`). Watch-next:
  TV и WEB_REMIX дают 403, обычный WEB next отдаёт ~24 трека; очередь играет с сида.

### Плейлисты и библиотека
- **Локальные плейлисты**: создать/переименовать/удалить, добавить трек из меню,
  сортировка — есть (обложки нет, см. «Осталось»).
- **«Понравившиеся»**: лайк/дизлайк (сервер + локальный кэш), liked videos через
  `like/like`, не `edit_playlist`.
- **Серверные YT-плейлисты (67c0e0a)**: раздел «Плейлисты YouTube» в библиотеке
  (TV `FEplaylist_aggregation`, `tileRenderer`), открытие `VL<id>`, add/remove
  (`ACTION_ADD_VIDEO` / `ACTION_REMOVE_VIDEO_BY_VIDEO_ID`), **rename**
  (`ACTION_SET_PLAYLIST_NAME`, 2b25789; проверен на живом `PLRRQ-1N181dA` и в приложении).
- **История прослушивания**: `PlaybackTracking` + настройка «Сохранять историю
  в YouTube», очистка истории YouTube.

### Контент
- **Фильтры поиска**: Все/Треки/Каналы/Плейлисты/**Альбомы**; карточки каналов,
  плейлистов и альбомов в результатах.
- **Каналы/артисты**: страница канала (`channelVideos()` по `UC…`), артисты YTM с
  fallback на `musicPlaylist()`.
- **Альбомы (2026-12-11)**: строки `musicResponsiveListItemRenderer` (`MPRE…`) →
  `SearchResult.albums`; открытие `CollectionActivity.albumIntent()`; треки из
  `twoColumnBrowseResultsRenderer.secondaryContents`.
- **Индикатор источника (ee4d38c)**: «Music» / «YouTube fallback» на Home и в поиске.
- **Лирика (f0edb34 + 5f4634b)**: «Текст песни» в меню трека; LRCLIB `/api/get` →
  `/api/search` (synced приоритет, plain fallback), кэш `.lrc` по videoId,
  автоскролл/подсветка по `currentPositionMs()`, тап по строке — seek.

### Оболочка и выпуск
- Deeplink'и + share (youtube.com / music.youtube.com / youtu.be).
- Иконка (adaptive vinyl), формат загрузок M4A/MKA.
- **Офлайн-кэш (2026-12-10, 6c97cca)**: `files/cache`, лимит 2/4/8 ГБ/выкл,
  LRU-вытеснение, кэш-хит, офлайн-fallback; загрузки в `files/downloads` не
  вытесняются. Проверено: играет из кэша при заблокированной сети.
- **Качество**: `quality_wifi`/`quality_mobile` (0/1/2), кэш используется при
  `cachedQuality <= requested`, иначе играет сеть и авто-кэш заменяет файл.
- **Авто-кэш**: через 45 с прослушивания, на Wi-Fi по умолчанию, отдельный
  переключатель для моб. сети.
- **Очередь кэша**: `CacheService` (foreground dataSync), прогресс/пауза/отмена,
  `.part` для direct, возврат `RUNNING` в очередь после kill.
- **Настройки**: качество, размер кэша, очистка, авто-кэш, темы (system/light/dark),
  сетевые режимы, прокси-эндпоинты.
- **Темы и локализация (edefd71)**: светлая тема реально применяется, все
  UI-цвета в ресурсах (+night), паритет en/ru/uk/be по всем ключам.
- **Релиз**: R8-правила, release ~2.1 МБ (цель ≤3 МБ), smoke-тест SABR itag 251.
- **CI (b29679c, bed213a)**: GitHub Actions по конвенции Rutorushka (JDK 17,
  тесты+lint, fingerprint-пин подписи, APK + R8 mapping + SHA256SUMS),
  опубликован **v0.1.0**.

### Закрыто 2026-12-10 — MKA >60s / LOGIN_REQUIRED

Причина была не в SABR и не в PoToken: `InnerTube.call` подписывал bearer-токеном
только не-playback TV-запросы (`!playback`), поэтому TV `/player` уходил анонимным
и получал `LOGIN_REQUIRED`. Референс SmartTube 32.93 с тем же токеном, треком и
сетью подписывает `/player` и получает `200 OK` + `serverAbrStreamingUrl`.
Исправлено: bearer на всех TVHTML5-запросах. Проверка end-to-end:
`TestDownloadActivity --es videoId WjqYTpE6Qdg --es format mka` → TV `/player` 200
(attested), SABR до `seq=24`/`endMs=239221`, файл 4 124 618 Б (полный трек).

### Создание/удаление серверных плейлистов — заблокировано (MITM YTM 9.35.54)

`playlist/create` — REST+protobuf на `youtubei.googleapis.com`, тело
`field1=context`, `field2=title`, опционально `field3=videoIds`; `playlist/delete` —
`field1=context`, `field2=playlistId`. Официальный токен + его полный context
создаёт/удаляет (тестовый `YLightGBCreate1щ` создан и удалён). Тот же context с
нашим TV-OAuth-токеном → `400 invalid argument`, наш TV-context → `400 Precondition
check failed`, WEB/ANDROID_MUSIC и шаблон SmartTube — тоже 400, в том числе через
GB-exit. Вывод: create/delete привязаны к OAuth-клиенту/сессии; device-code
TV-токен не годится. Rename/add/remove работают.

## Осталось

### Плейлисты
- Create/delete серверных плейлистов: нужен OAuth браузерного installed-app клиента
  с включённым YouTube Data API (либо оставить add/remove/rename).
- Обложка локального плейлиста.
- «Далее из…» / related-shelf на экране трека (радио уже есть).

### Кэш
- «Закрепить закэшированное» (promote cache → pinned) и экран управления кэшем.
- Пауза SABR-загрузки начинается заново (direct продолжается с `.part`).
- Авто-кэш стартует dataSync-сервис из фона: на Android 12+ может быть запрещено,
  задание остаётся в очереди.
- Переключение сети во время трека не подменяет уже играющий файл.

### Плеер
- Устранить остановку около 60 с при `ATTESTATION_PENDING`. На боксе 21
  подтверждено, что `SabrSession` один раз обновляет источник после трёх
  ответов без медиа. После обновления серия повторяется, плеер останавливается
  на `59 993` мс. Причина сохраняющегося `PENDING` открыта.
  [Результаты проверки](docs/n-parameter.md#7-зависание-sabr-около-60-секунд).
- Gapless: сначала замерить зазор; варианты — предзагрузка следующего
  (`appendNextIfNeeded`) + `setPauseAtEndOfMediaItems(false)`, для локальных
  MKA/M4A — единая очередь. Не обещать для сетевых.
- Smoke/полировка shuffle/repeat на длинной очереди.

### Визуализация (после релиза)
- **Ambient от обложки** (первый шаг): градиент из цветов арта, медленное
  свечение/пульс, без разрешений, <1% CPU, +1–3 МБ памяти.
- **Реальный спектр** через `android.media.audiofx.Visualizer` и
  `ExoPlayer.getAudioSessionId()`: FFT 512/1024 при 30 fps, ~2–5% CPU, <1 МБ,
  требует `RECORD_AUDIO`; только опцией (по умолчанию выкл), fallback на ambient.
- PCM-tap через свой `AudioProcessor` — не рекомендуется (задержки/щелчки).
- Стоимость замерить на боксе 21 (`dumpsys cpuinfo`, `dumpsys meminfo`).

### Прочее
- `lint { abortOnError false }` в `app/build.gradle` — ужесточить перед релизом.
- Лирика: fallback lyrics.ovh не реализован (сейчас LRCLIB synced → LRCLIB plain);
  внутренний lyrics-эндпоинт YTM не проверялся.
- Lyrics кэш: сейчас один `.lrc` на трек в `files/lyrics`; размер ~5–20 КБ, чистится
  вручную/вместе с данными (отдельного лимита нет).

## Тестовая инфраструктура
- Стенды: AOSP-13-5555 / **5556** (сеть через `adb reverse tcp:2080`), TVBOX-22
  (SmartTube 31.63 → 32.80, гость, ARM; его VPN-сеть — не наш инструмент), бокс 21
  (192.168.1.21, Android 9/API 28, root через `su`).
- Debug-лаунчер закачки: TestDownloadActivity (см. выше).
- JVM-проб SABR: `/c/Work/YM/probe/jvm-sabr/SabrProbe.java` (proxy 2080).
- SmartTube 32.80: APK `C:\Work\YM\smarttube-32.80.apk`, декомпиляция
  `/c/Work/YM/st3280-src`; референс POT-логики: MediaServiceCore master.
- Бэкап SmartTube на боксе: `/sdcard/smarttube-stable-backup-1796697280.tgz`.
- Python-пробы плейлистов: `C:\Work\YM\probe\ytm_playlist_probe.py`,
  `ytm_playlist_proto_probe.py`, `ytm_playlist_json2.py`.
- Бэкап ключа подписи: приватный `dimzon/android-keystore-backup` (`ylight.jks`).
