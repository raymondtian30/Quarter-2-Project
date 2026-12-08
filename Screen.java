import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;



public class Screen extends JPanel implements KeyListener {

	private AsteroidsGame game;

	private boolean[] keyStates; // true while a key is held down, indexed by key code

	// frames left before each player can shoot again (0 = ready)
	private int player1ShootCooldown = 0;
	private int player2ShootCooldown = 0;
	private static final int SHOOT_DELAY = 10; // about 6 shots per second at 60 fps


	public Screen() {
		setFocusable(true);

		game = new AsteroidsGame();
		keyStates = new boolean[256];

		// call animate() about 60 times a second
		
		//will be replaced soon

		addKeyListener(this);
	}


	@Override
	public Dimension getPreferredSize() {
		return new Dimension(1200, 900);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		// background
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 1200, 900);

		if (!game.isStarted()) {
			game.drawStartScreen(g);
			return;
		}

		game.drawText(g);
		game.drawPlayers(g);
		game.drawAsteroids(g);
	}


	// moves the game forward one frame and redraws it
	public void animate() {
		if (game.isStarted() && !game.isGameOver()) {
			handleMultipleKeys();
		}
		game.update();
		
		repaint();
	}

	// game loop: calls animate() about 60 times a second until the game ends
public void runGameLoop() {
    StopWatch frameClock = new StopWatch();
    frameClock.start();
    while (!game.isGameOver()) {
        if (frameClock.hasTimePassed(0.016)) {
            frameClock.start(); // restart the clock for the next frame
            animate();
        }
    }
}



	// When a key is pressed, mark it as held down.
	// Movement happens every frame in handleMultipleKeys(), so both players can move at once.
	// One-time actions (start, skip round) are handled here so they fire once per press.
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();

		// make sure the key code is within the array indices, just in case
		if (key < 0 || key >= keyStates.length) {
			return;
		}

		
		if (keyStates[key]) {
			return;
		}
		keyStates[key] = true;

		// on the start screen, enter begins level 1
		if (!game.isStarted()) {
			if (key == 10) { // enter
				game.start();
				repaint();
			}
			return;
		}

		if (key == 82) {
			game = new AsteroidsGame();
			game.start();
			player1ShootCooldown = 0;
			player2ShootCooldown = 0;
			timer.start();
			repaint();
			return;
		}

		if (game.isGameOver()) {
			return; // no moving or shooting after the game ends
		}

		// testing key: skip to the next round, then to the end
		if (key == 57) { // 9
			game.skipRound();
		}

		repaint();
	}


	// When a key is released, mark it as no longer held down
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		if (key >= 0 && key < keyStates.length) {
			keyStates[key] = false;
		}
	}


	// required by KeyListener, but not used
	public void keyTyped(KeyEvent e) {}


	// Called every frame: moves each player based on which keys are currently held.
	// move(dx, dy) shifts the ship by dx pixels horizontally and dy pixels vertically
	// (negative dx = left, positive dx = right, negative dy = up, positive dy = down).
	private void handleMultipleKeys() {
		Player player1 = game.getPlayer1();
		Player player2 = game.getPlayer2();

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

		// count down each player's shooting cooldown
		if (player1ShootCooldown > 0) {
			player1ShootCooldown--;
		}
		if (player2ShootCooldown > 0) {
			player2ShootCooldown--;
		}

		// hold SPACE (player 1) or L (player 2) to keep shooting, once every SHOOT_DELAY frames
		if (keyStates[32] && player1ShootCooldown == 0) { // space
			player1.shoot();
			player1ShootCooldown = SHOOT_DELAY;
		}
		if (keyStates[76] && player2ShootCooldown == 0) { // L
			player2.shoot();
			player2ShootCooldown = SHOOT_DELAY;
		}
	}
}
