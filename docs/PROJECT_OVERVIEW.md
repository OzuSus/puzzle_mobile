# Project overview

This document explains what the game is, who it is for, which features it needs and in which order they are built. When the scope changes, update this file before writing code.

## 1. Goals
- Build a **jigsaw puzzle** game for Android: a picture is cut into pieces, and the player puts it back together.
- Release it on **Google Play** and earn income from **ads** without spoiling the game.
- Let people play **without an internet connection** and **without an account**.

**Target players:** people aged 13 and over who want to relax on their phone. The game does not target children, because ad rules for them are much stricter.

**The project succeeds when:**
1. Players can complete a picture without errors or lost progress.
2. The app is publicly available on Google Play.
3. Players come back to play again, and ads generate income.

## 2. Reference site: Jigidi
- Home page: <https://www.jigidi.com/>
- Sample puzzle: [nices](https://www.jigidi.com/solve/6sj9kecz/nices/), 589 pieces (31x19), created by Ozu
- Official guide: [How to use Jigidi](https://www.jigidi.com/a/using-jigidi/)

Only the **way of playing** is used as a reference. Do not use Jigidi's name, logo, images or source code, and do not copy its interface. See [CONTENT_POLICY.md](CONTENT_POLICY.md).

### Existing features of the reference site
Recorded on 1 January 2027 from the Jigidi player and help pages.

| Jigidi feature | This project |
|---|---|
| Interlocking pieces scattered over the board | Yes |
| Zoom in, zoom out, full screen | Yes, with two-finger gestures |
| [Change the number of pieces](https://www.jigidi.com/a/change-number-of-pieces/) | Yes, chosen before playing |
| [Automatic saving](https://www.jigidi.com/a/saving-progress/) (needs an account and a connection) | Yes, saved on the device |
| Timer and pause | Yes |
| [Zen mode](https://www.jigidi.com/a/zen-mode/): play without a timer | Yes |
| [Change the background colour](https://www.jigidi.com/a/change-background-color/) | Yes |
| [Dots at the screen edge that point to off-screen pieces](https://www.jigidi.com/a/missing-pieces/) | Yes |
| Sound on and off | Yes |
| Categories, filter by piece count, search | Categories and filter. Search comes later |
| [Solved, in progress and bookmark marks](https://www.jigidi.com/a/symbols-displayed-on-puzzles/) | Yes |
| Daily puzzle | Yes, in the growth phase |
| Create a puzzle from a personal picture | Yes, the picture stays on the device |
| Paid plan without ads ([Plus](https://www.jigidi.com/plus.php)) | Optional, as a one-time purchase |
| Accounts, comments, following, leaderboards, public uploads | Not in the first version |

### Main differences
| | Jigidi | This project |
|---|---|---|
| Platform | Browser | Android app |
| Saving progress | Needs an account | No account needed |
| No connection | Progress may be lost | Playing and saving work normally |
| Piece count | Some puzzles exceed 500 pieces | 24-300, suited to phone screens |

## 3. Features
| Level | Meaning |
|---|---|
| **Mandatory** | Without it the game cannot be played or may not be released |
| **Required for 1.0** | Without it the app is not good enough for version 1.0 |
| **Recommended** | Clearly improves quality. May move back if time is short |
| **Optional** | Ideas for after the release, built only when players need them |

### Mandatory
| ID | Feature | Phase |
|---|---|---|
| B1 | Cut a picture into interlocking pieces, with rows and columns that fit its ratio | 2 |
| B2 | Shuffle pieces and drag them | 2 |
| B3 | Snap two matching pieces together when they are close | 2 |
| B4 | Move joined pieces as one group | 2 |
| B5 | Zoom and pan the board | 2 |
| B6 | Detect completion | 2 |
| B7 | Built-in pictures with a commercial licence | 3 |
| B8 | Autosave and continue, even after the app is closed | 3 |
| B9 | Privacy policy and Data safety form | 6 |
| B10 | Ad consent where it is required | 5 |
| B11 | Store listing and website that follow [SEO.md](SEO.md) | 6 |

### Required for 1.0
| ID | Feature | Phase |
|---|---|---|
| P1 | Choose between 24 and 300 pieces | 3 |
| P2 | Picture library by category, with in-progress and completed marks | 3 |
| P3 | View the full picture while playing | 3 |
| P4 | Timer, pause, and a mode without a timer | 3 |
| P5 | Sound and vibration, both can be turned off | 3 |
| P6 | Completion screen, play again or choose another picture | 3 |
| P7 | Light and dark themes | 1-3 |
| P8 | Rewarded ads, and full-screen ads after a completed puzzle | 5 |
| P9 | Crash reports | 5 |
| P10 | Many languages, listed in [I18N.md](I18N.md) | 1-6 |

### Recommended
| ID | Feature | Phase |
|---|---|---|
| N1 | Puzzles from the player's own photos, selected with the Photo Picker | 4 |
| N2 | Hints | 4 |
| N3 | Show only edge pieces | 4 |
| N4 | Point to off-screen pieces and gather them | 4 |
| N5 | Change the board background | 4 |
| N6 | Tray for pieces | 4 |
| N7 | Short introduction for the first game | 4 |
| N8 | Favourites and filter by piece count | 4 |

### Optional
| ID | Feature |
|---|---|
| C1 | Daily puzzle and play streaks |
| C2 | One-time purchase to remove ads |
| C3 | Downloadable picture packs |
| C4 | Piece rotation for extra difficulty |
| C5 | Achievements and personal statistics |
| C6 | Share a completed picture |
| C7 | More than 300 pieces, tablet optimisation |
| C8 | Progress backup, leaderboards |
| C9 | iOS version |

### Not in the first version
Accounts, comments, messaging and public picture uploads. These need a server, running costs and content moderation.

## 4. Phases
[ROADMAP.md](ROADMAP.md) shows which phase is in progress.

| # | Phase | Features | Expected result |
|---|---|---|---|
| 1 | Foundation | Git, CI/CD, API 36, modules, theme, icon, languages | The app opens and CI passes |
| 2 | Game core | B1-B6 | A 24-piece picture can be completed |
| 3 | MVP | B7, B8, P1-P7 | A game continues after leaving the app |
| 4 | Polish | N1-N8 | 300 pieces drag smoothly on a low-end device |
| 5 | Ads | B10, P8, P9 | Test ads work and never interrupt a game |
| 6 | Closed test | B9, B11, P10, signing key | At least 12 testers for 14 days in a row |
| 7 | Release | Real ads | The app is public on Google Play |
| 8 | Growth | Chosen from C1-C9 based on feedback | Players come back regularly |

The 12-tester rule applies to personal Google Play accounts created after 13 November 2023. Start looking for testers in phase 3.

## 5. Process
**From idea to player:**
1. Pick a feature by its ID from section 3, within the current phase.
2. Split it into small tasks, each with one branch and one pull request into `develop`.
3. Write code with tests, and merge once CI passes.
4. Play on a real phone and record bugs and feedback.
5. At the end of a phase, create `release/*`. The owner approves the pull request into `main`.

**A phase is complete when** it reaches the result in section 4, tests pass, it has been played on a real device, and the documentation is up to date.

| Topic | See |
|---|---|
| Branches, pull requests, releases | [GIT_WORKFLOW.md](GIT_WORKFLOW.md) |
| Writing commits and pull requests | [GIT_CONVENTIONS.md](GIT_CONVENTIONS.md) |
| Modules and folders | [ARCHITECTURE.md](ARCHITECTURE.md) |
| Testing | [TESTING.md](TESTING.md) |
| Publishing on Google Play | [RELEASE.md](RELEASE.md) |

## 6. Monetisation
| Type | Placement | Level |
|---|---|---|
| Rewarded ads | The player chooses to watch one for a hint | Required for 1.0 |
| Full-screen ads | After completing a puzzle, but not every time | Required for 1.0 |
| Banners | Menus only, never on the board | Recommended |
| Purchase to remove ads | Settings | Optional |

## 7. Main risks
| Risk | Mitigation |
|---|---|
| Many pieces make low-end devices slow or run out of memory | Measure on real devices from phase 2, scale pictures down before cutting |
| Pieces are too small on a phone | Limit to 300 pieces and support zooming |
| Picture copyright violations | Record the source and licence of every picture |
| Fewer than 12 testers | Invite 15-20 people early |
| Ads drive players away | Never interrupt a game, and track how many players return |
