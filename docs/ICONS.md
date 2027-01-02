# Icons

## In-app icons
- Source: **Material Symbols Rounded**, Apache 2.0 licence, from <https://fonts.google.com/icons>.
- Settings: weight 400, grade 0, optical size 24. Active icons use fill 1, all others fill 0.
- Download them as Vector Drawables into `core/designsystem/src/main/res/drawable/`.
- Name them `ic_<meaning>_24.xml`, for example `ic_hint_24.xml`. Use the meaning in the app, not the name of the original symbol.
- Do not add the `material-icons-extended` library. It is very large compared with the few icons needed.
- Do not use emoji as icons, because every device draws them differently.

### Usage
- Size 24dp with a touch area of 48dp. `IconButton` already provides the touch area.
- Take the colour from the theme through `tint`. Do not store colours in the icon file.
- Icons that are not obvious need a label. Only familiar ones may stand alone: back, menu, pause, settings.
- Directional icons (back) set `android:autoMirrored="true"`.

### List
| File | Meaning | Original symbol | Phase |
|---|---|---|---|
| `ic_back_24` | Back | `arrow_back` | 2 |
| `ic_menu_24` | Menu | `more_vert` | 3 |
| `ic_fit_board_24` | Show the whole board | `fit_screen` | 2 |
| `ic_play_24`, `ic_pause_24` | Play, pause | `play_arrow`, `pause` | 3 |
| `ic_preview_24` | View the full picture | `image` | 3 |
| `ic_settings_24` | Settings | `settings` | 3 |
| `ic_sound_on_24`, `ic_sound_off_24` | Sound | `volume_up`, `volume_off` | 3 |
| `ic_done_24` | Completed | `check_circle` | 3 |
| `ic_replay_24` | Play again | `replay` | 3 |
| `ic_hint_24` | Hint | `lightbulb` | 4 |
| `ic_edges_24` | Edge pieces only | `border_outer` | 4 |
| `ic_gather_24` | Gather pieces | `compress` | 4 |
| `ic_favorite_24` | Favourite | `favorite` | 4 |
| `ic_add_photo_24` | Use my photo | `add_photo_alternate` | 4 |

Add an icon only when a screen needs it, and update this table.

## App icon
**Status:** a custom icon is in place. The owner may change the design before phase 6.

Design: a cream puzzle piece on a blue `#1F5FA8` background, with an orange `#FFB870` tab on the right. It contains no text and does not resemble the logo of another game.

| Layer | Requirement |
|---|---|
| Foreground | 108x108dp vector, with the important part inside the central 66dp circle |
| Background | Vector or single colour that fills 108x108dp |
| Monochrome | Separate single-colour shape |

The files are in `app/src/main/res/`: `mipmap-anydpi-v26/` for the adaptive icon and `mipmap-*dpi/` for Android 7 (the app supports API 24 and above). Update both when the design changes.

Check round, rounded and teardrop masks, themed icons on Android 13 and above, light and dark backgrounds, and legibility at 48px.

## Google Play graphics
| Graphic | Size | Format |
|---|---|---|
| Icon | 512x512 px, at most 1 MB | 32-bit PNG |
| Feature graphic | 1024x500 px | PNG without transparency, or JPEG |
| Phone screenshots | 2-8 images, 1080x1920 px recommended | PNG or JPEG |

Check the requirements again in Play Console when preparing phase 6.
