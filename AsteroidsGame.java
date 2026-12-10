import java.awt.Color;
import java.awt.Graphics;


public class AsteroidsGame {

	private Player player1;
	private Player player2;
	private int round = 1;
	private boolean started = false; // false while the start screen is showing
	private boolean gameOver = false;
	private int loser = 0;

	private Asteroid[] asteroids = new Asteroid[50]; //50 to account for asteroid splitting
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
	}//(so we can instantiate the players)
	public Player getPlayer2() {
		return player2;
	}
	public boolean isStarted() {
		return started;
	}
	public boolean isGameOver() {
		return gameOver;
	}

	// leave the start screen and begin level 1
	public void start() {
		started = true;
	}


	//draw logic

	// shows both ships where they start, with the directions around them
	public void drawStartScreen(Graphics g) {
		drawPlayers(g);

		g.setColor(Color.WHITE);
		g.drawString("ASTEROIDS REMASTERED", 520, 200);
		g.drawString("Shoot asteroids to earn points. Big asteroids split into smaller ones after being destroyed.", 340, 250);
		g.drawString("Getting hit by an asteroid takes away a life. Don't crash into other objects or ships", 340, 270);
		g.drawString("Player 1: W A S D to move, space to shoot", 340, 310);
		g.drawString("Player 2: arrow keys to move, L to shoot", 340, 330);

		// label each ship with their names
		g.drawString("PLAYER 1", player1.x, player1.y + 80);
		g.drawString("PLAYER 2", player2.x, player2.y + 80);

		g.drawString("Press Enter to start", 530, 580);
		g.drawString("Press R at any time to restart", 500, 600);
	}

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
	}

	// end screen: shows the winner and each player's stats
	public void drawEndScreen(Graphics g) {
		String winner = "TIE";
		if (player1.getScore() > player2.getScore()) {
			winner = "PLAYER ONE WINS";
		}
		if (player2.getScore() > player1.getScore()) {
			winner = "PLAYER TWO WINS";
		}
		if (loser == 1) {
			winner = "PLAYER TWO WINS";
		}
		if (loser == 2) {
			winner = "PLAYER ONE WINS";
		}

		g.setColor(Color.WHITE);
		g.drawString("GAME OVER", 560, 200);
		g.drawString(winner, 545, 230);
		g.drawString("Round reached: " + round, 545, 270);

		drawStats(g, "PLAYER ONE", player1, 350);
		drawStats(g, "PLAYER TWO", player2, 750);

		g.drawString("Press R to restart", 540, 600);
	}

	// draws one player's stats in a column starting at x
	private void drawStats(Graphics g, String name, Player p, int x) {
		int accuracy = 0;
		if (p.shotsFired > 0) {
			accuracy = p.getScore() * 100 / p.shotsFired;
		}

		g.drawString(name, x, 340);
		g.drawString("Score: " + p.getScore(), x, 370);
		g.drawString("Lives left: " + p.getLives(), x, 390);
		g.drawString("Shots fired: " + p.shotsFired, x, 410);
		g.drawString("Asteroids hit: " + p.getScore(), x, 430);
		g.drawString("Accuracy: " + accuracy + "%", x, 450);
	}


	// game logic

	// runs one frame of the game
	public void update() {
		if (!started) {
			return; // nothing moves on the start screen
		}

		player1.moveBullets();
		player2.moveBullets();
		for (int i = 0; i < asteroidCount; i++) {
			asteroids[i].moveAsteroid();
		}

		checkHits(player1);
		checkHits(player2);

		// start the next round when every asteroid is destroyed
		if (asteroidCount == 0) {
			nextRound();
		}

		if (player1.getLives() == 0 && player2.getLives() > 0) {
			loser = 1;
		}
		if (player2.getLives() == 0 && player1.getLives() > 0) {
			loser = 2;
		}

		// the game ends if someone runs out of lives or the ships crash
		if (player1.getLives() == 0 || player2.getLives() == 0 || player1.isTouching(player2)) {
			gameOver = true;
		}
	}

	// go to the next round, or end the game after the last one
	private void nextRound() {
		if (round == 3) {
			gameOver = true; // beat the last round, end game
		} else {
			round++;
			summonAsteroids(3 + round * 2); // summon more asteroids as level increases
		}
	}

	// testing key: clear this round's asteroids and skip ahead
	// update() sees no asteroids left and calls nextRound() itself
	public void skipRound() {
		asteroidCount = 0;
	}

	// a bullet that hits an asteroid splits it and gives the player a point.
	// an asteroid that hits the ship takes a life and is destroyed
	// (not split, or the pieces would hit the ship again right away).
	// counts backwards because removing moves the last asteroid into the empty spot.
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
			Asteroid addAst = new Asteroid(x, y, 3, dx, dy);
			addAsteroid(addAst);
		}
	}


	// add and remove and split asteroids

	private void addAsteroid(Asteroid a) {
		if (asteroidCount < asteroids.length) {
			asteroids[asteroidCount] = a; //new asteroid in the asteroids array
			asteroidCount++;
		}
	}

	// remove asteroid i by moving the last asteroid into its spot(eradicating it)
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
