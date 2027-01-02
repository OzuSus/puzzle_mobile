# Theme

The code is in `core/designsystem`. Every screen is wrapped in `PuzzleTheme` and reads values from `MaterialTheme`. **Never write colour codes or text sizes directly in a `feature` module.**

## Status
Colours, type, spacing and shapes are implemented. Board backgrounds that the player can choose come with feature N5 (phase 4).

| File | Content |
|---|---|
| `PuzzleColors.kt` | Light and dark colours |
| `PuzzleTypography.kt` | Type, `withTabularNumbers()` for the timer |
| `PuzzleShapes.kt` | Corner radii |
| `PuzzleSpacing.kt` | Spacing |
| `PuzzleBoardColors.kt` | Board background, shadow and edge lines of the pieces |

## Look
A warm paper background, blue as the accent and orange for rewards. The background stays neutral so that it does not compete with the picture.

## Colours
| Role | Light | Dark | Used for |
|---|---|---|---|
| `primary` | `#1F5FA8` | `#A6C8FF` | Main buttons, accents |
| `onPrimary` | `#FFFFFF` | `#00315F` | Text on `primary` |
| `primaryContainer` | `#D5E3FF` | `#00477F` | Card of the game in progress |
| `onPrimaryContainer` | `#001C3A` | `#D5E3FF` | Text on it |
| `secondary` | `#54606F` | `#BCC7DB` | Secondary buttons |
| `onSecondary` | `#FFFFFF` | `#263141` | Text on `secondary` |
| `secondaryContainer` | `#D8E3F8` | `#3C4858` | Selected item |
| `onSecondaryContainer` | `#101C2B` | `#D8E3F8` | Text on it |
| `tertiary` | `#8A5100` | `#FFB870` | Hints, rewards |
| `onTertiary` | `#FFFFFF` | `#4A2800` | Text on `tertiary` |
| `tertiaryContainer` | `#FFDCBE` | `#693C00` | Reward card |
| `onTertiaryContainer` | `#2C1600` | `#FFDCBE` | Text on it |
| `background` | `#F7F4EC` | `#15171A` | Screen background |
| `onBackground` | `#1D1B16` | `#E6E2D9` | Main text |
| `surface` | `#FFFBF3` | `#1D2024` | Cards, dialogs |
| `onSurface` | `#1D1B16` | `#E6E2D9` | Text on `surface` |
| `surfaceVariant` | `#E8E3D8` | `#45464A` | Secondary background, empty slots |
| `onSurfaceVariant` | `#4A473F` | `#CCC6BA` | Secondary text |
| `outline` | `#7B776E` | `#8F918F` | Borders. Not for text |
| `error` | `#BA1A1A` | `#FFB4AB` | Errors, deletion |
| `onError` | `#FFFFFF` | `#690005` | Text on `error` |

The code also sets the remaining Material 3 roles (`surfaceContainer*`, `inverse*`, `errorContainer` and others) in matching tones.

`PuzzleColorsTest` checks that text reaches a contrast of 4.5:1 and that no main colour is left at the Material 3 default.

Colours do not follow the wallpaper (Material You), so that the app keeps one identity.

### Board backgrounds
The player chooses one. It does not depend on the light or dark theme, because dark pictures need a light background and the other way round.

| Name | Colour |
|---|---|
| Paper (default) | `#E9E3D3` |
| White | `#FAFAFA` |
| Grey | `#8C8F94` |
| Moss | `#3F5147` |
| Charcoal | `#24262A` |

Only Paper is implemented. The others come with feature N5.

### Pieces
| Part | Colour | Opacity |
|---|---|---|
| Shadow | `#000000` | 40% |
| Edge line towards the light (top left) | `#FFFFFF` | 50% |
| Edge line away from the light | `#000000` | 45% |

## Type
Use the system font. It covers the scripts of all supported languages and adds nothing to the app size.

| Style | Size / line (sp) | Weight | Used for |
|---|---|---|---|
| `displaySmall` | 36 / 44 | 400 | Game name |
| `headlineSmall` | 24 / 32 | 600 | Screen titles |
| `titleMedium` | 16 / 24 | 600 | Picture names, card titles |
| `bodyLarge` | 16 / 24 | 400 | Content |
| `bodyMedium` | 14 / 20 | 400 | Secondary content |
| `labelLarge` | 14 / 20 | 600 | Buttons |

The timer uses digits of equal width (`tnum`) so that it does not jump.

## Spacing
Multiples of 4dp, from `PuzzleSpacing`:

| `xxs` | `xs` | `sm` | `md` | `lg` | `xl` | `xxl` |
|---|---|---|---|---|---|---|
| 4 | 8 | 12 | 16 | 24 | 32 | 48 |

Screen margins are 16dp, and the space between sections is 24dp.

## Corners and elevation
| Component | Corner | Elevation |
|---|---|---|
| Button | Fully round | 0 |
| Picture card | 16dp | 1dp |
| Dialog | 24dp | 6dp |
| Puzzle piece | Piece shape | Light shadow, stronger while dragging |

## Adding or changing a value
1. Change this document and `core/designsystem` in the same pull request.
2. Run `./gradlew :core:designsystem:test` to check the contrast.
3. Attach before and after screenshots.
