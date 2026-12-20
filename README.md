# Anarchy Mod

A client-side Fabric mod that lets you join servers Mojang blocked. Mojang keeps a list of
servers plain Minecraft refuses to connect to (they show as offline in the server list). With
this mod, Minecraft ignores that list, so those servers show up and can be joined.

Minecraft 1.21.11, 26.1, 26.1.1, 26.1.2, 26.2, 26.3 and 26.4. Requires Fabric API.

It can be turned off with the settings button in Mod Menu (saved in `config/anarchy-mod.properties`).

## Building

`./gradlew build` builds a jar for every Minecraft version into `versions/<mc>/build/libs`
(JDK 25). `./smoketest.sh 26.3 1.21.11` starts the game headless and runs an in-game check.
Every merge to `main` publishes a release with all jars and `builds.json`.

## License

GPL-3.0-or-later
