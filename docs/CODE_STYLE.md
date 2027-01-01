# Code style

## Language
- **Write everything in English**: names, comments, KDoc, log messages, test names, documentation and configuration comments. Contributors from any country must be able to read the project.
- The only exceptions are translations in `values-*` and tests that check a translated text.

## Kotlin
- Use Kotlin only, following the official conventions. CI runs `ktlint`. Fix formatting with `./gradlew ktlintFormat`.
- Use clear names instead of abbreviations: `pieceCount`, not `pc`.
- Comments explain **why**, not what the code already says. Delete commented-out code.
- Write KDoc for public functions whose behaviour is not obvious from the name.
- Prefer `val` and immutable `data class`. Avoid `!!`.
- Default to `internal` or `private`. Make something `public` only when another module needs it.
- Name constants instead of repeating unexplained numbers.

## Android and Compose
- Put visible text in `strings.xml`, never in code. See [I18N.md](I18N.md).
- Take colours, text sizes and spacing from `core:designsystem`. See [THEME.md](THEME.md).
- UI composables accept `modifier: Modifier = Modifier` and do not create their own ViewModel.
- Do not read files or decode images on the main thread.

## Dependencies
- Declare library versions only in `gradle/libs.versions.toml`.
- Explain in the pull request why a new library is needed, and check its licence and size.
