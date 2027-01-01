# Git and GitHub workflow

The project follows **Git Flow**. See [GIT_CONVENTIONS.md](GIT_CONVENTIONS.md) for how to write branch names, commits and pull requests.

## Branches
| Branch | Role | Created from | Merged into | Merge method |
|---|---|---|---|---|
| `main` | Stable version, default branch | - | - | - |
| `develop` | Collects finished tasks | `main` | `main`, through `release/*` | - |
| `feature/*` | Features | `develop` | `develop` | Squash |
| `fix/*` | Bug fixes | `develop` | `develop` | Squash |
| `docs/*`, `chore/*`, `ci/*` | Documentation, tooling, CI | `develop` | `develop` | Squash |
| `release/x.y.z` | Prepares a release | `develop` | `main` | Merge commit |
| `hotfix/x.y.z` | Urgent fix for a released version | `main` | `main` | Merge commit |
| `chore/sync-main-x.y.z` | Brings `main` back into `develop` | `main` | `develop` | Merge commit |

`main` and `develop` are protected. They only accept pull requests that pass CI.

## 1. Working on a task
1. Update `develop` and create a branch:
   ```
   git switch develop
   git pull --ff-only
   git switch -c feature/piece-snapping
   ```
2. Write code with tests, in small and clear commits.
3. Check locally: `./gradlew check assembleDebug`
4. Push the branch, open a pull request and **set the base to `develop`**. GitHub preselects `main` because it is the default branch.
   ```
   git push -u origin feature/piece-snapping
   gh pr create --base develop
   ```
5. Wait for CI and review the change. Push fixes to the same branch.
6. Squash merge, then delete the branch.

If GitHub reports that the branch is behind `develop`, merge `develop` into it and push again.

## 2. Releasing
1. Create `release/x.y.z` from `develop`.
2. Only raise the version number and fix bugs on this branch. Do not add features.
3. Open a pull request into `main`. Once CI passes and **the owner approves**, merge it with a merge commit.
4. Tag `vx.y.z` on `main`, so that CI builds the release.
5. Sync `main` back into `develop` (section 4).

Signing and Google Play steps are in [RELEASE.md](RELEASE.md).

## 3. Hotfixes
1. Create `hotfix/x.y.z` from `main`, fix the bug with a test, and raise the version number.
2. Open a pull request into `main`, then approve and merge it like a release.
3. Tag it, then sync `main` back into `develop`.

## 4. Syncing `main` back into `develop`
Do this after **every** merge into `main`. Otherwise the next release will be blocked, because its branch does not contain the latest commit of `main`.

1. Create `chore/sync-main-x.y.z` from `main`.
2. If `develop` has new commits, merge `develop` into this branch.
3. Open a pull request into `develop` and use a **merge commit**. Do not squash, because that drops the shared history of the two branches.

## Who may merge
| Target | Condition |
|---|---|
| `develop` | CI passes and the change has been reviewed |
| `main` | CI passes and the owner explicitly approves that pull request |

## Never
- Push or force push directly to `main` or `develop`.
- Merge while CI fails, or disable tests to make it pass.
- Mix unrelated changes in one pull request.
- Commit passwords, tokens or signing keys.
- Change repository settings (default branch, protection rules) without the owner's approval.
