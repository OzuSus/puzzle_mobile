# Release

## Versions
- `versionName`: `MAJOR.MINOR.PATCH`
- `versionCode`: increase by at least 1 for every upload to Google Play, and never reuse a value.

## Steps
1. Create `release/x.y.z` from `develop` and increase `versionName` and `versionCode`.
2. Complete the checklist in [TESTING.md](TESTING.md).
3. Open a pull request into `main`. After the owner approves, merge it with a merge commit.
4. Tag `vx.y.z` on `main`. CI builds the AAB.
5. Upload the AAB to Google Play and roll it out in stages.
6. Sync `main` back into `develop` as described in [GIT_WORKFLOW.md](GIT_WORKFLOW.md).

## Signing key
- Never commit it. Keep at least two copies in safe places.
- Enable Play App Signing, so that a lost upload key can be reset.

## Google Play requirements
- New apps must target API 36 (since 31 August 2026). Check again every year.
- Personal accounts created after 13 November 2023 need a closed test with at least 12 testers for 14 days in a row.
- The store listing and website must pass the checklists in [SEO.md](SEO.md).
- The `applicationId` is `ozu.puzzle` and **cannot change after release**. Confirm it before phase 6.
