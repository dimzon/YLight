# YLight — статус и план (2026-12-08)

Минимальный GPL-3.0 клиент YouTube Music: чистая Java, без натив-кода и WebView в UI,
Classic Views, minSdk 26, device-code логин, KVN DPI-bypass, офлайн-кэш без транскодинга.

## Сделано (коммиты)
- Скелет, плеер + SABR-ядро, KVN DPI-bypass
- Логин device-code, аккаунт-библиотека, подсказки поиска, тема (system/light/dark)
- Home fallback: ТВ-рекомендации при geo-блоке Music
- Иконка (adaptive vinyl), опция скачивания M4A/MKA
- SABR: next-request-policy backoff (350b6bb)

## В работе (незакоммичено)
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
- **Создание/удаление/переименование серверных плейлистов — заблокировано
  (2026-12-10)**: REST JSON `playlist/create` даёт `400 invalid argument`, а
  protobuf-REST на `youtubei.googleapis.com` (`Content-Type:
  application/x-protobuf`, `X-GOOG-API-FORMAT-VERSION: 2`, app key
  `AIzaSyAOghZGza2MQSZkY_zfZ370N-PUdXEo8AI`) отвечает `Precondition check
  failed` даже с созданным каналом. Тело уже правильное: поля
  `title/privacyStatus/videoIds/sourcePlaylistId` (см. YouTube.js
  `CreatePlaylistServiceEndpoint`), но OAuth-only сессия не проходит
  precondition; YouTube.js с нашим OAuth-токеном тоже получает 400.
  Официальный YouTube Music 9.35.54 использует REST+protobuf (не gRPC) с тем
  же app key. Варианты: снять реальный запрос официального клиента (MITM),
  добрать контекст/идентичность канала, YouTube Data API v3 (API выключен в
  проекте OAuth-клиента) или оставить только добавление/удаление треков.
  Python-пробы: `C:\Work\YM\probe\ytm_playlist_probe.py`,
  `ytm_playlist_proto_probe.py`, `ytm_playlist_json2.py`
- История прослушивания (watch-history, если включено)

### Контент
- **Фильтры поиска (d684058)**: чипы Все/Треки/Каналы/Плейлисты поверх одного
  TV-ответа; карточки каналов и плейлистов в результатах
- **Каналы/артисты**: карточка канала открывает его страницу; исправлен
  `channelVideos()` — browse по `UC…`, а не `FEsubscriptions` (Adele: 48 видео)
- 4. Экраны альбомов/синглов — на стенде недоступны: YTM search отдаёт пусто
  (geo), TV-поиск альбомов не имеет. Вернуться, когда поймаем YTM
- 5. Артисты: топ-треки/альбомы через YTM — там же

### Оболочка
6. Deeplink'и + share (youtube.com / music.youtube.com / youtu.be) — сделано
7. Офлайн: лимиты SimpleCache, airplane-mode, список загрузок (список есть,
   кэша ещё нет)
8. Настройки: качество аудио (есть), размер кэша — после появления кэша
9. Релиз: R8-правила (есть), **release 2,16 МБ** (цель ≤3 МБ), smoke-тест
   release на боксе (SABR itag 251 играет), README/LICENSE/NOTICES есть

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

## После релиза: кэш и качество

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

