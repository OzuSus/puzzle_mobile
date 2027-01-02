# Environment setup

## Requirements
| Tool | Version |
|---|---|
| Android Studio | Narwhal 3 Feature Drop or later |
| JDK | 17 or 21 for Gradle. Gradle 8.13 does not run on JDK 25, which recent Android Studio versions include |
| Android SDK | Platform 36. Gradle downloads it once the licences are accepted |
| Git | 2.46 or later recommended |
| GitHub CLI (`gh`) | Recent version, for opening pull requests |

Gradle does not need to be installed. `gradlew` downloads the right version.

## First run
1. Get the code and switch to `develop`:
   ```
   git clone https://github.com/OzuSus/puzzle_mobile.git
   cd puzzle_mobile
   git switch develop
   ```
2. Open the folder in Android Studio and wait for the Gradle sync. It creates `local.properties`, which is not committed.
3. Check that everything works:
   ```
   ./gradlew check assembleDebug
   ```
4. Select a phone or emulator and press **Run**.

In PowerShell, use `.\gradlew` instead of `./gradlew`.

## Choosing the JDK
**Android Studio:** open **Settings > Build, Execution, Deployment > Build Tools > Gradle** and set **Gradle JDK** to version 17 or 21. Android Studio can download one from the same menu.

**Command line:** Gradle uses `JAVA_HOME`. Point it to a JDK 17 or 21 for the current PowerShell window:
```
$env:JAVA_HOME = "<path to JDK 17 or 21>"
.\gradlew --version
```
JDKs downloaded by Android Studio are in `C:\Users\<name>\.jdks`. CI uses JDK 17.

## Using a separate GitHub account for this project
If the computer uses another account for other work, set this one at `--local` level only:
```
git config --local user.name "<name>"
git config --local user.email "<email added to GitHub>"
git config --local credential.https://github.com.username <account>
```
Do not change `--global` for this project. Check the account before pushing: `gh api user --jq .login`

## Running on a physical phone
1. Open **Settings > About phone** and tap **Build number** 7 times.
2. In **Developer options**, turn on **USB debugging**.
3. Connect the cable, accept the prompt on the phone, and select the phone in Android Studio.

## Common commands
| Command | Purpose |
|---|---|
| `./gradlew check` | ktlint, lint, unit tests |
| `./gradlew ktlintFormat` | Fix formatting |
| `./gradlew :core:engine:test` | Game rule tests only |
| `./gradlew installDebug` | Install the debug build |
| `./gradlew connectedDebugAndroidTest` | Tests on the connected device |

## Common errors
| Error | Solution |
|---|---|
| Android Studio does not support this AGP version | Update Android Studio |
| `SDK location not found` | Open the project in Android Studio once, or set `ANDROID_HOME` |
| SDK licences not accepted | Android Studio > SDK Manager, install Platform 36 |
| Gradle fails and only prints a version such as `25.0.4.1` | Gradle is running on an unsupported JDK, see "Choosing the JDK" |
| ktlint errors | `./gradlew ktlintFormat` |
| Push is denied | The wrong GitHub account is active, see above |
