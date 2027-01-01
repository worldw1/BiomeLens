![BiomeLens](banner.svg)

# BiomeLens

Read block coordinates, facing and biome.

![Animated illustration](preview.gif)

## Installation
Download [BiomeLens-1.1.0.jar](https://github.com/worldw1/BiomeLens/releases/latest) and place it alongside Fabric API in your mods folder. Requires Minecraft Java 1.21.11, Fabric Loader 0.18.4+ and Java 21.

## New in 1.1.0
Append the current world day. Existing installations can add the line below manually. Use true or false for switches, decimal numbers for counts and 0xRRGGBB for colours.

    showDay=0

## Settings
After the first launch close Minecraft and edit config/biomelens.properties. Restart to apply. Switches use 1 for on and 0 for off. HUD coordinates use scaled pixels from the upper left.

    x=8
    y=80
    color=0x89EBDA
## Build
Open settings.gradle in IntelliJ with Java 21 and Gradle 9.2.1. Run gradle clean build and find the remapped JAR under build/libs. Preview is illustrative. Gameplay testing pending.

© 2026 [worldw1](https://github.com/worldw1) · All rights reserved.
