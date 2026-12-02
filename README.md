# The2dGame

A 2D top-down adventure game written in Java. I built it in secondary school as a modified version of RyiSnow's "2D Game in Java" tutorial series, back when I was just starting to program. The code is based on that tutorial, with my own changes and extensions.

Credits: the structure, sprites and sounds are based on the tutorial by RyiSnow (YouTube).

## Run it

- Needs Java 17 or newer.
- Open the folder in Eclipse (File > Import > Existing Projects into Workspace) or in IntelliJ (new project from existing sources, mark `src` and `res` as source folders).
- Run `src/main/Main.java`.

## Structure

- `src/main` - game loop, panel, input, UI, sound
- `src/entity`, `src/monster`, `src/obj` - player, NPCs, monsters and objects
- `src/tile` - tile manager
- `res` - sprites, tiles, maps and sounds
