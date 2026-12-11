# YLight — правила работы над проектом

## Референс: как читать данные из YouTube

**Единственный референс поведения** — SmartTube beta 32.93 в
`C:\Work\smarttube-lab`, ветка `experiment/webview` (база `99ae877`, замена
JS-рантайма на WebView лежит в рабочем дереве). На боксе пакет
`org.smarttube.beta`.

Где что описано:
- `C:\Work\smarttube-lab\docs\player-js.md` — полный путь: TV `/player` →
  `serverAbrStreamingUrl` → вычисление `n` через WebView → SABR POST; при
  отказе SABR — второй TV `/player` как `TV_SAMSUNG` `5.20260707` →
  `adaptiveFormats` → DASH/WebM по HTTP Range (GET `206`).
- Трассы контрольных прогонов:
  `C:\Work\YM\mitm\st-n-check-20261209-175458-zocVQM`
  (`negative.jsonl`, `reference.jsonl`).
- Наши документы по SABR: `YLight/docs/android-session.md`; по n-рантайму:
  `YLight/docs/rhino-n-runtime.md` (WebView оставлен).
- Внешние репозитории и их лицензии: `YLight/docs/references.md`.

Правила:
- **Не выдумывать новые способы.** Сначала снять, что делает референс в тех
  же условиях (та же сеть, аккаунт, трек), и сравнить запросы/ответы.
- Для сравнения под тем же аккаунтом использовать бэкап токена
  `C:\Work\YM\our-backups\ylight_auth_1796861882.xml` (`refresh_token_v3`) и
  подсунуть его референсу. Файл чувствительный: не коммитить.
- Утверждение доказано только по проводу или логу с обеих сторон
  (эталон vs мы), побайтово/по заголовкам.

## Сеть: единая точка

**Нельзя создавать HTTP-клиенты по месту.** Любой клиент и любой вызов к
YouTube идёт только через один класс:

`core/src/main/java/com/ylight/app/net/YouTubeHttp.java`

- Конфигурация (сетевой режим, прокси, cookie jar, таймауты, HTTP/1.1)
  задаётся **только** в `YouTubeHttp` (`baseBuilder`/`tricks`).
- Режимы: `network_mode` 0 system / 1 tricks (fake-SNI: DoH + decoy SNI) /
  2 HTTP proxy / 3 SOCKS proxy.
- Варианты берутся у фабрики: `YouTubeHttp.get().api()` (API, режим
  применяется), `.plain()` (без tricks-транспорта), `.stream()` (медиа, без
  read timeout). Для модификации — `.newBuilder()` от одного из них.
- `new OkHttpClient.Builder()` вне `YouTubeHttp` запрещено. Именно из-за
  этого один клиент однажды остался без прокси, а другой без кук.
- Вызовы (GET страницы, GET без заголовков, POST JSON BotGuard) также живут
  в `YouTubeHttp`; потребители не собирают `Request` со своими заголовками,
  если это стандартный вызов YouTube.
- `InnerTube` больше не владеет клиентами, а делегирует в `YouTubeHttp`.

## Архитектура

- Логика отделена от UI и проверяема на JVM (core не зависит от Android).
- Никаких «умных» решений за пользователя: сомнительное — измерять на проводе.

## Сборка и стенд

- Сборка только через `build-debug.bat` / `build-release.bat`
  (`JAVA_HOME=C:\Work\tools\jdk17\jdk-17.0.20.1+1`,
  `ANDROID_SDK_ROOT=C:\Work\tools\androidsdk`), не запускать gradle вручную.
- Стенд: бокс `192.168.1.21:5555`.
- **Никогда** `pm clear` и никаких операций с данными пользователя без
  явного разрешения и бэкапа. Перед правкой prefs — бэкап файла.
- Прокси-захват: mitmproxy на 8899, `adb reverse tcp:8899 tcp:8899`,
  аддон `C:\Work\YM\mitm\capture.py` пишет все домены с заголовками и телом.

## Проверка

- Утверждение считается доказанным только по факту на проводе или по логу
  с обеих сторон (эталон vs мы), побайтово/по заголовкам.
- Не выдавать догадки за наблюдения.
