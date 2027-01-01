# BattleShip

A simulator of a single-player Battleship game, written in Java. After the ships are placed on the board, the computer calls random coordinates, and each one is registered as a hit or a miss. The simulation ends once all the ships are sunk.

The main purpose of this program is to illustrate object-oriented concepts. It started as the answer to a question on Stack Overflow from someone learning Java.

## Running it

You need JDK 21 or later. There is nothing else to install.

**From an IDE:** open the project and run `Main`.

**From a terminal,** in the project's folder:

```
javac -d out src/board/*.java
java -cp out board.Main
```

## What you will see

The game first shows the board with the ships on it, then announces every shot. After a hit, it shows the board again:

```
coordinates G8 is a miss.
coordinates H4 is a miss.
coordinates E10 is a miss.
coordinates C5 is a hit!
1 . . . . . . . . . 
1 . . . . . . . . . 
1 . . 2 * 2 2 2 . . 
1 . . . . . . . 3 . 
. . . . . . . . 3 o 
. . . . . 4 4 4 3 . 
. . . . . . . o . . 
. . . o . . . . . . 
. . . . . . . . 5 5 
. . . . . . . . . . 
```

Rows are lettered A to J from top to bottom, and columns are numbered 1 to 10 from left to right.

| Symbol | Meaning |
|---|---|
| `.` | Open water |
| `o` | Miss |
| `*` | Hit |
| `1` | Battleship (4 squares) |
| `2` | Carrier (5 squares) |
| `3` | Submarine (3 squares) |
| `4` | Cruiser (3 squares) |
| `5` | Destroyer (2 squares) |

When a ship sinks, the game also says which one it was, such as `You sank their carrier`.

## How the code is organized

Each class has one job:

| Class | Job |
|---|---|
| `Main` | Places the ships, connects the other classes and starts the game |
| `Game` | Takes the turns and ends the game |
| `Board` | Knows where the ships are and what was hit |
| `ShotGenerator` | Provides every coordinate once, in random order |
| `ConsoleView` | Does all the printing |

They share a few small types:

| Type | What it represents |
|---|---|
| `Coordinates` | A row and a column |
| `GamePiece` | A ship: its ID and its type |
| `ShipType` | The kinds of ships and their sizes |
| `Orientation` | Vertical or horizontal |
| `LetterCoord` | The letter shown for each row |
| `ShotResult` | What happened with a shot: miss, hit, sunk or already called |

## Concepts it illustrates

- **Separation of concerns:** `Board` never prints, and `ConsoleView` knows nothing about the rules. Either one can change without touching the other.
- **Immutability:** `Coordinates`, `GamePiece` and the shot results are records, so they can't change once created. That also makes `Coordinates` safe to use as a key in a map.
- **Encapsulation:** the ships and the shots are private to `Board`. Other classes can only use its methods, so they can't leave it in an invalid state. For example, a ship that doesn't fit is rejected before any part of it is placed.
- **Sealed types:** `ShotResult` has a fixed set of outcomes, so the compiler reports any outcome that the `switch` in `ConsoleView` doesn't handle. Only a sunk ship's result says which ship it was.
- **Dependency injection:** `Game` receives its board, shots and view from `Main` instead of creating them. Likewise, `ShotGenerator` receives its `Random`, so a fixed seed such as `new Random(42)` plays the same game every time.

## Limitations

- There is only one board, and the computer is the only player.
- The ships are always placed in the same positions, which are set in `Main`.
