# Spectra X-Ray

Fabric client mod for Minecraft 1.21.11.

## Build

The GitHub Actions workflow builds the remapped mod jar with Java 21 and publishes it as a downloadable workflow artifact.

## Controls

- **X** toggles X-ray (rebindable under Options → Controls → Miscellaneous).
- **O** opens settings (rebindable).
- Range is adjustable from 16 to 512 blocks. This filters rendering locally; it cannot make a server send chunks outside its view distance.

Settings are saved to `.minecraft/config/spectra-xray.properties`.

Install the jar in the Fabric `mods` folder with Fabric API for 1.21.11.
