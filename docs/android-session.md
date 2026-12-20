# ANDROID SABR session — the working unattested path

Status: **verified on the test box (192.168.1.21, Android 9 / SDK 28) on 2026-12-08,
through the MITM proxy, byte-captured on the wire.**
This document describes only what was observed; no estimates.

Scope: how YLight downloads a whole track through the InnerTube `ANDROID`
client with a SABR (UMP) stream, why this path works without a PoToken, and
which values the implementation depends on.

---

## 1. Client identity

| field | value |
|---|---|
| clientName | `ANDROID` |
| clientVersion | `21.26.364` |
| client id (X-YouTube-Client-Name) | `3` |
| `androidSdkVersion` | `30` |
| `hl` / `gl` | `en` / `US` |
| endpoint | `https://youtubei.googleapis.com/youtubei/v1/player` |
| URL params | `prettyPrint=false`, `key=AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8` |
| User-Agent | `com.google.android.youtube/21.26.364 (Linux; U; Android 11) gzip` |

No `serviceIntegrityDimensions`, no `visitorData`, no `tvAppInfo`, no
`playbackContext` in this request.

## 2. Player request

Measured body (183 bytes, exactly as sent):

```json
{"videoId":"dQw4w9WgXcQ","contentCheckOk":true,"racyCheckOk":true,"context":{"client":{"clientName":"ANDROID","clientVersion":"21.26.364","hl":"en","gl":"US","androidSdkVersion":30}}}
```

Headers measured on the wire: `Accept-Encoding: gzip`, `Connection: Keep-Alive`,
`Content-Length: 183`, `Content-Type: application/json`,
`X-YouTube-Client-Name: 3`, `X-YouTube-Client-Version: 21.26.364`,
the user agent above, host `youtubei.googleapis.com`.

Response: **200**, 46 906 bytes, `playabilityStatus.status = "OK"`.

From the response the app takes:

| value | measured |
|---|---|
| `streamingData.serverAbrStreamingUrl` | present |
| `streamingData.adaptiveFormats` | 29 entries |
| `playerConfig.mediaCommonConfig.mediaUstreamerRequestConfig.videoPlaybackUstreamerConfig` | base64, 1 740 chars |
| audio itag chosen | `251` (`audio/webm; codecs="opus"`) |
| video itag used as the discard track | the first video format of the response (reference behaviour) |

`videoPlaybackUstreamerConfig` is base64url-decoded once and sent verbatim as
SABR field 5. Decoding it again, re-encoding it, or trimming padding changes
the bytes and the server answers `sabr.malformed_config`.

## 3. SABR request

### URL

`serverAbrStreamingUrl` as issued, with only two additions:

* `pot` — appended by the client (the server does not echo it for this client);
* `rn` — the request number, starting at 1 and incrementing per POST.

Signed parameters (`sparams`) are never reordered or rewritten: the URL is used
as a string and the parameters are only inserted before `rn`.

Observed first URL parameters (order preserved from the server):
`expire, ei, ip, id, source, requiressl, xpc, cps, met, mh, mm, mn, ms, mv, mvi,
pl, rms, pcm2, initcwndbps, spc, svpuc, ns, sabr, rqh, mt, fvip, epbp, keepalive,
fexp, c, n, sparams, sig, lsparams, lsig` then `pot`, `rn`.

`c=TVHTML5` appears in the URL even though the player request used `ANDROID`:
the streaming URL is issued by the CDN frontend and its `c=` is not the
InnerTube client name.

`ip=` is the address the server saw the **player** request from. It is signed
and enforced: the same URL with `ip=` replaced by an unrelated address answers
403 with an empty body. The SABR request must therefore leave from the same
address as the player call (verified by replaying the reference URL with
`ip=1.2.3.4` → 403).

### Headers

Measured on the wire (complete set):

```
Accept: application/vnd.yt-ump
Accept-Encoding: identity
Connection: Keep-Alive
Content-Type: application/x-protobuf
Content-Length: <body length>
User-Agent: Mozilla/5.0 (Linux armeabi-v7a; Android 7.1.2; Fire OS 6.0) Cobalt/22.lts.3.306369-gold … com.amazon.firetv.youtube/22.3.r2.v66.0
```

No `X-Goog-Visitor-Id`, no `Origin`, no `Referer`, no cookies.

### Body

`VideoPlaybackAbrRequest` protobuf. The app encodes it by hand in
`SabrCodec.encodeRequest`; the field map below was confirmed by dumping both
the reference and our bodies from the wire and diffing the trees.

| # | field | what the app writes |
|---|---|---|
| 1 | `client_abr_state` | `22: 0` (viewport not flexible), `23: audioBitrate`, `28: playerTimeMs`, `35: 1.0` (playback rate), `40: 1` (AUDIO_ONLY), `46: drcEnabled`, `68: 0`, `69: audioTrackId` when known |
| 2 | `selected_format_ids` | audio format, only after the track is initialised. **No video format**: the reference never names one in a music session |
| 3 | `buffered_ranges` | one range for the audio format once segments are buffered: `1` format, `2` startMs, `3` durationMs, `4` startSeq, `5` endSeq, `6` time range `{1: startMs, 2: durationMs, 3: 1000}` |
| 5 | `video_playback_ustreamer_config` | the bytes decoded from `videoPlaybackUstreamerConfig`, verbatim |
| 16 | `preferred_audio_format_ids` | the audio itag + `lastModified` |
| 17 | `preferred_video_format_ids` | **omitted** in the audio-only session |
| 19 | `streamer_context` | `1` client info (`16: 3` for ANDROID, `17` version, `18: "Macintosh"`, `19: "10_15_7"`), `2` poToken bytes when present, `3` playback cookie (always present, empty before the first policy) |

Two invariants that were proven by byte diff against the reference:

* an audio-only session carries **no video format anywhere** (no selected ids,
  no discard range, no preferred video ids). Adding one produced 403;
* `time_range.field1` is always written, even as `0` — the reference serialises
  its presence.

Body sizes observed in this session: 1 437 bytes for the first POST, 1 630 for
the steady-state ones.

## 4. Response

`Content-Type: application/vnd.yt-ump`, chunked (no `Content-Length`).
27 POSTs, **27 × 200**, 4 266 919 bytes of media in total, no 403, no retry.

UMP parts seen by the app's parser on this path:

```
{20: 1, 21: 5, 22: 1, 35: 1, 47: 1, 49: 1, 51: 1, 52: 1, 58: 1}
```

* `20` media header — itag, `lastModified`, sequence number, start/duration,
  is-init flag, content length; the downloader groups media by header id;
* `21` media — the segment payload (five per response in the steady state);
* `22` media end — closes the segment;
* `35` next request policy — target readahead, min readahead, backoff,
  `maxTimeSinceLastRequest`, and the **playback cookie** bytes to echo in
  field 19.3 of the next request;
* `58` stream protection status — observed `1` (OK) throughout; `2` means
  pending attestation and never appeared on this path.

The track's last segment reports `endOfTrack`, and the downloader stops after
`seq 22, posMs 210001` for `dQw4w9WgXcQ` (3:33).

## 5. Why it works without attestation

* No `poToken` is put in the body (`streamer_context.2` stays absent) and none
  is appended beyond the inert `pot` query parameter.
* The ANDROID player response is issued without an attestation challenge, and
  the CDN frontend serves the SABR stream for it: every POST in this session
  was 200 from the first byte to the end of the track.
* On this network the unattested session is also the **fast** path: direct
  `googlevideo` GETs throttled to ~250 B/s on the test egress, while the SABR
  session delivered the same 4.27 MB without stalling.

## 6. Measured limits and risks

* Long tracks: the longest verified download on this path is 3 min 33 s. The
  same session shape produced 22 audio segments with no interruption; tracks
  longer than that were not measured on this path.
* No fallback attestation: if YouTube starts requiring a PoToken for the
  ANDROID client, this path degrades to the attested TV path or to direct
  URLs, both handled by `YtMusic.resolveDownload`.
* The `ip=` binding means the player call and the SABR call must leave through
  the same egress. With a rotating egress (WARP hands out two addresses) a
  mismatch answers 403 with an empty body; the retry loop re-resolves the
  player to re-sign the URL.

## 7. How to reproduce

```text
adb shell am start -n com.ylight.app/com.ylight.app.debug.TestDownloadActivity \
    --es videoId dQw4w9WgXcQ --es title probe --es format mka
```

With the proxy: add `--es proxy 127.0.0.1:8899` (the debug build trusts the
project MITM CA through its debug-only network security config).

Evidence files for this session (host):

* `C:\Work\YM\mitm\flows-ours.log` — the full chain, raw bodies in base64;
* the same run's logcat: `sabr response #N <- 200`, `protection status=1`,
  `segment stored: seq=… bytes=… posMs=…`.

## 8. Code map

| place | role |
|---|---|
| `core/src/main/java/com/ylight/app/innertube/YtMusic.java` | builds the ANDROID player request, takes the SABR URL and the ustreamer config, picks the audio and the discard video format |
| `core/src/main/java/com/ylight/app/sabr/SabrBootstrap.java` | immutable session parameters (`audioOnly = true`) |
| `core/src/main/java/com/ylight/app/sabr/SabrCodec.java` | `VideoPlaybackAbrRequest` encoder and UMP decoders |
| `core/src/main/java/com/ylight/app/sabr/SabrDownloader.java` | request loop, cookie echo, segment assembly |
| `app/src/main/java/com/ylight/app/player/DownloadService.java` | foreground service: resolve, container choice, SABR/direct fetch, remux, finalize into Music/Gramophone |

---

# 9. ANDROID-путь файла: от резолва до библиотеки

Раздел описывает **текущий код** (2026-12-09), в отличие от замеров §1-5,
сделанных 2026-12-08. Механика записи файла общая для ANDROID и TV-путей:
меняется только клиент, которым получен `serverAbrStreamingUrl`.
Номера строк в §9.1-9.5 — на момент 2026-12-09 и могли сдвинуться; §9.6
обновлён 2026-12-20 под файловую модель загрузок.

## 9.1. Точка входа

- `app/.../ui/TrackActions.java:116` — пункт «Скачать» вызывает
  `DownloadService.start(activity, track)`.
- `app/.../player/DownloadService.java:52-59` — сервис стартует через
  `startForegroundService` и несёт `videoId/title/author/thumb` в extras.
- `DownloadService.java:62-91` — `onStartCommand` создаёт канал
  `ylight_downloads`, поднимает foreground-уведомление с ID `7` и выполняет
  загрузку в single-thread executor. Ошибка → `download_failed`, успех →
  `download_done`; в `finally` — `stopForeground(true)` и `stopSelf()`.

## 9.2. Формат и резолв

- `YtMusic.java:44-46` — формат из настроек: `DOWNLOAD_M4A` (по умолчанию) или
  `DOWNLOAD_MKA`.
- `YtMusic.resolveDownload()` (`YtMusic.java:700-828`) — порядок попыток:

| шаг | условие | что делает |
|---|---|---|
| 1 | MKA + PoToken включён | `resolveTvAudio(videoId, true, false)` — TV-клиент, `n` правится плеером из `/tv` |
| 1c | MKA, без токенов | `TVHTML5_SIMPLY` SABR без аттестации (`:725-740`) |
| 2 | любой формат | прямой URL нужного контейнера по `PLAYBACK_ORDER` (`:744-765`) |
| 3 | MKA | SABR через `PLAYBACK_ORDER`, с visitor/poToken при наличии (`:768-812`) |
| 4 | любой | любой прямой поток как fallback контейнера (`:813-827`) |

- `InnerTubeClients.java:100` — текущий `PLAYBACK_ORDER`:
  `IOS_PRODUCER, IOS, ANDROID_VR, WEB_REMIX`. Исторический `ANDROID`
  (21.26.364) из §1-5 сейчас в этом списке отсутствует, но путь файла от
  смены клиента не зависит.

## 9.3. SABR → файл

`DownloadService.java:114-115` вызывает
`SabrDownloader.download(info.sabr, part)`; `part` — это
`filesDir/downloads/<videoId>.<ext>.part` (`:111-112`).

- `SabrDownloader.java:120-121` — downloader создаёт **свой** временный файл
  `target + ".part"`, то есть на диске это `<videoId>.<ext>.part.part`.
- `:124-170` — цикл запросов: `rn` начинается с `0` (`:132-133`, `:163`),
  `pot` вставляется перед `rn` (`:164-170`), тело собирает
  `SabrCodec.encodeRequest`.
- `:173-190` — заголовки: `Accept: application/vnd.yt-ump`,
  `Accept-Encoding: identity`, `Content-Type: application/x-protobuf`,
  `User-Agent` клиента. `X-Goog-Visitor-Id`/`Origin`/`Referer` — только при
  `SABR_EXTRA_HEADERS` (по умолчанию выключено, как у эталона).
- `:231-379` — разбор UMP на лету:
  - `MEDIA_HEADER` (`:237-246`) — сегмент привязывается к `headerId`,
    отбирается по `itag/lastModified` аудио и `videoId`;
  - `MEDIA` (`:247-262`) и `MEDIA_END` (`:263-305`) — payload копится в
    `PendingSegment`; init-сегмент пишется один раз, медиа — только при
    монотонном росте `sequenceNumber`;
  - `FORMAT_INITIALIZATION_METADATA` (`:306-317`) — даёт `endSegmentNumber`;
  - `NEXT_REQUEST_POLICY` (`:318-332`) — сохраняет playback cookie, backoff и
    readahead; cookie уходит в следующий запрос;
  - `SABR_REDIRECT` (`:333-339`) — меняет URL сессии;
  - `STREAM_PROTECTION_STATUS` (`:344-355`) — статус `>= 3` прерывает
    загрузку, `1` — норма;
  - `SABR_ERROR` (`:340-343`) — исключение с текстом ошибки;
  - `END_OF_TRACK` (`:364-368`) — останавливает чтение и цикл.
- Ограничения: `MAX_REQUESTS = 2000`, `MAX_REQUESTS_WITHOUT_PROGRESS = 30`,
  `MAX_SEGMENT_BYTES = 8 MiB` (`:30-32`); при отсутствии прогресса
  выдерживается серверный `backoff` (`:382-397`).
- Завершение: трек считается полным по `endSegment` или
  `lastEndMs >= durationMs - 500` (`:149-154`), иначе — по `END_OF_TRACK`.
  Успех: временный файл переименовывается в `target` атомарно, старый
  `target` удаляется (`:420-432`). Любая ошибка — временный файл удаляется,
  наружу летит `SabrException`/`SabrRejectedException`.

Результат — обычный fMP4/WebM поток без перекодирования (javadoc
`SabrDownloader.java:20-25`), который затем читают экстракторы Media3.

## 9.4. Прямой URL (fallback)

`DownloadService.java:116-121` → `downloadToPart` (`:171-199`):

- до 3 попыток с паузой 1 с;
- `Range: bytes=<длина .part>-` для докачки (`:219-221`);
- `206` → append, `416` → `.part` удаляется и попытка повторяется с нуля
  (`:233-236`, `:251-255`);
- `User-Agent` берётся у клиента, которым получен URL; при наличии
  visitor-data добавляется `X-Goog-Visitor-Id` (`:175-218`);
- прогресс уведомления считается по `Content-Length` (`:253-264`,
  `:309-319`).

Историческая справка: когда SABR в эталоне отвечал пустым 403, SmartTube не
зацикливался на нём — `ErrorFixerController` перезагружал ролик, второй
TV `/player` (`TV_SAMSUNG`) отдавал `adaptiveFormats` с URL, и ExoPlayer читал
WebM/Opus по HTTP Range (`initRange`/`indexRange` → `SingleSegmentBase` →
GET `206`). У нас эту роль выполняет шаг 4 `resolveDownload`: прямой URL и
Range-докачка целого файла. Разбор эталонного пути —
`C:/Work/smarttube-lab/docs/player-js.md`, разделы «Как SmartTube получил звук
через GET после отказа SABR» и «От описания дорожки до HTTP Range».

## 9.5. Ремукс и метаданные

`DownloadService.java:103-105` определяет контейнер через
`DownloadFormat.of(info.mimeType)` (`remux/DownloadFormat.java:28-38`):
WebM → `mka` + `audio/x-matroska` + ремукс, иначе `m4a` + `audio/mp4`.

- `:126-145` — если метаданные не пусты, файл переписывается в
  `<videoId>.<ext>.tagged`:
  - `WebmRemuxer.remux()` (`remux/WebmRemuxer.java:41+`) — дописывает
    Matroska `Tags` (TITLE/ARTIST) и `Attachments` (обложка), байты кластеров
    не трогает;
  - `M4aRemuxer.remux()` (`remux/M4aRemuxer.java:33+`) — переписывает `moov`
    с `ilst` (title/artist/album/cover), остальные боксы копирует побайтно,
    правит `stco` только при абсолютных смещениях.
- Обложка: `fetchCover()` (`:279-307`) — `hqdefault.jpg`, принимается только
  JPEG и не больше 512 KiB.
- Любая ошибка ремукса **не фатальна**: лог, `.tagged` удаляется, остаётся
  исходный контейнер (`:140-143`).

## 9.6. Финализация и индекс

Актуальная модель (2026-12-20): скачанный файл — единственный источник истины,
отдельного индекса загрузок в БД больше нет.

- старый `target` удаляется, `.tagged` (или исходный `.part`)
  переименовывается в `target`, промежуточный `.part` удаляется;
- удаляются файлы того же `videoId` с другим расширением, чтобы повторное
  скачивание в M4A не оставляло рядом старый MKA;
- файл публикуется единственной копией в `Music/Gramophone` (`PublicDownloads`):
  на Android 10+ через MediaStore, на API 26–28 — прямой записью с
  разрешением `WRITE_EXTERNAL_STORAGE`; внутренняя staging-копия удаляется
  после публикации. Без доступа загрузка отклоняется с диалогом «Нет
  доступа к Music/Gramophone» или запросом разрешения;
- `DownloadedLibrary`/`LocalDownloads` сканируют папки и читают метаданные
  (`videoId`, название, исполнитель, альбом, длительность, обложка) прямо из
  тегов файла (`LocalMediaTags`), кэшируя их в памяти по path+mtime+size.
  Менеджер загрузок, бейджи и `StreamResolver` используют этот каталог;
- активная очередь загрузок живёт в памяти (`DownloadQueue`). После смерти
  процесса незавершённые задания теряются: при следующем старте сервис
  удаляет нерезюмируемые staging-файлы (`.part.part`, `.tagged`), а прямой
  `.part` остаётся для Range-докачки при повторной загрузке того же трека.

## 9.7. Что важно не сломать

1. **Атомарность.** Наружу виден только полностью скачанный и
   отремуксованный файл; любой сбой оставляет максимум `.part`.
2. **Без транскодирования.** Меняется только контейнер/теги; аудио-байты
   копируются как есть.
3. **`pot` и `rn` — часть URL.** `pot` вставляется до `rn`, `rn` нумеруется
   с нуля; URL не пересобирается.
4. **`ip=`-привязка.** Player-запрос и SABR должны выходить с одного адреса,
   иначе пустой 403 (см. §3); именно поэтому egress не должен меняться между
   резолвом и загрузкой.
5. **Прогресс.** Для SABR процент не показывается (нет `Content-Length`);
   уведомление остаётся в состоянии «Скачивание…». Для прямого URL прогресс
   обновляется по байтам.
6. **Историческое расхождение.** В замере §3 первый `rn` был `1`; текущий
   `SabrDownloader` нумерует с `0` (`:132-133`), что совпадает со свежими
   трассами 2026-12-09.

