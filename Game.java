import java.awt.Color;
import java.awt.Graphics;


public class Game {
	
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

	private boolean[] keyStates = new boolean[256]; // true while a key is held down, indexed by key code

	// frames left before each player can shoot again
	private int player1ShootCooldown = 0;
	private int player2ShootCooldown = 0;
	private int shootDelay = 16;



	public Game() {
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

	// draws whichever screen the game is on
	public void drawGame(Graphics g) {
		// background
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 1200, 900);

		if (!started) {
			drawStartScreen(g);
			return;
		}

		if (gameOver) {
			drawEndScreen(g);
			return;
		}

		drawBackground(g);
		drawText(g);
		drawPlayers(g);
		drawAsteroids(g);
	}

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

	// each round has its own sky color, stars, and planet
	public void drawBackground(Graphics g) {
		// sky color
		if (round == 1) {
			g.setColor(Color.BLACK);
		} else if (round == 2) {
			g.setColor(new Color(0, 0, 60)); // dark blue
		} else {
			g.setColor(new Color(60, 0, 0)); // dark red
		}
		g.fillRect(0, 0, 1200, 900);

		// stars in rows and columns, 100 pixels apart
		g.setColor(Color.WHITE);
		for (int x = 50; x < 1200; x += 100) {
			for (int y = 50; y < 900; y += 100) {
				g.fillRect(x, y, 2, 2);
			}
		}

		// planet
		if (round == 1) {
			g.setColor(Color.GRAY);
			g.fillOval(950, 650, 120, 120);
		} else if (round == 2) {
			g.setColor(Color.ORANGE);
			g.fillOval(100, 600, 180, 180);
		} else {
			g.setColor(Color.RED);
			g.fillOval(850, 100, 250, 250);
		}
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


	// key handling

	// when a key is pressed its state as pressed is contained by a boolean
	//allows for multiplayer keylistening
	public void keyPressed(int key) {
		// make sure the key code is within the array
		if (key < 0 || key >= keyStates.length) {
			return;
		}

		// ignore repeats while the key is held down
		if (keyStates[key]) {
			return;
		}
		keyStates[key] = true;

		// on the start screen, enter begins level 1
		if (!started) {
			if (key == 10) { // enter
				start();
			}
			return;
		}

		if (gameOver) {
			return; // no moving or shooting after the game ends
		}

		//testing key - skips round to the end when pressed
		if (key == 57) { // 9
			skipRound();
		}
	}

	// when a key is released, mark it as no longer held down
	public void keyReleased(int key) {
		if (key >= 0 && key < keyStates.length) {
			keyStates[key] = false;
		}
	}

	//this is called every frame, moves the players for every key held down
	// negative dx = left, positive dx = right, negative dy = up, positive dy = down
	private void movePlayers() {
		// player 1: W A S D to move
		if (keyStates[87]) { // W: up
			player1.move(0, -5);
		}
		if (keyStates[83]) { // S: down
			player1.move(0, 5);
		}
		if (keyStates[65]) { // A: left
			player1.move(-5, 0);
		}
		if (keyStates[68]) { // D: right
			player1.move(5, 0);
		}
		// player 2: arrow keys to move
		if (keyStates[38]) { // up arrow
			player2.move(0, -5);
		}
		if (keyStates[40]) { // down arrow
			player2.move(0, 5);
		}
		if (keyStates[37]) { // left arrow
			player2.move(-5, 0);
		}
		if (keyStates[39]) { // right arrow
			player2.move(5, 0);
		}
	}

	//this is called every frame, holding space or L keeps shooting, with a delay between shots
	private void shootPlayers() {
		//shooting cooldown tracking
		if (player1ShootCooldown > 0) {
			player1ShootCooldown--;
		}
		if (player2ShootCooldown > 0) {
			player2ShootCooldown--;
		}

		if (keyStates[32] && player1ShootCooldown == 0) { // space: player 1 shoots
			player1.shoot();
			player1ShootCooldown = shootDelay;
		}
		if (keyStates[76] && player2ShootCooldown == 0) { // l: player 2 shoots
			player2.shoot();
			player2ShootCooldown = shootDelay;
		}
	}


	// game logic

	// runs one frame of the game
	public void update() {
		if (!started || gameOver) {
			return; // nothing moves on the start screen or after the game ends
		}

		movePlayers();
		shootPlayers();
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

	// testing key
	public void skipRound() {
		asteroidCount = 0;
	}

	// a bullet that hits an asteroid splits it and gives the player a point.
	// an asteroid that hits the ship takes a life and is removed.
	// loops backwards because asteroids get removed.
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
