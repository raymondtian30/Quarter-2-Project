import java.awt.Color;
import java.awt.Graphics;


public class Game {
	
	private Player player1;
	private Player player2;
	private int round = 1;
	private boolean started = false; // false while the start screen is showing
	private boolean gameOver = false;

	// rounds each player has won. first to 2 wins the game
	private int player1Wins = 0;
	private int player2Wins = 0;

	// each player's score when the round started, to count points from this round only
	private int player1StartScore = 0;
	private int player2StartScore = 0;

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

	private boolean skipPressed = false; // true when 9 was pressed. (set in keypressed). at the start of update
	//it sets it back to false if it was true, then calls skipRound(), so that testing key 9 is implemented so we can jump around levels



	public Game() {
		player1 = new Player(400, 400, 3, player1ImagePath, shootImage1);
		player2 = new Player(800, 400, 3, player2ImagePath, shootImage2 );

		summonAsteroids(5);
	}


	//getter method
	public boolean isStarted() {
		return started;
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
		g.drawString("Asteroids Remastered", 520, 200);
		g.drawString("Shoot asteroids to earn points. Big asteroids split into smaller ones after being destroyed.", 340, 250);
		g.drawString("Getting hit by an asteroid takes away a life. Don't crash into other objects or ships", 340, 270);
		g.drawString("Win a round by scoring more points, or if the other player loses all their lives. First to win 2 rounds wins.", 340, 290);
		g.drawString("Player 1: W A S D to move, space to shoot", 340, 330);
		g.drawString("Player 2: arrow keys to move, L to shoot", 340, 350);

		// label each ship with their names
		g.drawString("Player One", player1.x, player1.y + 80);
		g.drawString("Player Two", player2.x, player2.y + 80);

		g.drawString("Press Enter to start", 530, 580);
		g.drawString("Press R during the game to restart", 490, 600);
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
		g.drawString("Player One Score: " + player1.getScore(), 100, 50);
		g.drawString("Player Two Score: " + player2.getScore(), 900, 50);
		g.drawString("Lives: " + player1.getLives(), 100, 70);
		g.drawString("Lives: " + player2.getLives(), 900, 70);
		g.drawString("Rounds Won: " + player1Wins, 100, 90);
		g.drawString("Rounds Won: " + player2Wins, 900, 90);
		g.drawString("Round " + round, 570, 50);
	}

	// end screen: shows the winner and each player's stats
	public void drawEndScreen(Graphics g) {
		// whoever won more rounds wins the game
		String winner = "Tie";
		if (player1Wins > player2Wins) {
			winner = "Player One Wins";
		}
		if (player2Wins > player1Wins) {
			winner = "Player Two Wins";
		}

		g.setColor(Color.WHITE);
		g.drawString("Game Over", 560, 200);
		g.drawString(winner, 545, 230);
		g.drawString("Round reached: " + round, 545, 270);

		drawStats(g, "Player One", player1, player1Wins, 350, 340);
		drawStats(g, "Player Two", player2, player2Wins, 750, 340);

		g.drawString("Press R to restart", 540, 600);
	}

	// draws one player's stats in a column starting at (x, y)
	private void drawStats(Graphics g, String name, Player p, int wins, int x, int y) {
		int accuracy = 0;
		if (p.shotsFired > 0) {
			accuracy = p.getScore() * 100 / p.shotsFired;
		}

		g.drawString(name, x, y);
		g.drawString("Score: " + p.getScore(), x, y + 30);
		g.drawString("Lives left: " + p.getLives(), x, y + 50);
		g.drawString("Shots fired: " + p.shotsFired, x, y + 70);
		g.drawString("Asteroids hit: " + p.getScore(), x, y + 90);
		g.drawString("Accuracy: " + accuracy + "%", x, y + 110);
		g.drawString("Rounds won: " + wins, x, y + 130);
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
			skipPressed = true; // update() does the skip, so it doesn't happen in the middle of a frame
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

		// testing key was pressed, so skip to the next round and start fresh next frame
		if (skipPressed) {
			skipPressed = false;
			skipRound();
			return;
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

		// the round ends when all asteroids are gone, someone runs out of lives, or the ships crash(conditions to end round)
		if (asteroidCount == 0 || player1.getLives() == 0 || player2.getLives() == 0 || player1.isTouching(player2)) {
			endRound();
		}
	}

	// gives the round win to the right player, then ends the game or starts the next round
	private void endRound() {
		int winner = roundWinner();
		if (winner == 1) {
			player1Wins++;
		}
		if (winner == 2) {
			player2Wins++;
		}

		// the game is over once someone has 2 wins, or after round 3
		if (player1Wins == 2 || player2Wins == 2 || round == 3) {
			gameOver = true;
		} else {
			nextRound();
		}
	}

	// returns 1 or 2 for the player who won this round, or 0 for a tie
	private int roundWinner() {
		// if only one player is out of lives, the other player wins
		if (player1.getLives() == 0 && player2.getLives() > 0) {
			return 2;
		}
		if (player2.getLives() == 0 && player1.getLives() > 0) {
			return 1;
		}

		// otherwise, whoever scored more points this round wins
		int points1 = player1.getScore() - player1StartScore; // start score is the score at the start of each round (score adds up between rounds)
		int points2 = player2.getScore() - player2StartScore;
		if (points1 > points2) {
			return 1;
		}
		if (points2 > points1) {
			return 2;
		}
		return 0;
	}

	// start the next round with full lives, ships back at the start, and new asteroids
	private void nextRound() {
		round++;
		asteroidCount = 0;
		player1.reset(400, 400);
		player2.reset(800, 400);
		player1StartScore = player1.getScore();
		player2StartScore = player2.getScore();
		summonAsteroids(3 + round * 2); // summon more asteroids as level increases
	}

	// testing key: goes to the next round without giving anyone a win
	public void skipRound() {
		if (round == 3) {
			gameOver = true;
		} else {
			nextRound();
		}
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

	private boolean overlapsSpawn(int x, int y, Player ship) {
		// Initial asteroids are 90 pixels wide and ships are 60 pixels wide.
		return x < ship.x + 60 && x + 90 > ship.x && y < ship.y + 60 && y + 90 > ship.y;
	}

	private void summonAsteroids(int count) {
		//gives attributes and instantiates asteroids before adding them in addAsteroid()
		for (int i = 0; i < count; i++) {
			int x, y;
			do {
				x = (int) (Math.random() * 1200);
				y = (int) (Math.random() * 900);
			} while (overlapsSpawn(x, y, player1) || overlapsSpawn(x, y, player2));
			double dx = (Math.random() * 4 - 2) * round; // faster each round(multiplier increases)
			double dy = (Math.random() * 4 - 2) * round;
			Asteroid addAst = new Asteroid(x, y, 3, dx, dy);
			addAsteroid(addAst);
		}
	}


	// add and remove and split asteroids

	private void addAsteroid(Asteroid a) {
		if (asteroidCount < asteroids.length){//makes sure asteroid quantity is less than 50 
			asteroids[asteroidCount] = a; //new asteroid in the asteroids array
			asteroidCount++;
		}
	}

	// remove asteroid i by moving the last asteroid in the array into its spot(eradicating it)
	private void removeAsteroid(int i) {
		asteroidCount--;
		asteroids[i] = asteroids[asteroidCount];
		
	}
	

	// replace the asteroid at index i with its smaller pieces
	private void splitAsteroid(int i) {
		Asteroid[] pieces = asteroids[i].split();
		removeAsteroid(i);
		for (int p = 0; p < pieces.length; p++) { //pieces.length will always be either zero or two, depending on its superior asteroid
			addAsteroid(pieces[p]);
		}
	}
}
