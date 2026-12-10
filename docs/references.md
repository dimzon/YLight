# Внешние референсы и репозитории

Зафиксировано 2026-12-10. Локальные клоны для изучения (в сборку не входят):

- `C:\Work\YM\firetube-ref`
- `C:\Work\YM\freetube-android-ref`
- `C:\Work\YM\quietplay-ref`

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

## Правила использования

- Идеи и ссылки — можно; код — только с учётом лицензии. GPL-3.0 совместима с
  YLight; CC BY-NC-ND 4.0 — нет (запрещает модифицированные версии и
  коммерческое использование).
- Для вопроса «что делает YouTube» референс — SmartTube lab, а не сторонние
  приложения; см. `AGENTS.md`.
