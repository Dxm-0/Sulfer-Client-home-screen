# Sulfer Client (Fabric 1.21.11)

Replaces the Minecraft title screen with the Sulfer Client home screen.

## Build

Requires JDK 21 and Gradle 9.2.1 or newer compatible with Fabric Loom.

Run:

```bash
gradle --no-daemon clean build
```

The production mod JAR is written to `build/libs/sulfer-client-1.0.0.jar`.
Install it in the `mods` folder alongside Fabric Loader and Fabric API for Minecraft 1.21.11.

## GitHub Actions

The workflow in `.github/workflows/build.yml` builds the mod on pushes, pull requests, and manual runs. Download the `sulfer-client-minecraft-1.21.11` artifact from the completed workflow run.

## Customise

- Background: replace `src/main/resources/assets/sulferclient/textures/gui/background.png` (keep it 1920x1080).
- Title screen layout / colours: `SulferTitleScreen.java`.
- Singleplayer, Multiplayer, Create World, Add Server and Direct Connect screens are restyled by the mixins in `dev.sulfer.client.mixin` (list of themed screens: `SulferTheme.isThemed`).
- The four circles at the bottom-right switch the accent colour.

