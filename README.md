# Asteroids Remastered

Two players share a keyboard and compete to destroy asteroids. Compile from the repository root with a JDK installed, then launch from the same directory so the game can find its sprites.

```sh
javac *.java
java Runner
```

Press Enter to start. The green ship moves with W, A, S, and D and fires with Space. The red ship moves with the arrow keys and fires with L. Press R to restart the match.

Each asteroid hit scores one point. Large asteroids split when hit. A round ends when the field is clear, a ship runs out of lives, or the ships collide. A surviving player beats an eliminated player. Otherwise the higher score for that round wins. The match ends after two round wins or three rounds.
