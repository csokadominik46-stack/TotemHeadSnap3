# TotemHeadSnap

A client-side Fabric mod for Minecraft Java 26.2.

## What it does

- Detects your own Totem of Undying activation.
- Counts your totem pops.
- Snaps your camera to straight up (pitch -90 degrees) when the configured count is reached.
- Resets the counter after each snap.
- Defaults to snapping after every pop.

## In-game command

- `/totem` shows the current setting.
- `/totem 1` snaps after every pop.
- `/totem 3` snaps after every third pop.
- `/totem 10` snaps after every tenth pop.

The counter resets when you change the setting and when a snap happens. The setting returns to its default after restarting the game.

## Build on GitHub

1. Create a new empty GitHub repository.
2. Upload the contents of this folder to the repository root (the `.github` folder must be included).
3. Commit/push the files to the `main` branch.
4. Open the repository's **Actions** tab and select **Build TotemHeadSnap**.
5. Wait for the workflow to finish successfully.
6. Open the completed workflow run, scroll to **Artifacts**, and download `TotemHeadSnap-Minecraft-26.2`.
7. Extract the downloaded artifact ZIP. Put the mod `.jar` in your Minecraft instance's `mods` folder.

Install Fabric Loader for Minecraft 26.2 and the matching Fabric API in the same `mods` folder. This mod is client-only.

## Build locally (optional)

Install JDK 25, then run `gradle build`. The jar is created in `build/libs/`.

## Compatibility note

This project targets Fabric Loader 0.19.3, Fabric API 0.161.0+26.2, Fabric Loom 1.17-SNAPSHOT, and Gradle 9.5.1. The Minecraft 26.2 networking method and packet names are version-specific; if Mojang/Fabric changes them, the GitHub Actions build will show the compile error to fix.
