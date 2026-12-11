# Граммофон — процедурная модель и иконка YLight

Высокополигональная модель граммофона на Three.js. Это источник иконки
лаунчера YLight и интерактивного просмотрщика. Геометрия строится
процедурно в `gramophone.js`, без внешних 3D-ассетов.

- **446 764 треугольника**, 245 мешей, 12 лепестков раструба.
- PBR-материалы: дерево, никель, латунь, шеллак, сукно.
- Пять вариантов отделки раструба: никель, золото, бронза, медь, латунь.
- Иконка: adaptive foreground 432 px, один растровый слой на все плотности.

## Быстрый старт

```bash
cd tools/gramophone
npm ci
python -m pip install -r requirements.txt
npm run build          # автономный index.html (Three.js внутри)
npm run render:icon    # icons/src/gramophone_render_768.png
python build_launcher_icons.py
```

`index.html` открывается двойным кликом: это полностью автономная сборка
без CDN. Если браузер блокирует локальные модули, запустите статический
сервер в этой папке (`python -m http.server`) и откройте `http://localhost:8000/`.

## Что внутри

| Файл | Назначение |
|---|---|
| `gramophone.js` | Процедурная геометрия и материалы. Экспортирует `createGramophone()`, `setHornFinish()`, `countGramophone()`. |
| `viewer.js` | Интерактивный просмотр: орбита, ракурсы, свет, сетка, автообзор, экспорт GLB. |
| `viewer-template.html` | Разметка и стили просмотрщика. Собирается в `index.html`. |
| `build.mjs` | esbuild: `viewer.js` + Three.js → автономный `index.html`. |
| `render-icon-master.html` | Сцена для мастер-рендера: ортокамера, прозрачный фон 768×768. |
| `render-icon-master.mjs` | Playwright-рендер: поднимает локальный сервер, вызывает `window.draw()`, пишет PNG. |
| `build_launcher_icons.py` | PNG-мастер → `app/src/main/res`, `icons/android-lite`, `icons/android`. |
| `gramophone_monochrome.xml` | Трассированный силуэт для themed icons Android 13+. |
| `package.json` / `package-lock.json` | Зависимости: three, esbuild, playwright. |

## Полная цепочка

```text
gramophone.js
  │  процедурная геометрия (446 764 треугольника)
  ▼
render-icon-master.html  ── Three.js, ортокамера, alpha ──┐
  │                                                        │
  │  render-icon-master.mjs (Playwright + Chrome)          │
  ▼                                                        │
icons/src/gramophone_render_768.png  ◄─────────────────────┘
  │
  │  build_launcher_icons.py (Pillow + CairoSVG + NumPy)
  ├──► app/src/main/res/          adaptive icon для APK
  ├──► icons/android-lite/        1 WebP + XML-слои
  └──► icons/android/             полный PNG-набор 5 плотностей
          │
          ▼
     build-debug.bat / build-release.bat
```

`icons/` в `.gitignore`: мастер-рендер и полные наборы — локальные
генерируемые артефакты. Отслеживается только `app/src/main/res/`.

## Модель

### Геометрия

- **Раструб.** 12 лепестков, сетка 432×144 (внутренняя и наружная
  поверхности), толщина стенки и отбортовка по краю. Форма задаётся
  кубической кривой и лепестковой модуляцией; швы спаяны отдельными
  трубками.
- **Корпус.** Ступенчатый плинт, филёнки с резным обрамлением, угловые
  пилястры с камышовой резьбой, эмалевая табличка «Граммофонъ».
- **Механика.** Диск с сукном, шеллачная пластинка с канавками и
  этикеткой, тонарм, звукосниматель с иглой, заводная ручка.
- **Материалы.** Процедурные текстуры дерева и металла, PBR-отражения
  `RoomEnvironment`, тонирование ACES.

### Отделки

`setHornFinish(root, id)` перекрашивает четыре группы материалов раструба:
внутреннюю и наружную поверхность, ободок/швы и фальцы. Доступны
`silver`, `gold`, `bronze`, `copper`, `brass`. По умолчанию — `silver`.

```bash
npm run render:icon -- --finish bronze
```

### Просмотрщик

`npm run build` собирает `index.html` с:

- орбитальным управлением, зумом и четырьмя ракурсами;
- двумя схемами освещения (музей/студия);
- переключением отделки раструба;
- каркасным режимом и автообзором;
- экспортом текущего вида в GLB (текстуры встроены).

## Рендер мастер-иконки

`render-icon-master.mjs`:

1. Поднимает HTTP-сервер на `127.0.0.1` (нужен для ES-модулей и
   `node_modules`).
2. Запускает Chrome через Playwright (`channel: 'chrome'`), при отсутствии —
   встроенный Chromium.
3. Ждёт `window.__ready`, вызывает `window.draw({finish})`.
4. Сохраняет PNG 768×768 с прозрачным фоном.

Параметры кадра: ортокамера ±3.6, цель `(0.03, 2.47, 0.37)`, смещение
камеры `(-1.55, 2.67, 11)`, экспозиция 1.24. Рендер детерминирован:
повторный запуск даёт побайтово тот же PNG.

```bash
npm run render:icon
npm run render:icon -- --finish gold --out ../../icons/src/gramophone_render_768.png
```

## Сборка ресурсов Android

`build_launcher_icons.py`:

1. Считает минимальную описанную окружность силуэта (алгоритм Уэлцля).
2. Масштабирует рендер так, чтобы окружность заняла `32.45 dp`.
3. Обрезает по safe zone `33 dp` (66 dp внутри слоя 108 dp).
4. Пишет foreground 432 px (108 dp при xxxhdpi) в WebP q88.
5. Собирает `drawable`-градиент, монохромный VectorDrawable и adaptive XML.
6. Синхронизирует три набора и проверяет, что в `app/src/main/res` нет
   растровых дублей по плотностям.

Почему один foreground: Android выбирает ресурс по плотности. Если бы
`ic_launcher_foreground.png` лежал в `mdpi…xxhdpi`, на соответствующем
экране он мог бы перекрыть adaptive icon. Сейчас foreground существует
только в `mipmap-xxxhdpi`, а `mipmap-anydpi-v26/ic_launcher.xml` всегда
выигрывает у растровых вариантов.

Ожидаемый вывод:

```text
render: (768, 768), enclosing circle r=304.82px
foreground: 432px, silhouette radius 32.62dp (safe zone 33dp)
android-lite total: 15.1 KB
android total:      374.9 KB
```

## Как изменить

| Что | Где |
|---|---|
| Форма раструба, лепестки, кривая | `gramophone.js`, `hornPoint()` и `petals` |
| Детали корпуса и тонарма | `gramophone.js`, группы `cabinet`, `player`, `mech` |
| Отделка по умолчанию | `setHornFinish(root, 'silver')` в `gramophone.js` |
| Ракурс иконки | `render-icon-master.html`: `x`, `y`, `exposure`, `target` |
| Цвет фона иконки | `TEAL` и `BACKGROUND_XML` в `build_launcher_icons.py` |
| Монохромный контур | `gramophone_monochrome.xml` (viewport 108×108) |
| Качество WebP | `quality=88` в `write_set()` |

После изменения модели:

```bash
npm run render:icon
python build_launcher_icons.py
cd ../.. && build-debug.bat
```

## Проверка

Сборка ресурсов:

```bash
python build_launcher_icons.py
```

Ожидаемо: `silhouette radius 32.62dp`, `android-lite 15.1 KB`,
`android 374.9 KB`, без исключений.

Проверка APK:

```bash
aapt2 dump resources app/build/outputs/apk/debug/app-debug.apk \
  | grep -A 2 'mipmap/ic_launcher'
```

Должно быть:

```text
resource ... mipmap/ic_launcher
  (anydpi) (file) res/mipmap-anydpi-v26/ic_launcher.xml type=XML
resource ... mipmap/ic_launcher_foreground
  (xxxhdpi) (file) res/mipmap-xxxhdpi-v4/ic_launcher_foreground.webp
```

То есть ровно один растровый слой и ни одного `ic_launcher.png` по
плотностям. Хэш foreground в APK должен совпадать с
`app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.webp`.

## Зависимости

- Node.js 20+.
- `three@0.180.0`, `esbuild@0.25.10`, `playwright@1.65.2`.
- Python 3.10+, Pillow, CairoSVG, NumPy (`pip install -r requirements.txt`).
- Chrome (для `channel: 'chrome'`) или `npx playwright install chromium`.

Если Chrome уже установлен, браузер Playwright не нужен:

```bash
PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD=1 npm ci
```

## Legacy

Старые генераторы относятся к прежней коралловой иконке и не должны
использоваться:

- `icons/generate_icons.py` — векторная эмблема;
- `icons/3d/make_icon.py` — старый 3D-рендер;
- `icons/3d/update_background.py` — коралловый фон.

Все три требуют флаг `--legacy` и без него завершаются с пояснением.
`icons/3d/gramophone.html` — старая сцена, не связанная с текущей моделью.

## Лицензии

Three.js — MIT, esbuild — MIT, Playwright — Apache-2.0. Геометрия и
материалы модели оригинальные.
