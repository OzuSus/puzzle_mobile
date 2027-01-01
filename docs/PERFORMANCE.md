# Performance

The board may draw 300 pieces at the same time, so performance matters from the start. The limits below are **targets that have not been measured yet**. Record results in the table at the end.

## Targets
| Metric | Target | Measured on |
|---|---|---|
| Frame time while dragging and zooming | Below 16.7 ms (60 frames per second) for at least 95% of frames | Low-end device, 300 pieces |
| Cold start | Below 2 seconds | Low-end device |
| Creating a 300-piece game | Below 2 seconds, with a progress indicator | Low-end device |
| Memory for the picture and pieces | Below 100 MB | 300 pieces |
| Download size | Below 30 MB | Google Play |

A **low-end device** is a real phone with 2-3 GB of RAM. Always measure a release build, because debug builds are much slower.

## Rules
**Pictures**
- Decode at the size that is needed, with a long side of at most 2048px. A 2048x2048 picture already takes about 16 MB of memory.
- Read, decode and cut pictures outside the main thread.
- Library thumbnails use separate files, not the full picture.

**Drawing**
- Cut piece shapes once, not for every frame.
- Do not create objects inside drawing functions.
- Draw only the pieces that are on screen.
- While dragging, only the dragged group changes. Draw everything else from a cached layer.
- Prepare piece shadows in advance instead of computing them during a drag.

**Compose**
- Read values that change constantly in the drawing phase, so that the whole screen does not recompose.
- The board is one drawing surface. Do not create a composable for each piece.

**Game rules**
- On release, check only the neighbours of the released group, not every pair of pieces.

## How to measure
| Tool | Purpose |
|---|---|
| `adb shell dumpsys gfxinfo ozu.puzzle` | Count slow frames |
| Android Studio Profiler | Memory, CPU |
| Macrobenchmark | Automated start-up and dragging. Add it once the board exists |
| Play Console > Android vitals | Crashes and freezes of real users |

Pull requests that change drawing or picture handling must include measurements from before and after.

## Results
| Date | Version | Device | Pieces | Result |
|---|---|---|---|---|
| - | - | - | - | Not measured yet |
