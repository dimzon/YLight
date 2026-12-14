# Доступ к данным приложения на планшете под рутом (Magisk)

Стенд: Digma Pro PRIME 18 MS1001PL, serial `T00M10N3301372` (USB), Android 13.
Magisk: пакет скрыт (имя вида `ffseogbu.bimb`), Zygisk включён, Shamiko
установлен, DenyList пуст, Enforce DenyList выключен (состояние на момент
настройки; перед работой перепроверять в приложении Magisk).

## Коротко

- **Чтение** приватных файлов приложения от `su` работает (uid=0). Выгрузка
  бинаря — только через `adb exec-out` + python; пайпы PowerShell бинарь портят.
- **Запись** в приватные каталоги приложения обычным `su` не проходит:
  `Permission denied` даже при uid=0, полных capabilities и Permissive.
  Блокер ниже SELinux (изоляция namespace adb-su). Обход через демона
  Magisk: `su -t 1` — проверено. Подробности в разделе «Запись».
- **`run-as`** работает только для debuggable-сборок. На текущей
  release-сборке (versionCode 1077, без флага DEBUGGABLE) отвечает
  `package not debuggable`. На debug-сборке чтение через `run-as` проверено
  (база и кэш-аудио тянулись успешно).

## Проверка девайса перед работой (обязательно)

В adb-окружении висят несколько одинаковых боксов Model-X3
(`192.168.1.21–24:5555`) — это **не** Digma. Перед любыми записями:

```
adb devices
adb -s T00M10N3301372 shell getprop ro.product.model   # ожидается: Digma Pro PRIME 18 MS1001PL
adb -s T00M10N3301372 shell su -c id                    # uid=0(root) context=u:r:magisk:s0
adb -s T00M10N3301372 shell run-as com.ylight.app id    # release: "package not debuggable"
```

## Чтение данных приложения (проверено)

Бинарно-безопасная выгрузка: `exec-out` + перехват stdout в python.

```python
import subprocess

r = subprocess.run(
    ["adb", "-s", "T00M10N3301372", "exec-out", "su", "-c",
     "cat /data/data/com.ylight.app/files/cache/LIY-r9vtOiA.q0.m4a"],
    capture_output=True)
open("out.m4a", "wb").write(r.stdout)  # 4252247 байт, в начале ftyp
```

- На debug-сборке тот же приём работает через `run-as` вместо `su`.
- БД тянуть тройкой `ylight.db` + `ylight.db-wal` (+`-shm`) в одну папку под
  теми же именами — python `sqlite3` применит WAL при открытии.
- `su cp` из app-каталогов в `/sdcard` падал с `Permission denied`
  (проверено) — не использовать этот путь.
- `adb pull /data/data/...` не работает: у shell-uid нет прав на app-private.

## Запись в данные приложения

- `su` → запись в `/sdcard` работает (проверено). Обычный `su` в
  `/data/data/<pkg>/...` писать не может (проверено на `files/cache`),
  а вот `su -t 1` — может (см. ниже).
- Permissive включён Magisk-модулем (`service.sh` с `setenforce 0` при
  загрузке; напрямую от adb-su `setenforce` запрещён — проверено, а из
  демона Magisk при старте работает: после перезагрузки `getenforce` =
  Permissive). **Но запись в app-каталоги от этого не заработала**:
  создание файла в `files/cache` по-прежнему `Permission denied` при
  полном CapEff, обоих написаниях пути (`/data/data/…` и `/data/user/0/…`)
  и `su -mm` — блокер ниже MAC, на уровне namespace adb-su. `runcon`
  в домен приложения тоже мёртв: `exec sh: Permission denied`.
  Для справки: permissive отключает только MAC-слой; DAC-права приложений
  продолжают работать — чужие приватные каталоги для приложений остаются
  закрыты, просто исчезает второй контур защиты от побега
  скомпрометированных процессов. Вывод по обычному `su` (`su`, `su -mm`,
  обычный и permissive режимы): запись в app-каталоги не работает ни в
  каком — adb-su наследует namespace shell-процесса, и на этой прошивке
  оттуда закрыта запись в `/data` (проверено: `/data/system` тоже denied,
  хотя mount RW, caps полные, userns нет). **Рабочий обход через демона:
  `su -t 1`** — Magisk запускает команду в namespace процесса pid 1 (init):
  создание файла в `files/cache` проходит (проверено в Permissive).
  Файл при этом создаётся от root — следом нужны `chown <uid приложения>`
  и `restorecon`, иначе приложение файл не откроет. Прочие пути записи:
  debug + `run-as` ниже, либо временный Magisk-модуль, чей `service.sh`
  пишет при загрузке в init-контексте. Откат permissive: удалить модуль
  «Permissive SELinux» в приложении Magisk и перезагрузиться.
- Основной путь записи: **debug-сборка + `run-as`** (исполнение от uid
  приложения — файлы получаются с правильным владельцем и SELinux-контекстом).
  Чтение через `run-as` на debug проверено; запись тем же путём — по той же
  семантике uid.
- На release-сборке перед записью: поставить debug поверх
  (`adb install -r -d YLight-debug.apk` — флаг `-d` нужен, потому что у
  debug versionCode 1 против release 1077; данные сохраняются), записать,
  вернуть release.

## Перед правкой БД и prefs

- Бэкап файла (правило из AGENTS.md: перед правкой prefs — бэкап).
- Остановить процесс: `am force-stop com.ylight.app`, иначе живой процесс
  перезапишет правку из памяти или повредит WAL.

## Запуск неэкспортируемых активити

`adb shell am start -n com.ylight.app/com.ylight.app.player.VisualizerActivity`
даёт `SecurityException: not exported`. Через su работает:

```
adb -s T00M10N3301372 shell su -c "am start -n com.ylight.app/com.ylight.app.player.VisualizerActivity"
```

## Особенности Magisk на этом планшете

- Пакет Magisk скрыт под случайным именем — искать по слову «magisk» в
  списке пакетов бесполезно.
- su-контекст: `u:r:magisk:s0`. uid=0, но SELinux MAC строже DAC: чтение
  `app_data_file` разрешено, запись — нет.
- Shamiko при пустом DenyList и выключенном Enforce ничего не прячет
  (состояние на настройку).

## Типичные ошибки

- `adb pull /data/data/...` — всегда мимо (права shell).
- PowerShell `>` для бинаря — молча портит файл (кодировки/CRLF). Только
  `exec-out` + python `capture_output`.
- `run-as` на release — `package not debuggable`; лечится debug-сборкой,
  а не рутом.
- `su cp` app → sdcard — `Permission denied`; используйте `exec-out cat`.
- Не тот девайс в `adb devices` (Model-X3 ×4 в сети) — проверяйте
  serial и модель перед записями.
