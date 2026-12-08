# JImpossibleMission

A 2D platform game in Java and Swing, inspired by the classic Impossible Mission. The goal is to find the eight cards that rebuild the Lost Crown, hidden in the furniture of a fortress guarded by robots.

## The game

There are eight levels. You pick a character, search every piece of furniture in the room, and the exit door appears once nothing is left to search. Some furniture hides a card. Collect all eight to win.

Robots patrol the platforms and fire at regular intervals, and balls bounce after you. You start with 20 lives. From a computer you can stop the enemies or bring the lifts back to their starting position.

You can play as one of four characters, each with a story and a computer of their own:

- X Æ A-12, the last astronaut of a forgotten planet
- Pratt, a retired burglar mouse
- Tadprince, a prince turned into a frog
- Thron, a king who came back as a skeleton

Your progress is saved under a user name, and the leaderboard ranks every saved user by total score.

## Controls

| Key | Action |
| --- | --- |
| A / D | Move left / right |
| Space | Jump |
| W | Use a computer, raise a lift, open the door, search furniture (hold) |
| S | Lower a lift |
| Esc | Pause menu |

## Running it

You need JDK 17 or later.

On Linux or macOS, from the repository root:

```sh
progetto/run.sh
```

The script compiles the sources into `progetto/out` and starts the game. To run it from an IDE, mark `progetto/src` as the source folder, use `controller.JImpossibleMission` as the main class and set the working directory to `progetto`. The game loads images, sounds and saves through paths relative to that folder.

## Project structure

The code follows the MVC pattern.

```
progetto/
├── src/
│   ├── model/        game logic: player, enemies, platforms, lifts, collisions
│   ├── view/         Swing panels, decorators that draw the model, audio
│   └── controller/   level definitions, users, leaderboard, input listeners
├── resources/        images and sounds
├── doc/              Javadoc
└── users/            saved users (not tracked by git)
```

Levels are written with `LevelBuilder` in `controller/Levels.java`, so adding one takes a few chained calls.

## Credits

The character sprites in `progetto/resources/images/avatars` and the enemy sprites in `progetto/resources/images/enemies` were hand drawn for this project by **narcolepsyaart**.

The victory music is ["Medieval: Victory Theme"](https://opengameart.org/content/medieval-victory-theme) by RandomMind, released under CC0. Details are in `progetto/resources/audio/CREDITS.txt`.

## License

This project uses two separate licenses:

| Content | License |
|---|---|
| Source code | MIT – see [`LICENSE`](LICENSE) |
| Character and enemy sprites (`progetto/resources/images/avatars`, `progetto/resources/images/enemies`) | [CC BY-NC 4.0](https://creativecommons.org/licenses/by-nc/4.0/) © 2025 narcolepsyaart – see [`avatars/LICENSE`](progetto/resources/images/avatars/LICENSE) and [`enemies/LICENSE`](progetto/resources/images/enemies/LICENSE) |

The code license does **not** cover these sprites. If you reuse them, you must credit narcolepsyaart and you may not use them for commercial purposes.
