# Instructions for AI assistants

Read before changing code: [docs/PROJECT_OVERVIEW.md](docs/PROJECT_OVERVIEW.md), [docs/GIT_WORKFLOW.md](docs/GIT_WORKFLOW.md), [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md), [docs/CODE_STYLE.md](docs/CODE_STYLE.md), [docs/TESTING.md](docs/TESTING.md).

- **Everything in the repository is written in English**: code, comments, documentation, tests, branches, commits and pull requests. Only translations in `values-*` use other languages.
- Never commit or push directly to `main` or `develop`. One branch and one pull request into `develop` per task.
- Merge a pull request into `main` only with the owner's explicit approval. Do not change repository settings on your own.
- Use only the **OzuSus** GitHub account for this repository. Keep git settings at `--local` level, never change `--global`.
- Write detailed pull request descriptions, and do **not** add AI lines such as `Co-Authored-By` or `Generated with`. Follow [docs/GIT_CONVENTIONS.md](docs/GIT_CONVENTIONS.md).
- Build UI according to [docs/UI.md](docs/UI.md), [docs/THEME.md](docs/THEME.md) and [docs/ICONS.md](docs/ICONS.md). Do not hard-code colours or text sizes. New text needs every language listed in [docs/I18N.md](docs/I18N.md).
- Follow [docs/GAME_DESIGN.md](docs/GAME_DESIGN.md) for game rules and [docs/PERFORMANCE.md](docs/PERFORMANCE.md) for performance. Credit every image and sound in [docs/ASSETS.md](docs/ASSETS.md).
- SEO is mandatory. Follow [docs/SEO.md](docs/SEO.md) for picture names, the store listing and the website.
- New logic needs tests. Run `./gradlew check assembleDebug` before opening a pull request.
- `feature` modules must not depend on each other. `core:engine` must not import Android.
- Never commit signing keys, passwords or tokens.
- When a rule changes, update the matching document in the same pull request.
