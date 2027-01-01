# FireballHitbox (1.0.0)

Ported from **Minecraft 1.8.9 Forge** to **OneClient 1.8.9 (Ornithe + Feather mappings + OneConfig)**.

## Option A — Build locally with Gradle
1. Copy the `gradle/` folder, `gradlew`, and `gradlew.bat` from your working `FireballFightUtilsOrnithe` (or `OrnitheMC/ornithe-mod-template`) project into this folder.
2. Confirm `feather_build`, `osl_version`, and `oneconfig_version` in `gradle.properties` match your template.
3. Run `./gradlew build` (or `gradlew.bat build` on Windows).
4. Copy `build/libs/fireballhitbox-1.0.0.jar` into your OneClient 1.8.9 `mods/` folder.

## Option B — Build automatically on GitHub (No local Java needed)
This ZIP includes `.github/workflows/build.yml`. Push this folder to a GitHub repo, open the **Actions** tab, and download the compiled `fireballhitbox-1.8.9-oneclient` `.jar` artifact.

## In-Game Commands
- `/fireballhitbox`
- `/fbhitbox`
- `/fbh`
