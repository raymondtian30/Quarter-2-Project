import java.awt.Color;
import java.awt.Graphics;


public class AsteroidsGame {

	private Player player1;
	private Player player2;
	private int round = 1;
	private boolean gameOver = false;

	// The array is paired with a count of how many spots are in use.
	// The asteroids in use are always at the front: index 0 up to count - 1.
	private Asteroid[] asteroids = new Asteroid[50]; // room for split pieces
	private int asteroidCount = 0;
	private String player1ImagePath = "assets/greenspaceship.png";
	private String player2ImagePath = "assets/redspaceship.png";
	private String shootImage1 = "assets/LaserShot3.png", shootImage2 = "assets/redLaserShot.png";
	


	public AsteroidsGame() {
		player1 = new Player(400, 400, 3, player1ImagePath, shootImage1);
		player2 = new Player(800, 400, 3, player2ImagePath, shootImage2 );

		summonAsteroids(5);
	}


	//getters methods
	public Player getPlayer1() {
		return player1;
	}
	public Player getPlayer2() {
		return player2;
	}
	public boolean isGameOver() {
		return gameOver;
	}


	//draw logic

	public void drawPlayers(Graphics g) {
		player1.draw(g);
		player2.draw(g);
	}

	public void drawAsteroids(Graphics g) {
		for (int i = 0; i < asteroidCount; i++) {
			asteroids[i].draw(g);
		}
	}

	public void drawText(Graphics g) {
		g.setColor(Color.WHITE);
		g.drawString("PLAYER ONE SCORE: " + player1.getScore(), 100, 50);
		g.drawString("PLAYER TWO SCORE: " + player2.getScore(), 900, 50);
		g.drawString("LIVES: " + player1.getLives(), 100, 70);
		g.drawString("LIVES: " + player2.getLives(), 900, 70);
		g.drawString("ROUND " + round, 570, 50);

		if (gameOver) {
			String winner = "TIE";
			if (player1.getScore() > player2.getScore()) {
				winner = "PLAYER ONE WINS";
			}
			if (player2.getScore() > player1.getScore()) {
				winner = "PLAYER TWO WINS";
			}
			g.drawString("GAME OVER  " + winner, 520, 450);
		}
	}


	// game logic

	// runs one frame of the game
	public void update() {
		player1.moveBullets();
		player2.moveBullets();
		for (int i = 0; i < asteroidCount; i++) {
			asteroids[i].moveAsteroid();
		}

		checkHits(player1);
		checkHits(player2);

		// start the next round when every asteroid is destroyed
		if (asteroidCount == 0) {
			if (round == 4) {
				gameOver = true; // beat the last round, end game
			} else {
				round++;
				summonAsteroids(3 + round * 2); // summon more asteroids as level increases
			}
		}

		// the game ends if someone runs out of lives or the ships crash
		if (player1.getLives() == 0 || player2.getLives() == 0 || player1.isTouching(player2)) {
			gameOver = true;
		}
	}

	// A bullet that hits an asteroid splits it and gives the player a point.
	// An asteroid that hits the ship takes a life and is destroyed
	// (not split, or the pieces would hit the ship again right away).
	// Counts backwards because removing moves the last asteroid into the empty spot.
	private void checkHits(Player p) {
		for (int i = asteroidCount - 1; i >= 0; i--) {
			if (p.bulletHit(asteroids[i])) {
				p.score++;
				splitAsteroid(i);
			} else if (p.isTouching(asteroids[i])) {
				p.loseLife();
				removeAsteroid(i);
			}
		}
	}

	private void summonAsteroids(int count) {
		for (int i = 0; i < count; i++) {
			int x = (int) (Math.random() * 1200);
			int y = (int) (Math.random() * 900);
			double dx = (Math.random() * 4 - 2) * round; // faster each round
			double dy = (Math.random() * 4 - 2) * round;
			addAsteroid(new Asteroid(x, y, 3, dx, dy));
		}
	}


	// add and remove and split asteroids

	private void addAsteroid(Asteroid a) {
		if (asteroidCount < asteroids.length) {
			asteroids[asteroidCount] = a;
			asteroidCount++;
		}
	}

	// remove asteroid i by moving the last asteroid into its spot
	private void removeAsteroid(int i) {
		asteroidCount--;
		asteroids[i] = asteroids[asteroidCount];
	}

	// replace the asteroid at index i with its smaller pieces
	private void splitAsteroid(int i) {
		Asteroid[] pieces = asteroids[i].split();
		removeAsteroid(i);
		for (int p = 0; p < pieces.length; p++) {
			addAsteroid(pieces[p]);
		}
	}
}
