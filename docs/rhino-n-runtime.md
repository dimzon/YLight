# Rhino-рантайм для `n`: эксперимент и результаты

Документ фиксирует попытку заменить WebView-рантайм преобразования `n` на
чистый Java (Rhino): что было сделано, что измерено на JVM и на боксе 21,
почему в итоге оставлен WebView.

Связанные документы:

- `docs/n-parameter.md` — что вообще делает эталон с `n`;
- `docs/android-session.md` — путь файла и SABR на Android.

## 1. Зачем

Текущий `n`-рантайм YLight — offscreen WebView с EJS-скриптами. Это работает,
но тянет WebView, главный поток и отдельный процесс. Rhino — единственный
зрелый JS-движок на чистом Java, пригодный для Android (без нативного кода).
Цель: тот же EJS-пайплайн, но внутри процесса, без WebView.

## 2. Что выяснилось про совместимость

### 2.1. Rhino не переваривает текущий ES6-плеер

`tv-player-es6-tcl.js` (2.61 МБ) EJS-preprocess в Rhino проходит, но
`new Function('_result', preprocessed)` не компилируется. В preprocessed-теле:

| Конструкция | Количество |
|---|---:|
| `class`-декларации | 144 |
| `class`-выражения | 906 |
| `SpreadElement` | 237 |
| `await` | 238 |
| `yield` | 34 |

Rhino 1.9.2 не поддерживает классы и `async`; spread в вызове функции
(`f(...args)`) тоже не поддерживается (в массивах — поддерживается).
Предварительная транспиляция плеера в ES5 ломает EJS: `modifyPlayer`
падает с `unexpected structure`, потому что ищет исходную структуру функций.

### 2.2. ES5-вариант TCL-плеера

У того же билда (пример: `65ba00d2`) есть ES5-варианты:

- `tv-player-ias.vflset/tv-player-ias.js` — обычный TV, ES5, но **другой
  результат `n`**: на пробном входе `34yA9wpuGElAOuB` против
  `UQz8iKzltpn6O85p2` у TCL. Не подходит.
- `tv-player-ias-tcl.vflset/tv-player-ias-tcl.js` — ES5 + TCL. Даёт **тот же
  `n`, что и ES6 TCL**:

| Вход | `tv-player-es6-tcl` | `tv-player-ias-tcl` |
|---|---|---|
| `5cNpZqIJ7ixNqU68Y7S` | `UQz8iKzltpn6O85p2` | `UQz8iKzltpn6O85p2` |
| `9hS7QMJZi2RQxFCW` (реальный из сессии) | `FUITSdtuog1ddw` | `FUITSdtuog1ddw` |

Значение `FUITSdtuog1ddw` — ровно то, что ушло в реальном SABR POST,
получившем `200`. Проверено также на 8 разных входах: полное совпадение.

### 2.3. Что пришлось адаптировать

1. **ES5-транспиляция библиотек.** `polyfill.js`, `meriyah-6.1.4.min.js`,
   `astring-1.9.0.min.js` прогнаны через Babel (`@babel/preset-env`,
   `targets: ie11`) — иначе Rhino не парсит классы внутри meriyah.
2. **Патч `yt.solver.core.js`.** Rhino не принимает `const` в `for-of`/
   `for-in`; 20 вхождений `for (const ` заменяются на `for (let ` при
   загрузке (`RhinoTvPlayerRuntime.java:163-164`).
3. **Плеер `ias-tcl`.** URL собирается из того же хеша:
   `/s/player/<hash>/tv-player-ias-tcl.vflset/tv-player-ias-tcl.js`.
4. **Rhino 1.9.2.** 1.7.15 (Java 8, class v52) падает на
   `Array.prototype.fill` в meriyah, затем на синтаксисе тела; добавлять
   недостающие полифилы не доводили до конца.

## 3. JVM-смок

Стенд: `C:/Work/YM/rhino-harness/Smoke.java`, ES5-ассеты —
`C:/Work/YM/rhino-transpile/es5/`, Rhino 1.9.2 и плееры —
`C:/Work/YM/rhino-smoke/` (скачаны через прокси 2080, хэши сверены).

Запуск:

```text
java -Xmx3g -cp '.;rhino-1.9.2.jar' Smoke <es5-assets> <tv-player-ias-tcl.js> <n>
```

Измерения (интерпретируемый режим, `-1`):

| Этап | Время |
|---|---:|
| polyfill + meriyah + astring + core | 0.8–1.1 с |
| `jsc` preprocess `ias-tcl` | 46–51 с |
| `new Function('_result', ...)` | 0.5–0.6 с |
| solve одного `n` | 1.0–1.5 с |
| Итого один прогон | ~54 с |

Результат на реальном `n` `9hS7QMJZi2RQxFCW`: `FUITSdtuog1ddw` — совпадает
с фактическим запросом, принятым сервером.

## 4. Интеграция в приложение

- `app/build.gradle` — `implementation 'org.mozilla:rhino:1.9.2'`.
- `app/src/main/assets/player/rhino-es5/` — ES5-библиотеки и лицензии.
- `core/.../TvPlayerExtras.java:33-51` — вариант `VARIANT_TCL_IAS`;
  `load()` берёт `tv-player-ias-tcl` (`:179-190`).
- `app/.../player/RhinoTvPlayerRuntime.java` — реализация
  `MediaUrlProcessor`:
  - один рабочий поток, все вызовы Rhino сериализованы (`:91-117`);
  - `Context.VERSION_ES6`, `setOptimizationLevel(-1)`;
  - загрузка ES5-ассетов, патч `for (const`, `jsc(...)`,
    `new Function('_result', preprocessed)` (`:145-204`);
  - solve через `webSolveLoaded` и разбор JSON (`:119-143`, `:226+`).
- `app/.../AppWiring.java:37` — флаг `USE_RHINO_N_RUNTIME`, по умолчанию
  **false**; при true выбирается `VARIANT_TCL_IAS` + Rhino, иначе WebView.
- `app/proguard-rules.pro` — keep-правила Rhino для release-сборки.

## 5. Прогон на боксе 21

Устройство: `192.168.1.21` (Android 9), debug APK с `USE_RHINO_N_RUNTIME=true`.

| Метрика | Результат |
|---|---|
| Загрузка EJS-библиотек | **8.2 с** |
| Preprocess `ias-tcl` | **не завершился за 10 мин 20 с** (первый прогон 420 с, второй 620 с) |
| Память | ~390 МБ RES, Dalvik heap в пределах лимита 256 МБ, OOM нет |
| Ошибки | нет `NoClassDefFoundError`, `FATAL`, `OutOfMemory` |
| CPU | ~100% одного ядра, процесс жив |

То есть Rhino на Android **запускается и работает без падений**, но
preprocess на этом TV-боксе более чем в 13 раз медленнее JVM. Для
воспроизведения это неприемлемо: WebView делает тот же preprocess за
десятки секунд.

После теста флаг переключён на `false`, APK пересобран и установлен;
WebView-воспроизведение проверено: `state=3, position=33000ms,
buffered=49981ms`.

## 6. R8

Проверено на `org.mozilla:rhino:1.9.2`:

| Режим | Результат |
|---|---|
| R8 без keep-правил | от Rhino остаются только `Messages*.properties` (~89 КБ); классы удалены |
| `-keep class org.mozilla.javascript.** { *; }`, dex | `classes.dex` 1 188 072 Б (zip 577 449 Б); D8 без R8 — 1 600 556 Б |
| то же, classfile-jar | 1 481 190 Б (исходный jar 1 677 086 Б); JVM-смок проходит |
| keep только `main` (shrink по использованию) | jar 706 532 Б, но в рантайме NPE (`computeIfAbsent`) — нельзя |

Обязательные правила:

```text
-keep class org.mozilla.javascript.** { *; }
-dontwarn jdk.dynalink.**
-dontwarn java.beans.**
-dontwarn javax.script.**
```

Без `-dontwarn` R8 падает на отсутствующих в Android JDK-классах
(`jdk.dynalink.*`, `java.beans.*`, `javax.script.*`). Rhino также грузит
`org/mozilla/javascript/resources/Messages*.properties` и
`META-INF/services/org.mozilla.javascript.RegExpLoader` по имени — их нельзя
выкидывать.

## 7. Альтернативные движки

- **GraalJS** — полноценный современный JS на JVM, но это Truffle/JVMCI и
  JDK-интерфейсы; на Android (Dalvik/ART) не работает. Для Android-приложения
  не вариант.
- **Karate JS** — лёгкий ES6-подмножество на Java. Meriyah использует классы
  и поля классов, preprocessed-плеер — классы/async/spread; без такой же
  транспиляции Karate JS их не выполнит. Как замена Rhino не проверялся.

## 8. Вывод и что дальше

- Rhino **функционально пригоден** (JVM: правильный `n`, реальный SABR 200;
  Android: стартует без ошибок), но **по скорости непригоден** на боксе 21:
  первый preprocess >10 минут.
- Оставлен WebView; Rhino-код и ассеты лежат за флагом
  `USE_RHINO_N_RUNTIME=false` (коммит `dcc217f`).
- Вернуться к Rhino имеет смысл только с кэшем preprocessed-плеера и
  фоновым прогревом: первый запуск на новый билд всё равно 10+ минут, дальше
  solve ~1–2 с; при смене билда YouTube кэш инвалидируется.
- Практический кандидат на ускорение — не Rhino, а уменьшение объёма
  preprocess (например, кэш preprocessed-плеера с диска/сервера) либо
  гибрид: WebView-preprocess + Rhino-solve. Оба варианта требуют отдельной
  проверки.
