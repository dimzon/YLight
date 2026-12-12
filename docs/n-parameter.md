# Параметр `n`: как это делает SmartTube и как это применено в YLight

Документ фиксирует разбор эталонной реализации (SmartTube, исходники в
`C:/Work/smarttube-gh/smarttube`) и точное соответствие нашей реализации.
Все ссылки на эталон даны на файлы и строки в этом дереве.

## 1. Что такое `n` и зачем его трогать

`n` — параметр троттлинга в URL медиапотока (`serverAbrStreamingUrl` для SABR,
обычные `videoplayback`-URL для progressive/DASH). Значение приходит от
YouTube уже «зашифрованным»; плеер YouTube прогоняет его через свою JS-функцию
и подставляет результат обратно в URL.

Если `n` не преобразован, SABR POST на `serverAbrStreamingUrl` возвращает
**403 с пустым телом** (`Last-Modified: Wed, 02 May 2007 10:26:10 GMT`), даже
при валидном `pot`, правильном IP и корректной конфигурации. Проверено
контрольным A/B внутри самого эталона: с исходным `n` SmartTube получает тот же
пустой 403.

## 2. Эталон (SmartTube)

### 2.1. Выбор плеера и экстрактора

- `app/AppApi.java` — `GET https://www.youtube.com/tv` даёт `AppInfo`, в нём
  `player_url` (atregex `"player_url":"(.*?)"`, `app/models/AppInfo.java:15`).
  Именно этот URL использует эталон как основной источник JS-плеера.
- `app/AppServiceCore.java:60-65` — для TV-клиентов (кроме `TV_DOWNGRADED`)
  создаётся `TclPlayerDataExtractor`, иначе `WebPlayerDataExtractor`.
- `app/playerdata/TclPlayerDataExtractor.kt:7,21-32` — URL приводится к
  TCL-виду `/tv-player-es6-tcl.vflset/tv-player-es6-tcl.js`. Комментарий в коде
  прямо фиксирует: **`n` привязан к конкретному билду плеера, хеш нельзя
  подменять** (см. yt-dlp#12398).
- `app/playerdata/TclPlayerDataExtractor.kt:10-15` — TCL-плеер поддерживает
  только `n`; `sig` у него отсутствует.

### 2.2. Сбор `n` из ответа и запись результата

- `videoinfo/VideoInfoServiceBase.java:58-86` — `decipherFormats()` собирает
  URL-холдеры всех адаптивных/обычных форматов плюс `videoInfo.getUrlHolder()`,
  вызывает `bulkSigExtract(...)` один раз и применяет результаты.
- `videoinfo/VideoInfoServiceBase.java:112-134` — `extractNParams()` берёт `n`
  из каждого URL (у троттленных форматов значение одно и то же),
  `applyNParams()` пишет преобразованное значение обратно во все холдеры.
- `videoinfo/models/VideoUrlHolder.kt:79-85,111-127` — `getNParam()`/
  `setNParam()` — чтение и замена query-параметра `n` через `UrlQueryString`.

### 2.3. Пайплайн солвера (yt-dlp EJS)

- `app/playerdata/BasePlayerDataExtractor.kt:90-119` — формируется
  `JsChallengeRequest(JsChallengeType.N, fixedPlayerUrl, [n...])`; ответ
  раскладывается обратно по исходным строкам (`results[it]`).
- `app/playerdata/BasePlayerDataExtractor.kt:164-192` — проверка
  работоспособности: пробный `n = "5cNpZqIJ7ixNqU68Y7S"` прогоняется через
  солвер, флаг `nFuncCode` ставится только если результат **отличается** от
  входа.
- `app/nsigsolver/runtime/JsRuntimeChalBaseJCP.kt:27-30` — скрипты солвера:
  `yt.solver.lib.js` + `yt.solver.core.js` (builtin, кэш или релиз
  `yt-dlp/ejs` v0.0.1).
- `app/nsigsolver/runtime/JsRuntimeChalBaseJCP.kt:121-142` — вход солвера:

  ```js
  JSON.stringify(jsc({
    type: "player",
    player: <исходник плеера>,
    requests: [{type: "n", challenges: [...]}],
    output_preprocessed: true
  }));
  ```

- `app/nsigsolver/impl/V8ChallengeProvider.kt:162-174` — `jsc` возвращает
  **preprocessed player**; он кладётся в глобал `webPreprocessedPlayer` и
  кэшируется по ключу `player:<url>`.
- `app/nsigsolver/impl/V8ChallengeProvider.kt:179-189` — из preprocessed-кода
  один раз компилируется фабрика:

  ```js
  var webSolverFactory = new Function('_result', webPreprocessedPlayer);
  ```

- `app/nsigsolver/impl/V8ChallengeProvider.kt:60-85` — `webSolveLoaded`:
  `webSolverFactory(solvers)`, затем `solver(challenge)` для каждого `n`.
- `app/nsigsolver/impl/V8ChallengeProvider.kt:103-156,260-286` — V8-рантайм
  живёт между запросами, пересоздаётся при смене URL плеера/ошибке и
  освобождается после 30 минут простоя; инициализация грузит
  `polyfill.js`, `meriyah-6.1.4.min.js`, `astring-1.9.0.min.js`
  (`V8ChallengeProvider.kt:35-36,232-240`).

### Экспериментальная ветка: тот же класс, но WebView

Это относится к рабочему дереву `experiment/webview` из `smarttube-lab`
(beta 32.93, поверх baseline-коммита `99ae877`); см.
`C:/Work/smarttube-lab/docs/player-js.md`.

- Имя `V8ChallengeProvider` сохранено, но фактическая реализация создаёт
  `WebViewScriptRuntime` (модуль `googlecommon` этой ветки).
- WebView создаётся на главном потоке; сеть, доступ к файлам и `content://`
  отключены.
- Рабочий поток ждёт callback `evaluateJavascript` до **45 секунд** за одно
  ожидание; большие строки передаются частями.
- Кэш preprocessed-плеера и правила освобождения рантайма при смене URL/простое
  сохранены (`V8ChallengeProvider.kt:101` в этой ветке).
- Таким образом, наш offscreen WebView — не «аналог», а порт именно этой
  экспериментальной реализации; V8/j2v8 — это baseline `99ae877`.

## 3. Как это применено в YLight

Наш путь — только SABR (прогрессивные URL не используются), поэтому
преобразование врезано в подготовку `serverAbrStreamingUrl`.

| Этап эталона | Где в эталоне | Где у нас |
|---|---|---|
| выбор билда из `/tv` | `AppServiceCore.java:60-65`, `AppApi.java` | `core/.../innertube/TvPlayerExtras.java` (предпочитает `player_url` из `/tv` над `tv_config`) |
| разбор URL и замена только `n` | `VideoInfoServiceBase.java:112-134`, `VideoUrlHolder.kt:79-85` | `TvPlayerExtras.prepareStreamUrl()` — находит `n=`, percent-декодирует, заменяет **только значение**, остальные байты URL сохраняет |
| вход солвера (`jsc`) | `JsRuntimeChalBaseJCP.kt:121-142` | `app/.../player/TvPlayerRuntime.java:104-111` |
| `new Function('_result', ...)` | `V8ChallengeProvider.kt:179-189` | `TvPlayerRuntime.java:119-121` |
| `webSolveLoaded` | `V8ChallengeProvider.kt:60-85` | `TvPlayerRuntime.java:31-54` |
| рантайм | V8/j2v8 в baseline `99ae877`; `WebViewScriptRuntime` в `experiment/webview` | `app/.../player/WebViewScriptRuntime.java` — offscreen WebView, как в экспериментальной ветке (в YLight нет нативного кода) |
| кэш preprocessed-плеера | `V8ChallengeProvider.kt:137-155` | preprocessed-код остаётся в JS-контексте `TvPlayerRuntime` |
| вызов из резолва | `VideoInfoServiceBase.java:73-80` | `YtMusic.resolveTvAudio()` → `sabrAudio()` → `TvPlayerExtras.prepareStreamUrl()` (`YtMusic.java:958`) |

Порядок в `YtMusic.sabrAudio()`: сначала `prepareStreamUrl(sabrUrl, player)`,
затем добавляется `pot=` — ровно как у эталона, где `n` правится в query, а
session poToken дописывается отдельно (`applySessionPoToken`,
`VideoInfoServiceBase.java:136-139`).

### Отличия реализации (осознанные)

1. **Рантайм.** Baseline эталона (`99ae877`) использует V8 через j2v8
   (нативный), а экспериментальная ветка `experiment/webview` — уже
   `WebViewScriptRuntime` на Android WebView. YLight — чистый Java без натива,
   поэтому повторяет именно экспериментальную реализацию: offscreen WebView 84.
   Скрипты и протокол те же: `jsc(...)` → `new Function('_result', ...)` →
   `webSolveLoaded([...])` → JSON с результатом.
2. **Только SABR.** Мы не обходим все форматы: преобразуется единственный
   `serverAbrStreamingUrl`, который затем используется в SABR-сессии.
3. **`n` декодируется.** Эталон работает с query через `UrlQueryString`; у нас
   значение вырезается по сырому диапазону и `percentDecode`-ится перед
   солвером, а результат пишется обратно в тот же диапазон без пересборки
   query.
4. **Валидация результата.** Перед подстановкой проверяется
   `[A-Za-z0-9_-]{1,256}`; при невалидном ответе — `IOException`, запрос
   уходит по fallback-ветке.

### Особенности WebView 84

- Нет `??=`: meriyah пропатчен `this.refs[n] ??= []` → `this.refs[n] = this.refs[n] ?? []`.
- Нет `.replaceAll`: полифилл в `app/src/main/assets/player/polyfill.js`.
- `Function` из `eval` создаёт функции без доступа к `document/location`;
  `WebViewScriptRuntime.BOOTSTRAP` подменяет `host.Function`, подставляя
  фиктивный `scope`.

### WebView-рантайм: эталон (`experiment/webview`) и YLight

| Свойство | smarttube-lab | YLight |
|---|---|---|
| создание WebView | главный поток | главный поток (`Handler(Looper.getMainLooper())`) |
| сеть / файлы / `content://` | отключены | `setBlockNetworkLoads(true)`, `setAllowFileAccess(false)`, `setAllowContentAccess(false)` |
| ожидание `evaluateJavascript` | 45 с на одно ожидание | 90 с (`WebViewScriptRuntime.TIMEOUT_SECONDS`) — запас на слабый бокс |
| большие строки | передаются частями | 48 KiB чанки (`CHUNK_SIZE`) в `execute()`/`define()` |
| рантайм при смене URL плеера | старый контекст освобождается | `TvPlayerRuntime.ensureRuntime()` закрывает старый (`disposeLocked`) |
| простой | запланирована проверка и освобождение | idle-таймера нет: контекст живёт до смены URL или смерти процесса |
| кэш preprocessed-плеера | по ключу URL | preprocessed остаётся в JS-контексте, привязанном к `loadedPlayerUrl` |

## 4. Результат на устройстве (бокс 21)

- Все SABR POST после преобразования: **200** (9 запросов в первом прогоне,
  7 во втором), `protection status=1`.
- `n` в URL один и тот же на все запросы сессии, `pot=120` символов.
- Воспроизведение: `state=3`, позиция **63 101 мс** в первом прогоне
  (переживает прежнее убийство сервиса на ~61 с), `isForeground=true,
  foregroundId=1001`.
- Контроль: с исходным `n` тот же клиент получает пустой 403 — преобразование
  необходимо, а не косметика.

### Контрольный прогон эталона (smarttube-lab)

`smarttube-lab/docs/player-js.md` §«Что подтвердил контрольный прогон»:
`org.smarttube.beta`, WebView 84, сборка TCL `65ba00d2`, ролик `T1tl66trXTQ`,
TVHTML5, Opus `itag=251`.

| Наблюдение | Исходный `n` в URL | Применён результат |
|---|---:|---:|
| первый ответ медиасервера | `403`, 0 байт | `200`, 164 980 байт |
| все SABR POST | 4 × `403`, 0 байт медиа | 8 × `200`, 1 346 683 байта |
| `protection` в UMP | — | `1` |
| от TV `/player` до первого POST | 68,13 с | 77,13 с |

Вывод эталона: возврат исходного `n` воспроизводит пустой 403, хотя скрипт
выполнился и до отправки прошло больше минуты; задержка сама по себе не
является причиной. Для YLight это подтверждено на своём медиазапросе
(см. выше).

## 5. Подводные камни, зафиксированные разбором

- Хеш плеера нельзя брать из другого источника: `n`-функция привязана к
  конкретному билду (`TclPlayerDataExtractor.kt:21-27`).
- `/tv` и `tv_config` могут отдавать разные билды; эталон берёт плеер из `/tv`,
  `tv_config` — для BotGuard-челленджа. У нас так же.
- У TCL-плеера нет `sig`; попытка решать `sig` по TCL-коду бессмысленна.
- Замена `n` должна сохранять остальные параметры URL байт в байт, включая
  `%`-экранирование и `pot`.
- preprocessed-плеер — мегабайты; его нельзя тащить через Java-строки на каждый
  запрос, он должен жить в JS-контексте (у нас и в `experiment/webview`) или
  V8-глобале (baseline `99ae877`).

## 6. Источники

- Эталон (baseline): `C:/Work/smarttube-gh/smarttube`, коммит `99ae877`,
  `MediaServiceCore/youtubeapi/...`.
- Экспериментальная ветка: `C:/Work/smarttube-lab`, рабочее дерево
  `experiment/webview` (beta 32.93), описание — `docs/player-js.md` в этом
  дереве.
- Локальные доказательства контрольного прогона эталона:
  `C:/Work/YM/mitm/st-n-check-20261209-175458-zocVQM/`
  (`reference.jsonl`, `negative.jsonl`).

## 7. Зависание SABR около 60 секунд

Сравнение от 2026-12-11. Эталон — SmartTube beta 32.93, рабочее дерево
`C:/Work/smarttube-lab`, ветка `experiment/webview`, база `99ae877`.
Строки YLight относятся к рабочему дереву поверх `e9e5762`, включая
незакоммиченные эксперименты с ротацией SABR и обновлением `/player`.

### Наблюдение на боксе 21

Для `hLQl3WQQoQ0` в режиме «Обход DPI» YLight остановился в `BUFFERING` на
`59 993` мс при буфере до `59 981` мс. После `seq 6` запросы на `60 001` мс
возвращались без медиа при `STREAM_PROTECTION_STATUS = 2`
(`ATTESTATION_PENDING`). В ответах на этой границе зафиксированы части UMP
`35`, `47`, `52`, `53` и `58`. Часть `46` (`ReloadPlayerResponse`) в этих ответах
отсутствовала. Скачивание того же видео дошло до той же точки после записи
`SABR n prepared by TV player`. В отдельном контрольном запуске после
перезапуска SmartTube 32.93 на том же боксе журнал подтвердил получение
сегмента 17 для этого `videoId` без сброса PoToken или перезагрузки видео.
Причина устойчивого `PENDING` на стенде остаётся открытой.
[TvPlayerRuntime.java:77][yl-solver] · [SabrSession.java:684][yl-status]

### Когда исполняется солвер

- SmartTube запускает солвер `n` при обработке свежего TV-ответа `/player`.
  Медиаслой использует подготовленный URL для запросов сегментов и напрямую
  принимает URL из `SABR_REDIRECT`. Вызов привязан к подготовке форматов.
  [VideoInfoServiceBase.java:73][st-solver] · [SabrManifest.java:522][st-url] ·
  [SabrStream.java:612][st-redirect]
- TV PoToken запрашивается отдельно при подготовке `/player` и форматов.
  Провайдер переиспользует действующий токен. Интервал 60 с в `PoTokenGate`
  ограничивает частоту сбросов кэша по запросу. В `SabrManifest` отдельные 60 с
  задают минимальный возраст сессии перед повторным inline-обновлением.
  [PoTokenGate.kt:54][st-pot] · [PoTokenGate.kt:25][st-cooldown] ·
  [PoTokenGate.kt:136][st-reset] · [SabrManifest.java:392][st-session-age]

### Восстановление в SmartTube

1. `SabrExtractorInput` проверяет завершённые медиаответы. Ответы на init-запрос
   пропускаются. `SabrStream` для VOD считает подряд идущие ответы без медиа
   при `PENDING` или `PENDING_MISSING` и сбрасывает счётчик при получении медиа
   или выходе из этих статусов. Третий такой ответ приводит к `PoTokenError`.
   [SabrExtractorInput.java:448][st-response-end] ·
   [SabrStream.java:64][st-threshold] · [SabrStream.java:598][st-pending]
2. Политика загрузки передаёт `PoTokenError` на уровень приложения.
   `ErrorFixerController` вызывает `switchNextClient()` и перезагружает текущее
   видео. У этой ветки одна специализированная попытка в серии ошибок,
   счётчик сбрасывается при возобновлении воспроизведения.
   [SabrDefaultLoadErrorHandlingPolicy.java:44][st-load-policy] ·
   [ErrorFixerController.java:197][st-error] ·
   [ErrorFixerController.java:209][st-attempts] ·
   [ErrorFixerController.java:131][st-on-play]
3. `switchNextClient()` инвалидирует кэш форматов. `FormatInfoWrapper` сначала
   пробует сбросить кэш PoToken текущего клиента, если предыдущий ответ был
   пригоден для воспроизведения. При успешном сбросе сохраняется текущий
   клиент. Иначе выбирается следующий клиент. Перезагрузка текущего видео
   снова запрашивает форматы. Позицию сохраняет и восстанавливает штатный
   `VideoStateController`. [YouTubeServiceManager.java:108][st-switch] ·
   [FormatInfoWrapper.kt:76][st-switch-choice] ·
   [VideoLoaderController.java:248][st-format-load] ·
   [VideoLoaderController.java:394][st-reload-video] ·
   [VideoStateController.java:207][st-position-save] ·
   [VideoStateController.java:219][st-position-restore]

`ReloadPlayerResponse` (часть UMP `46`) запускает отдельную ветку.
`SabrExtractorInput` поднимает `SabrReloadPlayerError`. В обработчике приложения
`YouTubeServiceManager.reloadPlayerResponse()` сбрасывает кэш форматов и
сохраняет параметры для следующего `/player` этого видео. После этого видео
загружается заново. [SabrExtractorInput.java:423][st-reload-signal] ·
[ErrorFixerController.java:188][st-reload-error] ·
[YouTubeServiceManager.java:130][st-reload-params]

### Восстановление внутри SABR-сессии YLight

Раньше ответы со статусом `2` попадали в общий счётчик запросов без прогресса.
Теперь `SabrSession` считает для VOD три завершённых медиаответа без аудио при
`ATTESTATION_PENDING`. Классификация VOD берётся из метаданных `/player`.
Init-запросы, редиректы, сигналы перезагрузки и конца трека, неполные ответы
и сетевые ошибки в счётчик не входят. Подходящий аудиосегмент, включая
повтор уже буферизованного, или смена статуса сбрасывают серию.
[YtMusic.java:1292][yl-vod] · [SabrSession.java:624][yl-media] ·
[SabrSession.java:721][yl-streak]

После третьего пустого ответа сессия один раз запрашивает новый bootstrap
через резолвер, переданный адаптером `SabrStreamDataSource`. Резолвер использует
штатное получение источника и подготовку TV SABR URL. Сессия принимает
совместимый ответ для того же видео, клиента и версии аудиоформата. Она
сохраняет буфер, cookie, номера сегментов и позицию. Новые чанки должны
продолжать существующий байтовый диапазон. Совпадающие байты из буфера
пропускаются как дубликаты.
[SabrStreamDataSource.java:67][yl-datasource] · [YtMusic.java:1246][yl-url] ·
[SabrSession.java:409][yl-recovery] · [SabrSession.java:454][yl-bootstrap] ·
[SabrSession.java:785][yl-continuity]

При несовместимом bootstrap, разрыве байтового диапазона или второй серии
пустых ответов чтение завершается с `ContinuationException`. Media3 завершает
загрузку для этой ошибки, и в очереди остаётся текущий трек.
`ReloadPlayerResponse` (часть `46`) сохраняет отдельную ветку обработки.
[SabrSession.java:433][yl-budget] · [SabrSession.java:671][yl-reload] ·
[PlaybackService.java:152][yl-load-policy] · [PlaybackService.java:947][yl-player-error]

### Проверка на боксе 21 2026-12-12

В двух прогонах `hLQl3WQQoQ0` с выбранным режимом «Обход DPI» плеер дошёл до
`59 993` мс. В журнале второго прогона последний полученный аудиосегмент —
`seq 6` на запросе к `50 001` мс. Затем три запроса к `60 001` мс завершились
без медиа. При обновлении источника журнал снова показал `SABR n prepared by
TV player`, затем появилась единственная запись `SABR source refreshed after
three pending responses without media`. Обновлённый bootstrap прошёл проверку
совместимости. На следующие три запроса к той же позиции сервер снова ответил
без аудио при статусе `2`. Плеер перешёл в состояние ошибки с
`ContinuationException` (`SABR attestation still pending after source refresh`).
В выборке TCP-сокетов процесса YLight наблюдались только подключения к порту
443. На боксе был задан системный HTTP-прокси `127.0.0.1:21000`.
[TvPlayerRuntime.java:77][yl-solver] · [SabrSession.java:433][yl-budget]

В первом прогоне YLight упал в потоке автокэша. `SabrDownloader` выбросил
`SabrException` с сообщением `SABR stalled without progress`. Очередь
обрабатывала только `IOException`. Теперь `MediaDownloader` передаёт ошибку
как `IOException` с исходным исключением в качестве причины.
Проверка с 30 локальными UMP-ответами без медиа подтвердила преобразование
ошибки и удаление временного файла. Во втором прогоне автокэш получил HTTP
403, приложение продолжило работать с тем же PID.
[SabrDownloader.java:171][yl-cache-stall] · [MediaDownloader.java:58][yl-cache-io] ·
[CacheService.java:129][yl-cache-failed]

### Сравнение с тем же аккаунтом после сброса кэшей

На боксе 21 у обоих приложений был один и тот же YouTube-аккаунт. Остальная
сессия скрыта в отдельных файлах: сохранённый TV PoToken YLight удалён;
сессионные данные и кэши SmartTube удалены; аккаунт не тронут. Один и тот же
трек `hLQl3WQQoQ0` запускался через прокси `127.0.0.1:21000` последовательно.

- SmartTube после сброса создал новую сессию и воспроизвёл тот же трек.
  Журнал подтвердил части UMP `MEDIA` и `MEDIA_END` (21 и 22) после
  инициализации. Плеер играл и позиция прошла за 60 с.
- YLight после холодного сброса создал новый SABR источник и дошёл до
  `seq 6` на запрос к `50 001` мс. Затем три запроса к `60 001` мс снова
  вернулись без медиа при статусе `2`. Одна попытка обновления источника
  прошла. Обновлённый источник снова за три запроса не прислал аудио, и
  воспроизведение завершилось на `59 993` мс с
  `SABR attestation still pending after source refresh`.
  [SabrSession.java:433][yl-budget]

Вывод ограничен: с одинаковыми аккаунтом, боксом, прокси и треком поведение
различается. Значит сервер видит разные клиентские сессии и SABR-запросы,
а не «один трек или прокси сломан везде». Причина расхождения внутри серверной
проверки attestации открыта. Сохранённый дамп MITM от 9 декабря дополнительно
показывает то же расхождение на уровне первой пары SABR-запросов: длина
тела, поле 5 и путь повторов различались; причины не определяли.
[/C:/Work/YM/mitm/pair-20261209-155557-4yo0rU/ylight.jsonl:31]

### Свежие MITM-трассы с тем же аккаунтом

Свежая пара снята на боксе 21 через цепочку системный/MITM `8899` →
upstream `127.0.0.1:21000`, один аккаунт, один трек. Перед окнами удалялись
только сохранённые PoToken/сессии и кэши; аккаунт не трогался. Сравнение
выполнено офлайн по длинам, именам полей, хэшам и структуре protobuf,
без значений токенов и подписанных URL.

- `/player`: у SmartTube два запроса — TV `1600` B и WEB `1231` B.
  У YLight девять запросов: предварительный ANDROID, основной TV `1609` B,
  WEB `1233` B, а затем повторы TV/WEB при обновлении источника.
  Основной TV-запрос YLight длиннее на 9 B; в нём `serviceIntegrityDimensions.poToken`
  имеет длину 127 символов против 120 у SmartTube. `livingRoomPoTokenId`,
  `visitorData`, `signatureTimestamp` и `cpn` в паре различаются как
  сессионные значения. Ответы по составу форматов в основной паре совпадают:
  22 адаптивных формата, тот же набор `itag`, тот же SABR-хост и тот же
  набор имён query-параметров.
- SABR: первый запрос выходит на один и тот же googlevideo-хост,
  с одинаковым набором query-имён и одинаковыми заголовками по именам.
  Длина тела YLight `1340` B против `1336` B у SmartTube. Разница целиком
  внутри поля 5 (`ustreamer config`, −1 B у YLight) и поля 19
  (`streamerContext`, +5 B у YLight). В поле 19 `clientInfo` совпадает
  побайтно; разница — длина байтов PoToken внутри контекста: у YLight
  95 B, у SmartTube 90 B, что соответствует длинам 127 и 120 символов
  в base64url. Остальные подполя 5 и 19 совпадают по структуре и хэшам.
- Ответы SABR: первые шесть ответов YLight и SmartTube побайтно совпадают
  по длинам и составу UMP-частей. На седьмом запросе YLight сервер отвечает
  `403` с пустым телом, далее чередуются `403` и короткие UMP-ответы
  без медиа при статусе `2`. SmartTube на тех же позициях продолжает
  получать медиа-ответы `200`.
- `att/get`: у SmartTube есть отдельный запрос `398` B; у YLight его нет,
  челлендж берётся из `tv_config`. Это оставшееся структурное отличие
  преамбулы; само по себе оно ещё не доказано как причина отказа.

Вывод шага: расхождение воспроизводится не форматом и не хостом, а сессией.
Единственные воспроизводимые различия в паре — источник челленджа PoToken
(`att/get` против `tv_config`) и длина PoToken (127 против 120).
Следующий шаг — привести получение PoToken к эталонному пути и повторить
живой прогон до и после 60 с.

### Проверка исправления на боксе 21

После приведения PoToken к эталонному пути тот же трек на том же аккаунте
и прокси прошёл границу: журнал показал `challenge: /att/get (TV)`,
PoToken длиной 120 символов, `protection status=1` и медиа-сегменты
`seq 7`–`seq 9` после `60 001` мс. Позиция плеера прошла отметку 60 с
и дошла как минимум до `66 065` мс при буфере `89 981` мс. Отдельного
обновления источника не потребовалось.

Это подтверждает, что прежняя остановка на `59 993` мс была связана с
сессией PoToken, а не с треком, форматом или прокси. Ветка восстановления
`SabrSession` после трёх ответов без медиа остаётся защитной; в этом
прогоне она не понадобилась.

[yl-potlen]: ../app/src/main/java/com/ylight/app/potweb/WebViewPoToken.java#L101
[yl-challenge]: ../app/src/main/java/com/ylight/app/potweb/WebViewPoToken.java#L745

[st-solver]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/videoinfo/VideoInfoServiceBase.java:73
[st-url]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/manifest/SabrManifest.java:522
[st-redirect]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/parser/SabrStream.java:612
[st-pot]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/app/PoTokenGate.kt:54
[st-cooldown]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/app/PoTokenGate.kt:25
[st-reset]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/app/PoTokenGate.kt:136
[st-session-age]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/manifest/SabrManifest.java:392
[st-response-end]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/parser/misc/SabrExtractorInput.java:448
[st-threshold]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/parser/SabrStream.java:64
[st-pending]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/parser/SabrStream.java:598
[st-load-policy]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/exoplayer/errors/SabrDefaultLoadErrorHandlingPolicy.java:44
[st-error]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/ErrorFixerController.java:197
[st-attempts]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/ErrorFixerController.java:209
[st-on-play]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/ErrorFixerController.java:131
[st-switch]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/service/YouTubeServiceManager.java:108
[st-switch-choice]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/service/internal/FormatInfoWrapper.kt:76
[st-format-load]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/VideoLoaderController.java:248
[st-reload-video]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/VideoLoaderController.java:394
[st-position-save]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/VideoStateController.java:207
[st-position-restore]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/VideoStateController.java:219
[st-reload-signal]: /C:/Work/smarttube-lab/exoplayer-amzn-2.10.6/library/sabr/src/main/java/com/google/android/exoplayer2/source/sabr/parser/misc/SabrExtractorInput.java:423
[st-reload-error]: /C:/Work/smarttube-lab/common/src/main/java/com/liskovsoft/smartyoutubetv2/common/app/models/playback/controllers/ErrorFixerController.java:188
[st-reload-params]: /C:/Work/smarttube-lab/MediaServiceCore/youtubeapi/src/main/java/com/liskovsoft/youtubeapi/service/YouTubeServiceManager.java:130
[yl-solver]: ../app/src/main/java/com/ylight/app/player/TvPlayerRuntime.java#L77
[yl-url]: ../core/src/main/java/com/ylight/app/innertube/YtMusic.java#L1246
[yl-vod]: ../core/src/main/java/com/ylight/app/innertube/YtMusic.java#L1292
[yl-media]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L624
[yl-streak]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L721
[yl-datasource]: ../app/src/main/java/com/ylight/app/sabr/SabrStreamDataSource.java#L67
[yl-recovery]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L409
[yl-bootstrap]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L454
[yl-continuity]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L785
[yl-budget]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L433
[yl-reload]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L671
[yl-status]: ../core/src/main/java/com/ylight/app/sabr/SabrSession.java#L684
[yl-cache-stall]: ../core/src/main/java/com/ylight/app/sabr/SabrDownloader.java#L171
[yl-cache-io]: ../app/src/main/java/com/ylight/app/player/MediaDownloader.java#L58
[yl-cache-failed]: ../app/src/main/java/com/ylight/app/player/CacheService.java#L129
[yl-load-policy]: ../app/src/main/java/com/ylight/app/player/PlaybackService.java#L152
[yl-player-error]: ../app/src/main/java/com/ylight/app/player/PlaybackService.java#L947
