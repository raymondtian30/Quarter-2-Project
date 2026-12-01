import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;
import javax.swing.Timer;


public class Screen extends JPanel implements KeyListener, ActionListener {

	private Player1 player1;
	private Player2 player2;
	private Timer timer;
	private int round = 1;
	private boolean gameOver = false;

	// Each array is paired with a count of how many spots are in use.
	// The items in use are always at the front: index 0 up to count - 1.
	private P1Bullet[] p1Bullets = new P1Bullet[20];
	private int p1BulletCount = 0;

	private P2Bullet[] p2Bullets = new P2Bullet[20];
	private int p2BulletCount = 0;

	private Asteroid[] asteroids = new Asteroid[50]; // room for split pieces
	private int asteroidCount = 0;


	public Screen() {
		setFocusable(true);

		player1 = new Player1(400, 400, 3);
		player2 = new Player2(800, 400, 3);

		summonAsteroids(5);

		// update the game about 60 times a second
		timer = new Timer(16, this);
		timer.start();

		addKeyListener(this);
	}


	@Override
	public Dimension getPreferredSize() {
		return new Dimension(1200, 900);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		drawBackground(g);
		writeText(g);

		player1.draw(g);
		player2.draw(g);

		for (int i = 0; i < p1BulletCount; i++) {
			p1Bullets[i].draw(g);
		}
		for (int i = 0; i < p2BulletCount; i++) {
			p2Bullets[i].draw(g);
		}
		for (int i = 0; i < asteroidCount; i++) {
			asteroids[i].draw(g);
		}

		if (gameOver) {
			String winner = "TIE";
			if (player1.getScore() > player2.getScore()) {
				winner = "PLAYER ONE WINS";
			}
			if (player2.getScore() > player1.getScore()) {
				winner = "PLAYER TWO WINS";
			}
			g.setColor(Color.WHITE);
			g.drawString("GAME OVER - " + winner, 520, 450);
		}
	}

	public void summonAsteroids(int count) {
		for (int i = 0; i < count; i++) {
			int x = (int) (Math.random() * 1200);
			int y = (int) (Math.random() * 900);
			double dx = (Math.random() * 4 - 2) * round; // faster each round
			double dy = (Math.random() * 4 - 2) * round;
			addAsteroid(new Asteroid(x, y, 3, dx, dy));
		}
	}

	private void drawBackground(Graphics g) {
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 1200, 900);
	}

	public void writeText(Graphics g) {
		g.setColor(Color.WHITE);
		g.drawString("PLAYER ONE SCORE: " + player1.getScore(), 100, 50);
		g.drawString("PLAYER TWO SCORE: " + player2.getScore(), 900, 50);
		g.drawString("LIVES: " + player1.getLives(), 100, 70);
		g.drawString("LIVES: " + player2.getLives(), 900, 70);
		g.drawString("ROUND " + round, 570, 50);
	}


	public void keyPressed(KeyEvent e) {
		if (gameOver) {
			return; // no moving or shooting after the game ends
		}

		int key = e.getKeyCode();

		// player 1: W A S D to move, SPACE to shoot
		if (key == KeyEvent.VK_W) {
			player1.moveForward();
		}
		if (key == KeyEvent.VK_S) {
			player1.moveBack();
		}
		if (key == KeyEvent.VK_A) {
			player1.moveLeft();
		}
		if (key == KeyEvent.VK_D) {
			player1.moveRight();
		}
		if (key == KeyEvent.VK_SPACE && p1BulletCount < p1Bullets.length) {
			p1Bullets[p1BulletCount] = player1.shoot();
			p1BulletCount++;
		}

		// player 2: arrow keys to move, L to shoot
		if (key == KeyEvent.VK_UP) {
			player2.moveForward();
		}
		if (key == KeyEvent.VK_DOWN) {
			player2.moveBack();
		}
		if (key == KeyEvent.VK_LEFT) {
			player2.moveLeft();
		}
		if (key == KeyEvent.VK_RIGHT) {
			player2.moveRight();
		}
		if (key == KeyEvent.VK_L && p2BulletCount < p2Bullets.length) {
			p2Bullets[p2BulletCount] = player2.shoot();
			p2BulletCount++;
		}

		repaint();
	}


	// called by the timer about 60 times a second
	public void actionPerformed(ActionEvent e) {
		moveEverything();
		checkBulletHits();
		checkPlayerHits();
		checkNextRound();
		checkGameOver();
		repaint();
	}

	// Note: the loops below that remove things count BACKWARDS.
	// Removing moves the last item into the empty spot, and counting
	// backwards means that item has already been checked.

	private void moveEverything() {
		for (int i = p1BulletCount - 1; i >= 0; i--) {
			p1Bullets[i].move();
			if (p1Bullets[i].isOffScreen()) {
				removeP1Bullet(i);
			}
		}
		for (int i = p2BulletCount - 1; i >= 0; i--) {
			p2Bullets[i].move();
			if (p2Bullets[i].isOffScreen()) {
				removeP2Bullet(i);
			}
		}
		for (int i = 0; i < asteroidCount; i++) {
			asteroids[i].moveAsteroid();
		}
	}

	// a bullet that hits an asteroid splits it and gives the shooter a point
	private void checkBulletHits() {
		for (int i = asteroidCount - 1; i >= 0; i--) {
			if (p1BulletHit(asteroids[i])) {
				player1.score++;
				splitAsteroid(i);
			} else if (p2BulletHit(asteroids[i])) {
				player2.score++;
				splitAsteroid(i);
			}
		}
	}

	// true if a player 1 bullet is inside the asteroid (that bullet is removed)
	private boolean p1BulletHit(Asteroid a) {
		for (int b = 0; b < p1BulletCount; b++) {
			if (a.contains(p1Bullets[b].getX(), p1Bullets[b].getY())) {
				removeP1Bullet(b);
				return true;
			}
		}
		return false;
	}

	// true if a player 2 bullet is inside the asteroid (that bullet is removed)
	private boolean p2BulletHit(Asteroid a) {
		for (int b = 0; b < p2BulletCount; b++) {
			if (a.contains(p2Bullets[b].getX(), p2Bullets[b].getY())) {
				removeP2Bullet(b);
				return true;
			}
		}
		return false;
	}

	// an asteroid that hits a player takes a life and is destroyed
	// (not split, or the pieces would hit the ship again right away)
	private void checkPlayerHits() {
		for (int i = asteroidCount - 1; i >= 0; i--) {
			if (player1.isTouching(asteroids[i])) {
				player1.loseLife();
				removeAsteroid(i);
			} else if (player2.isTouching(asteroids[i])) {
				player2.loseLife();
				removeAsteroid(i);
			}
		}
	}

	// start the next round when every asteroid is destroyed
	private void checkNextRound() {
		if (asteroidCount == 0) {
			if (round == 4) {
				gameOver = true; // beat the last round
			} else {
				round++;
				summonAsteroids(3 + round * 2); // 7, 9, 11 asteroids
			}
		}
	}

	// the game ends if someone runs out of lives or the ships crash
	private void checkGameOver() {
		if (player1.getLives() == 0 || player2.getLives() == 0 || shipsAreTouching()) {
			gameOver = true;
		}
		if (gameOver) {
			timer.stop();
		}
	}

	// true if the two 60x60 ships overlap
	private boolean shipsAreTouching() {
		boolean overlapX = player1.x < player2.x + 60 && player1.x + 60 > player2.x;
		boolean overlapY = player1.y < player2.y + 60 && player1.y + 60 > player2.y;
		return overlapX && overlapY;
	}


	// ----- adding and removing -----
	// To remove item i, copy the last item into spot i and lower the count.

	private void removeP1Bullet(int i) {
		p1Bullets[i] = p1Bullets[p1BulletCount - 1];
		p1BulletCount--;
	}

	private void removeP2Bullet(int i) {
		p2Bullets[i] = p2Bullets[p2BulletCount - 1];
		p2BulletCount--;
	}

	private void addAsteroid(Asteroid a) {
		if (asteroidCount < asteroids.length) {
			asteroids[asteroidCount] = a;
			asteroidCount++;
		}
	}

	private void removeAsteroid(int i) {
		asteroids[i] = asteroids[asteroidCount - 1];
		asteroidCount--;
	}

	// replace the asteroid at index i with its smaller pieces
	private void splitAsteroid(int i) {
		Asteroid[] pieces = asteroids[i].split();
		removeAsteroid(i);
		for (int p = 0; p < pieces.length; p++) {
			addAsteroid(pieces[p]);
		}
	}


	// required by KeyListener, but not used
	public void keyReleased(KeyEvent e) {}
	public void keyTyped(KeyEvent e) {}
}
