# Performance

The board may draw 300 pieces at the same time, so performance matters from the start. Record results in the table at the end. The targets are not confirmed on a device with 2-3 GB of RAM yet.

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
| 2 January 2027 | Phase 2, release build | Xiaomi 22120RN86G, Android 14, 4 GB RAM, 60 Hz | 24 | Created in 129 ms. 283 frames: 0% janky, 95th percentile 11 ms. Whole app 107 MB |
| 2 January 2027 | Phase 2, release build changed to 300 target pieces | Same | 294 | Created in 385 ms. 726 frames: 1% janky, 95th percentile 17 ms. Whole app 117 MB |

- Frames come from `gfxinfo` during 24 automated drags of half a second. The board was also touched by hand during the run with 294 pieces.
- Cold start took 0.6 to 0.9 seconds, and 1.2 to 2.3 seconds for the first start after an installation.
- Memory is the total PSS of the app, not only the picture and the pieces.
- A complete game played by hand on a debug build, which is slower: 4597 frames, 4% janky, 95th percentile 18 ms.
