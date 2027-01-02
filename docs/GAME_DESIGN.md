# Game rules

This document describes how the game works. Code in `core:engine` must follow it, and every rule needs a unit test. The numbers are starting values. Tune them after playing on real devices, then update them here.

## A game
1. Choose a picture and a number of pieces.
2. The picture is cut, and the pieces are scattered randomly over the board.
3. Drag pieces close to each other. They join when they are in the right place.
4. The game is complete when all pieces form one group.

There is no losing, no time limit and no move limit.

## Piece grid
- Rows and columns follow the picture ratio so that pieces are nearly square, with at least 2x2. `PuzzleGrid` already implements this.
- The real number of pieces may differ slightly from the chosen level. Always show the **real number**.

| Level | Target pieces |
|---|---|
| Very easy | 24 |
| Easy | 48 |
| Medium | 96 |
| Hard | 150 |
| Very hard | 216 |
| Expert | 300 |

## Piece shape
- Every shared edge has one joint: a tab on one side and a matching socket on the other. Both cut lines are identical.
- Edges on the border of the picture are flat.
- The direction, position and size of each joint vary slightly with the **seed**. The same picture, grid and seed always give the same result.
- The **piece side** in this document is the shorter side of a piece without its tabs.
- A joint is about 20-25% of the piece side high and never touches the joint of a neighbouring edge.

## Coordinates
- Piece positions are stored in **board coordinates**, not screen pixels. Zooming and panning never change them.
- One board unit is 1/1000 of the long side of the finished picture, so positions do not depend on the image resolution or the device.
- The board is larger than the finished picture, to leave room for scattered pieces. Its area is at least 2.5 times the picture, with at least 10% more width and height.
- The board takes the shape of the screen when the game starts and keeps it until the end, also when the screen is rotated.

## Shuffling
- Pieces are spread over the board using the seed, and none lies outside it.
- No two neighbouring pieces start within snapping distance.
- Pieces do **not rotate**. Rotation is feature C4, for later.

## Dragging
- A touch selects the topmost piece whose shape contains that point. If there is none, it selects the nearest piece whose touch area of at least 48x48dp contains the point.
- The dragged piece is drawn on top. A joined group moves as one.
- A piece released outside the board returns to just inside its edge.

## Snapping and grouping
- Snapping is checked only **on release**, and only between pieces that are **neighbours in the original picture**.
- Pieces snap when the distance from the correct position is less than or equal to the limit. The limit is the smaller of 25% of the piece side and 24dp on screen.
- The released group moves to the group that stands still. The limit and direction do not depend on piece order.
- One release can join several groups, starting with the nearest one. After joining, check again until no more groups can be joined.
- After a release, a group is drawn below all smaller groups, so that it cannot hide loose pieces.
- Joined pieces cannot be separated.
- Groups can be built anywhere on the board, not only at a fixed position.

## Completion
- When one group contains all pieces, report completion exactly once.
- Progress = `(pieces - groups) / (pieces - 1)`. It is 0% at the start and 100% at the end.

## Timer
- It starts with the first drag. It stops when the game is paused, when the player leaves, or when the app goes to the background.
- In the mode without a timer, time is neither shown nor saved.

## Hints
- A hint highlights two neighbouring pieces that are not joined yet. It does not join them for the player.
- The largest group has priority. Viewing the full picture is always free.

## Saved games
- Save after every release and when the app goes to the background.
- Content: data version, picture ID, grid, seed, position and members of each group, and time. Do **not** save piece shapes, because the seed recreates them.
- Write to a temporary file and then replace the old one, so that a sudden stop does not damage the data.
- If the data is damaged, tell the player and offer to start again. Never crash.
- A change to the cutting algorithm must raise the data version and still open old games.
