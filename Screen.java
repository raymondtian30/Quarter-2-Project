import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;



public class Screen extends JPanel implements KeyListener {

	private AsteroidsGame game;

	private boolean[] keyStates; // true while a key is held down, indexed by key code

	// frames left before each player can shoot again 
	private int player1ShootCooldown = 0;
	private int player2ShootCooldown = 0;
	private int SHOOT_DELAY = 10; // about 6 shots per second


	public Screen() {
		setFocusable(true);

		game = new AsteroidsGame();
		keyStates = new boolean[256];

		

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

		if (game.isGameOver()) {
			game.drawEndScreen(g);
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

	// game loop calls animate about 60 times a second until the game ends. 
	//check if specific amount is correct
	//allows us to track time using our custom stopwatch class
public void runGameLoop() {
    StopWatch frameClock = new StopWatch();
    frameClock.start();
    while (true) {//change this into a for loop for easier readability
		double seconds = 0.016; //neeed to confirm this is correct
        if (frameClock.hasTimePassed(seconds) && !game.isGameOver()) {
            frameClock.start(); // restart the clock for the next frame
            animate();
        }
    }
}



	// when a key is pressed its state as pressed is contained by a boolean
	//allows for multiplayer keylistening
	
	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();

		// make sure the key code is within the array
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
			//when pressing r, (restart) - new game, start it, set cooldowns back to zero
			game = new AsteroidsGame();
			game.start();
			player1ShootCooldown = 0;
			player2ShootCooldown = 0;
			repaint();
			return;
		}

		if (game.isGameOver()) {
			return; // no moving or shooting after the game ends
		}

		//testing key - skips round to the end when pressed
		if (key == 57) { // 9
			game.skipRound();
		}

		repaint();
	}


	// when a key is released, mark it as no longer held down
	public void keyReleased(KeyEvent e) {
		int key = e.getKeyCode();
		if (key >= 0 && key < keyStates.length) {
			keyStates[key] = false;
		}
	}


	// required by KeyListener, but not used
	public void keyTyped(KeyEvent e) {}


	//this is called every frame, tracks keystates in the boolean array
	// negative dx = left, positive dx = right, negative dy = up, positive dy = down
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

		//shooting cooldown trcking
		if (player1ShootCooldown > 0) {
			player1ShootCooldown--;
		}
		if (player2ShootCooldown > 0) {
			player2ShootCooldown--;
		}

		//hold space allows shooting
		if (keyStates[32] && player1ShootCooldown == 0) { // space
			player1.shoot();
			player1ShootCooldown = SHOOT_DELAY;
		}
		if (keyStates[76] && player2ShootCooldown == 0) { // l
			player2.shoot();
			player2ShootCooldown = SHOOT_DELAY;
		}
	}
}
