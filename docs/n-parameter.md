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
