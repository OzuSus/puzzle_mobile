# User interface

Colours, type and spacing are in [THEME.md](THEME.md). Icons are in [ICONS.md](ICONS.md).

## Principles
1. **The board comes first.** The picture and pieces stand out, and buttons only support them.
2. **One-handed use.** Main buttons are in the lower half of the screen.
3. **Relaxing.** Little text, few notifications, no pressure.
4. **Never lose the player's work.** Ask before any action that deletes progress.

## Screens
| Screen | Content | Module | Phase |
|---|---|---|---|
| Home | Game in progress, play button, link to the library | `feature:home` | 1, completed in 3 |
| Library | Picture grid by category, in-progress and completed marks | `feature:gallery` | 3 |
| Difficulty | Picture preview, number of pieces | `feature:gallery` | 3 |
| Board | Pieces, toolbar | `feature:game` | 2 |
| Completed | Full picture, time, next game | `feature:game` | 3 |
| Settings | Sound, vibration, background, timer, language, privacy | `feature:settings` | 3 |

```
Home -+- Continue ----------------------> Board --> Completed
      +- Library --> Difficulty --------> Board        |
      |     ^                                          |
      |     +------------- Another picture <-----------+
      +- Settings
```

## Board
```
+--------------------------+
| Back    50%     Pause  : |  Top bar: leave, progress, pause, menu
|                          |
|      Puzzle area         |  Takes all remaining space
|                          |
+--------------------------+
|   Preview  Hint  Edges   |  Tools, within reach of the thumb
+--------------------------+
```

Progress is the percentage defined in [GAME_DESIGN.md](GAME_DESIGN.md#completion), always rounded down. Pause, the menu and the tools appear with their features in phases 3 and 4.

| Gesture | Result |
|---|---|
| Drag a piece | Move the piece or its group and bring it to the front |
| Drag an empty area | Pan the board |
| Pinch with two fingers | Zoom around the point between the fingers. A piece that is being dragged is put down first |
| Double-tap an empty area | Fit the whole board on screen |
| Back button | Save and leave without asking |

- Zoom goes from the whole board to a piece side of 160dp. The board always covers the screen or is centred on it.
- A tool below the board shows the whole board again, for players who do not know the double tap. It is disabled while the whole board is visible, because it would do nothing.
- When the last piece is in place, the board shows the whole picture, and a short message replaces the tools. The separate completion screen comes in phase 3. Until then, **Play** on the home screen starts the next game.
- Never place ads on the board.
- Fingers cover small pieces, so the touch area of a piece is at least 48dp even when the piece is drawn smaller.

## Required states
Every screen that shows data must handle **loading**, **empty**, **error** (with a retry button) and **content**.

## Screen sizes
- Design for a width of 360dp and above, and also check 320dp.
- Picture grids use `GridCells.Adaptive`, not a fixed number of columns.
- The board works in portrait and landscape. A game that started in portrait keeps its tall board, so its pieces look small in landscape until the player zooms in. The app targets API 36, so the system may ignore orientation locks on large screens.
- Content draws edge to edge. Use `WindowInsets` so that system bars do not cover buttons.

## Motion
| Type | Duration |
|---|---|
| Button press, piece snapping | 100-150 ms |
| Screen change | 200-300 ms |
| Completion celebration | At most 2 seconds, can be skipped |

Remove decorative motion when the user turns off animations in the system settings.

## Accessibility
- Touch areas are at least **48x48dp**.
- Contrast is at least **4.5:1** for text and **3:1** for icons and important borders.
- Never use colour alone to show a state. Add an icon or text.
- Puzzle pictures need a descriptive name that also serves as their `contentDescription`. See [SEO.md](SEO.md).
- Icons that can be pressed need a `contentDescription`. Decorative icons use `null`.
- The layout still works with the system font size at 200%.

## Text and languages
- Keep sentences short and friendly. Buttons start with a verb: "Continue playing", not "OK".
- The app supports many languages. Naming, translation and space for longer text are covered in [I18N.md](I18N.md).

## Checklist for pull requests that change the UI
- [ ] Light and dark themes
- [ ] English, a language with long text and a right-to-left language
- [ ] Font size at 200%
- [ ] 360dp screen and landscape
- [ ] `@Preview` for the main states
- [ ] Before and after screenshots in the pull request
