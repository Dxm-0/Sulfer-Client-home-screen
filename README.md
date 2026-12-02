# Sulfer Client (Fabric 1.21.1)

Replaces the Minecraft title screen with the Sulfer Client home screen.

## Build
Requires JDK 21.
1. Add the Gradle wrapper (one time): `gradle wrapper --gradle-version 8.8`
   (or copy `gradlew`, `gradlew.bat` and the `gradle/` folder from the Fabric example mod).
2. `./gradlew build`
3. Grab `build/libs/sulfer-client-1.0.0.jar` and put it in your `mods` folder with Fabric API.

## Customise
- Background: replace `src/main/resources/assets/sulferclient/textures/gui/background.png` (keep it 1920x1080).
- Title screen layout / colours: `SulferTitleScreen.java`.
- Singleplayer, Multiplayer, Create World, Add Server and Direct Connect screens are restyled by the mixins in `dev.sulfer.client.mixin` (list of themed screens: `SulferTheme.isThemed`).
- The four circles at the bottom-right switch the accent colour.
