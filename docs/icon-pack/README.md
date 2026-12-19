# UI-иконография «Граммофонъ» (YLight)

Материалы по набору UI-иконок: бриф, архивы от дизайнера и спецификации к ним.

## Документы

- [Бриф для дизайнера](./../icon-brief.md) — семантика ключей, требования, приоритеты, приёмка.
- [`SPEC_P0.md`](./SPEC_P0.md) — таблица P0-набора: ключ, категория, mirrorable, SVG, Android XML.
- [`SPEC_P1_P2.md`](./SPEC_P1_P2.md) — таблица P1/P2-набора.

## Архивы

| Файл | Ключей | Содержимое |
|---|---|---|
| `grammofon_ylight_p0_icons.zip` | 46 | P0: `src-svg/`, `android-res/drawable/`, `android-res/drawable-notif/`, `badges-12-18/`, `SPEC.md` |
| `grammofon_ylight_p1_p2_icons.zip` | 118 | P1/P2: `src-svg/`, `android-res/drawable/`, `android-res/drawable-notif/`, `empty-states-48-96/`, `SPEC_P1_P2.md` |

## Статус интеграции

В `app/src/main/res/drawable/` установлены 43 иконки, используемые текущим UI:

- навигация: `ic_nav_home/search/library/settings/back`;
- транспорт: `ic_playback_play/pause/next/previous`;
- режимы: `ic_mode_shuffle_on/off`, `ic_mode_repeat_off/all/one`;
- плеер: `ic_info`, `ic_viz_open`, `ic_fullscreen_enter`, `ic_rating_none/liked/disliked`, `ic_fullscreen_exit`;
- мини-плеер: `ic_dsp`;
- главная: `ic_rating_liked`, `ic_download`, `ic_media_playlist`;
- списки/очередь: `ic_badge_downloaded`, `ic_badge_cached`, `ic_card_play_badge`, `ic_reorder`;
- поиск: `ic_source_music`, `ic_source_video` (с tint `text_secondary`);
- коллекция: `ic_share`;
- визуализатор (OSD): `ic_viz_picker`, `ic_viz_settings`;
- уведомления: `ic_notif_app`, `ic_notif_download`, `ic_notif_download_done`, `ic_notif_error`, `ic_notif_play`, `ic_notif_pause`, `ic_notif_close`.

Остальные ключи P1/P2 (меню, секции настроек, строки DSP, пустые состояния, типы медиа, классические `seek/stop/rewind`, P2-слоты) не устанавливались: соответствующих элементов интерфейса в приложении пока нет.

## Известные замечания к набору

- `ic_mode_repeat_off` и `ic_mode_repeat_all` визуально почти неразличимы (разница 0.5 юнита в стыках) — нужна правка дизайнера.
- `ic_settings_version` побайтово совпадает с `ic_timer_sleep_off`; `ic_empty_network` совпадает с `ic_timer_off`; `ic_head_tracking_off` ≈ `ic_media_artist` ≈ `ic_settings_account`.
- `badges-12-18/` и `empty-states-48-96/` в архивах — копии 24dp-исходников без адаптации размеров.
- 144 из 164 XML используют `strokeColor`/`strokeWidth` вместо конвертированных в заливку контуров; в Android работает, но это отклонение от §5.1 брифа.
