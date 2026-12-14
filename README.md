# Immersive Aircraft Camera Follow

Fabric client-side addon for Minecraft 1.21.11.

## Features
- Toggle camera yaw-follow for entities registered in the `immersive_aircraft` namespace.
- Toggle camera yaw-follow for vanilla boats and rafts.
- Separate Mod Menu settings for aircraft and boats.
- Does not add a server-side component.

## Important implementation notes
This is an initial source project, not a verified release build. The GitHub branch URL supplied for Immersive Aircraft could not be inspected in this environment, and the project has not been compiled against the exact 1.21.11 dependency set here.

The implementation uses the entity registry namespace `immersive_aircraft` as the aircraft discriminator. If a fork or a future Immersive Aircraft build registers its vehicle entities under another namespace, update `isAircraft` in `CameraMixin`.

The camera hook runs at the tail of `Camera.setup` and replaces camera yaw with the ridden vehicle's interpolated yaw while preserving player pitch. This is a deliberately small first pass. It does not copy an internal Quadrocopter camera algorithm, and should be tested for mouse-look behavior, first/third person, passenger seats, and aircraft pitch/roll before calling it feature-complete.

## Build
Requirements:
- JDK 21
- Gradle 8.14+ (or a compatible Gradle installation)
- Internet access for Gradle dependency resolution

Run from the project root:
```bash
gradle build
```
The output jar will be in `build/libs/`.

If you want a wrapper in the repository:
```bash
gradle wrapper
```
Then commit `gradlew`, `gradlew.bat`, and `gradle/wrapper/`.

## Runtime dependencies
- Fabric Loader for Minecraft 1.21.11
- Fabric API for Minecraft 1.21.11
- Mod Menu 17.x
- Cloth Config 21.11.x
- Immersive Aircraft 1.5.2+1.21.11 for the aircraft feature

The boat feature does not require Immersive Aircraft.

## GitHub
Create an empty GitHub repository, upload the contents of this folder (not the enclosing zip), then use the Actions tab or run `gradle build` locally.

## License
This addon source is MIT-licensed. Immersive Aircraft itself is GPL-3.0-only; this project is intended to integrate with it through runtime entity identification and does not bundle its source.
