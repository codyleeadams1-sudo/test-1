# Striker PvP Client — Fabric 1.21.11

A client-side Fabric mod starter with a compact in-game menu.

## Features included
- Open/close menu with **Right Shift**.
- Music tab: Previous, Play/Pause and Next system media-key commands. These target whichever app/browser media session Windows currently routes media keys to (for example Spotify or a browser tab).
- Mods tab with Performance, QoL, Utility and HUD categories.
- Working modules: **Fullbright** (restores your previous gamma when disabled) and **Auto Sprint**.
- Placeholder module entries are labelled in code as reserved and do not pretend to implement functionality yet.

## Build
Requires **JDK 21** and Gradle 8. Use a terminal in this folder:

```bash
gradle build
```

The built mod JAR will be in `build/libs/`. Put that JAR in your Minecraft `mods` folder together with Fabric Loader and Fabric API for Minecraft 1.21.11.

## Notes
- This is a client-only utility mod. It does not include combat automation, reach changes, aim assistance, packet manipulation or server-side cheats.
- Media control sends standard desktop media-key events. It does not log in to Spotify, access playlists, show track metadata, or guarantee control if another app has captured the media keys.
- The project source is supplied; this archive does not contain a precompiled JAR.
- If Gradle reports a version-resolution error, check the current Fabric 1.21.11 versions at https://fabricmc.net/develop/ and update `gradle.properties`.
