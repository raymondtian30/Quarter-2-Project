# Asteroids Remastered

## 1. Required Classes

### Runner
- Starts the game.
- Creates the `JFrame` window and adds the `Screen` panel.

### Screen
- Extends `JPanel` and implements `KeyListener`.
- Runs the game and draws the background, players, bullets, and asteroids.
- Creates `Player1` and `Player2`.
- Stores asteroids and bullets in ArrayLists.
- Handles keyboard input for both players.
- Checks collisions and manages rounds.

### Player1 / Player2
- Store the player's position, angle, and lives.
- Load the ship image (`greenspaceship` for Player 1, `redspaceship` for Player 2).
- Handle movement, rotation, and shooting.
- Create bullet objects when shooting (`P1Bullet` for Player 1, `P2Bullet` for Player 2).

### P1Bullet / P2Bullet
- Store the bullet's position.
- Load and draw the `LaserShot.png` image.
- Move across the screen.
- Having one class per player tracks which player fired the bullet.

### Asteroid
- Stores the asteroid's position, size, speed, and angle.
- Handles movement.
- Creates two smaller asteroids when hit, unless already at the smallest size.
- Should start at random positioning around the edges, spin in a random degrees at 5-10 dps

## 2. Constructors

- `Screen()` — Creates the players, ArrayLists, and key listener.
- `Player1(int x, int y, int lives)` / `Player2(int x, int y, int lives)` — Set the starting position and lives, and load the ship image.
- `P1Bullet(int x, int y)` / `P2Bullet(int x, int y)` — Set the bullet's starting position and load the laser image.
- `Asteroid(int x, int y, int size, int speed, int angle)` — Sets the asteroid's position, size, speed, and angle.

## 3. Arrays

We will use ArrayLists to store multiple objects.

- `ArrayList<Asteroid> asteroids` — Stores all active asteroids.
- `ArrayList<P1Bullet> p1Bullets` — Stores Player 1's active bullets.
- `ArrayList<P2Bullet> p2Bullets` — Stores Player 2's active bullets.

We will use loops to move, draw, and check collisions for each object. ArrayLists make it easy to add and remove asteroids and bullets during the game.

## 4. Game Logic

1. Start the game with two players and a set of asteroids.
2. Players move around and shoot bullets.
3. When an asteroid is hit, the player earns one point.
4. Large asteroids split into medium asteroids, medium asteroids split into small asteroids, and small asteroids disappear.
5. If an asteroid hits a player, the player loses one life.
6. If players collide with or shoot each other, the game immediately ends.
7. When all asteroids are destroyed, the next round begins with more and faster asteroids.
8. After the final round or a game-ending collision, the player with the highest score wins.

## 5. Development Steps

1. ~~Create the game window.~~ (done: `Runner` + `Screen`, 1200x900)
2. ~~Add two players with separate keyboard controls.~~ (done: `Player1` uses WASD, `Player2` uses arrow keys)
3. Draw the ship images and add rotation.
4. Implement shooting with `P1Bullet` / `P2Bullet`.
5. Add moving asteroids.
6. Implement asteroid splitting.
7. Add collision detection.
8. Add scores and lives.
9. Implement rounds with increasing difficulty.
10. Add a game-over screen that displays the winner.
11. Test the game and fix bugs.

## 6. Additional Details

- Window size is 1200x900.
- Player 1 (green ship) uses W/A/S/D; Player 2 (red ship) uses the arrow keys. Both play on the same keyboard.
- We plan to have 3–4 rounds.
- Each player starts with 3 lives.
- Asteroids will have 3 sizes: large, medium, and small.
- Players earn 1 point per asteroid hit.
- Spaceships stay inside the window edges.
- We will keep the code simple and avoid unnecessary classes or complicated features.
