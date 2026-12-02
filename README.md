# The2dGame

A 2D top-down adventure game written in Java as a school project. It has a tile map, an NPC, monsters, projectiles, sound and a simple UI.

## Run it

- Needs Java 17.
- Open the folder in Eclipse (File > Import > Existing Projects into Workspace) or in IntelliJ (new project from existing sources, mark `src` and `res` as source folders).
- Run `src/main/Main.java`.

## Structure

- `src/main` – game loop, panel, input, UI, sound
- `src/entity`, `src/monster`, `src/obj` – player, NPCs, monsters and objects
- `src/tile` – tile manager
- `res` – sprites, tiles, maps and sounds
