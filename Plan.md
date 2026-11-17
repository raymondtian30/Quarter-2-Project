# Asteroids Remastered

## 1. Required Classes

### Runner
- Starts the game.
- Holds main logic

### GamePanel
- Runs the game and draws the objects
- Creates the two `Player` objects.
- Stores asteroids and projectiles in arrays.
- Checks collisions and manages rounds.

### Player
- Stores the player's position, color, lives, and score.
- Handles movement and shooting.
- Creates `Projectile` objects when shooting.

### Asteroid
- Stores the asteroid's position, size, and speed.
- Handles movement.
- Creates two smaller asteroids when hit, unless already at the smallest size.

### Projectile
- Stores the projectile's position, direction, and speed.
- Moves across the screen.
- Tracks which player fired it.

## 2. Constructors

- `Player(int x, int y, Color color)` — Sets the starting position, color, lives, and score.
- `Asteroid(int x, int y, int size, int speed)` — Sets the asteroid's position, size, and speed.
- `Projectile(int x, int y, double angle, int owner)` — Sets the projectile's starting position, direction, and owner.
- `GamePanel()` — Creates the players, arrays, and game settings.

## 3. Arrays

We will use arrays to store multiple objects.

- `Player[] players` — Stores the two players.
- `ArrayList<Asteroid> asteroids` — Stores all active asteroids.
- `ArrayList<Projectile> projectiles` — Stores all active projectiles.

We will use loops to move, draw, and check collisions for each object. ArrayLists will make it easier to add and remove asteroids and projectiles during the game.

## 4. Game Logic

1. Start the game with two players and a set of asteroids.
2. Players move around and shoot projectiles.
3. When an asteroid is hit, the player earns one point.
4. Large asteroids split into medium asteroids, medium asteroids split into small asteroids, and small asteroids disappear.
5. If an asteroid hits a player, the player loses one life.
6. If players collide with or shoot each other, the game immediately ends.
7. When all asteroids are destroyed, the next round begins with more and faster asteroids.
8. After the final round or a game-ending collision, the player with the highest score wins.

## 5. Development Steps

1. Create the game window.
2. Add two players with separate keyboard controls.
3. Implement movement and shooting.
4. Add moving asteroids.
5. Implement asteroid splitting.
6. Add collision detection.
7. Add scores and lives.
8. Implement rounds with increasing difficulty.
9. Add a game-over screen that displays the winner.
10. Test the game and fix bugs.

## 6. Additional Details

- We plan to have 3–4 rounds.
- Each player starts with 3 lives.
- Asteroids will have 3 sizes: large, medium, and small.
- Players earn 1 point per asteroid hit.
- Spaceships will wrap around the screen edges.
- Both players will play on the same keyboard.
- We will keep the code simple and avoid unnecessary classes or complicated features.