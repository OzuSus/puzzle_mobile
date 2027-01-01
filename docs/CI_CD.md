# CI/CD

Workflow names, steps, messages and comments are written in English.

## CI: `.github/workflows/ci.yml`
Runs on pull requests into `develop` and `main`, and again after each merge.

| Job | Checks |
|---|---|
| `build` | ktlint, Android lint, unit tests, debug APK build |
| `branch-policy` | Pull requests into `main` may only come from `release/*` or `hotfix/*` |
| `device-tests` | Device tests on emulators with API 24 (lowest supported) and API 36 (target). Skipped when only Markdown files change |
| `changes` | Decides whether `device-tests` needs to run |

The debug APK and reports are kept under Artifacts of each run for 7 days.

## CD: `.github/workflows/release.yml`
Runs when a `v*` tag is pushed, for example `v1.0.0`. It verifies that the tag is on `main` and matches `versionName`, runs the checks, and builds a signed AAB. It fails if the signing key is missing.

Uploading the AAB to Google Play stays manual until phase 6.

### GitHub Secrets required before the first release
`KEYSTORE_BASE64`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, `KEY_PASSWORD`

## Branch protection for `main` and `develop`
- Changes go through a pull request, and the `build` and `branch-policy` jobs must pass. `device-tests` is not enforced by GitHub yet, but do not merge when it fails.
- Force pushes and branch deletion are blocked, including for the repository owner.
- No approval is required while the project has a single developer. Require at least 1 approval once others join.

On the GitHub free plan these rules only apply to public repositories. Private repositories need a paid plan.
