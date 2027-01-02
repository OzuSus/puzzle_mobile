# Testing

## Test types
| Type | Location | Used for | Command | CI |
|---|---|---|---|---|
| Unit | `src/test` | Game rules, ViewModels, data | `./gradlew test` | Yes |
| Device | `src/androidTest` | UI, gestures, saved data | `./gradlew connectedDebugAndroidTest` | Yes, on API 24 and 36 |
| Lint, ktlint | - | Android problems, formatting | `./gradlew check` | Yes |
| Manual | Real device | Feel of dragging, smoothness | Checklist below | - |

Most tests should be unit tests in `core:engine`, because they are fast and need no device. Use device tests only for things that require Android.

## Rules
- New logic needs unit tests, including boundary values and invalid data.
- A bug fix needs a test that reproduces the bug: it fails before the fix and passes after it.
- Tests must not depend on the network, the system clock or execution order. Shuffling takes a seed, and time is passed in from outside.
- Do not disable, delete or loosen tests just to make CI pass.
- A test that passes only sometimes is a bug. Fix the cause instead of running it again.
- There is no coverage percentage target. Every rule in [GAME_DESIGN.md](GAME_DESIGN.md) must have a test.

## Writing tests
The test name describes the result. The body has three parts: prepare, act, check.

```kotlin
@Test
fun `landscape image gets more columns than rows`() {
    val grid = PuzzleGrid.forImage(imageWidth = 1200, imageHeight = 800, targetPieces = 24)

    assertEquals(PuzzleGrid(rows = 4, columns = 6), grid)
}
```

- Device tests use names such as `appOpensOnHomeScreen`, because Android below API 30 does not support names with spaces.
- Find UI elements by text from resources or by `contentDescription`. Do not hard-code text in one language, except in tests that check a translation.
- Prefer hand-written fakes to a mocking library.

## Required cases by feature
Feature IDs are defined in [PROJECT_OVERVIEW.md](PROJECT_OVERVIEW.md).

| ID | Required cases |
|---|---|
| B1 Cutting | The number of pieces is correct. Tab and socket of neighbouring pieces match. Border pieces have flat edges. The same seed gives the same result |
| B2 Shuffling, dragging | No piece lies outside the allowed area. The topmost piece is selected. Releasing outside the screen does not lose a piece |
| B3 Snapping | Just inside, exactly at and just outside the limit. Pieces that are not neighbours never snap |
| B4 Grouping | Two groups join. One release joins several groups. Dragging a group keeps its layout |
| B5 Zooming | Minimum and maximum limits. The point between the fingers does not drift. The snapping limit is correct at every zoom level |
| B6 Completion | Reported once, when all pieces are in one group |
| B8 Autosave | Saving and reopening gives an identical game. A damaged or missing file does not crash the app. Data from older versions can be read |
| P8 Ads | The game works when no ad loads. The reward is given only after the ad is finished |
| P10 Languages | Every supported language is complete and offered by the system. The app is in English on devices in other languages. A chosen language survives every launch |

## Devices
| Group | Configuration | When |
|---|---|---|
| Lowest Android version | API 24 | Every release |
| Latest Android version | API 36 | Every release |
| Low-end device | Real device with 2-3 GB of RAM | At the end of every phase from phase 2 |
| Everyday device | The owner's phone | Every new feature |
| Tablet | 600dp and wider | Before the closed test |

CI runs the device tests on API 24 and API 36 emulators for every pull request that changes code. On 2 January 2027 a 24-piece puzzle was completed by hand on a real Xiaomi 22120RN86G (Android 14, 4 GB RAM), the everyday device of the owner. The dark theme, 200% font size, German, Arabic and landscape were checked by eye on the same phone. The app has not been tested on a low-end device with 2-3 GB of RAM yet.

## Manual checklist before a release
**Installation and lifecycle**
- [ ] Fresh install, and update from the previous version with progress intact
- [ ] Rotate the screen, switch apps, and close and reopen the app during a game
- [ ] Receive a call or lock the screen while dragging a piece

**Gameplay**
- [ ] Complete a picture with the smallest and the largest number of pieces
- [ ] Dragging and zooming are smooth on a low-end device
- [ ] Touching with several fingers at once does not lose pieces

**Interface**
- [ ] Light and dark themes, font size at 200%
- [ ] Languages with long text, right-to-left languages, small and landscape screens

**Network and ads**
- [ ] Without a connection, playing and saving work normally
- [ ] No ads appear during a game

## Reporting bugs
Open a GitHub issue in English with the steps to reproduce, expected result, actual result, device and Android version, app version, and a screenshot or video.

| Severity | Example | Action |
|---|---|---|
| Critical | Crash, lost progress | Fix immediately, blocks the release |
| High | Pieces do not join, heavy stutter | Fix before the release |
| Medium | Layout problem, wrong translation | Plan it in the current phase |
| Low | A few pixels out of place | Fix when convenient |
