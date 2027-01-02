# Architecture

## Principle
The app is split into Gradle modules, so the compiler enforces the boundaries instead of convention alone.

```
app/                  Entry point, navigation, wires the modules together
core/
  engine/             Puzzle rules in plain Kotlin, no Android
  designsystem/       Colours, type, theme, shared UI components
feature/
  game/               Board: drawing, dragging, zooming
  home/               Home screen
build-logic/          Gradle configuration shared by all modules
```

Dependency direction: `app` -> `feature:*` -> `core:*`

- A `feature` must **not** depend on another `feature`. `app` handles navigation between screens through callbacks.
- `core` must **not** depend on `feature` or `app`.
- `core:engine` depends on no other module and does not use Android, so its tests run fast.
- Use `implementation` by default, and `api` only with a clear reason.

## Planned modules
Create a module only when it has real code. Avoid empty modules.

| Module | Responsibility | Phase |
|---|---|---|
| `core:data` | Pictures, progress, settings | 3 |
| `feature:gallery`, `feature:settings` | Picture selection, settings | 3 |
| `core:ads` | AdMob, ad consent | 5 |
| `core:analytics` | Statistics, crash reports | 5 |

## Adding a module
1. Create the folder, for example `feature/game/`, with a `build.gradle.kts`:
   ```kotlin
   plugins { id("ozu.android.feature") }
   android { namespace = "ozu.puzzle.feature.game" }
   ```
2. Add `include(":feature:game")` to `settings.gradle.kts`.
3. The package must match the namespace. Prefix resources with the module name: `game_title`.

Available plugins: `ozu.android.application`, `ozu.android.library.compose`, `ozu.android.feature`, `ozu.jvm.library`.

## Inside a feature
```
feature/game/src/main/kotlin/ozu/puzzle/feature/game/
  GameScreen.kt       UI, receives state and emits events
  GameViewModel.kt    Holds state, calls core
  GameUiState.kt      Data for the UI
  BoardController.kt  Zoom level and dragged piece, which change with every frame
  BoardGestures.kt    Turns touches into drags, panning and zooming
  PuzzleBoard.kt      Draws the board, one surface for all pieces
  PieceImages.kt      Cuts the picture into images once per game
```
Data flows down as state, events flow up as callbacks.
