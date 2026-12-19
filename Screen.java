import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;


public class Screen extends JPanel implements KeyListener {

	// instance variables
	private Game game;
	private boolean[] keyStates = new boolean[256]; // true while a key is held down, indexed by key code


	public Screen() {
		setFocusable(true);
		setLayout(null);

		// instantiate the game object
		game = new Game();
		// add Key listener
		addKeyListener(this);
	}

	@Override
	public Dimension getPreferredSize() {
		//Sets the size of the panel
		return new Dimension(1200, 900);
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		// draw the game
		game.drawGame(g);
	}


	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();

		// make sure the key code is within the array
		if (key < 0 || key >= keyStates.length) {
			return;
		}

		// ignore repeats while the key is held down
		if (keyStates[key]) {
			return;
		}
		keyStates[key] = true;

		//when pressing r (restart) after the game has started, make a new game and start it
		if (key == 82 && game.isStarted()) {
			game = new Game();
			game.start();
			return;
		}//move this into method

		// every other key is handled by the game
		game.keyPressed(key);

		//held keys are handled every frame in animate (movement) and game's update (shooting)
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

	// Animation method
	public void animate() {
		while (true) {
			//pause for .01 second between frames, so the game runs at a steady speed
			try {
				Thread.sleep(10);    // 10 milliseconds
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}

			// move the players for every key held down (not on the start screen or after the game ends)
			// this is here instead of keyPressed so it runs every frame. 
			// negative dx = left, positive dx = right, negative dy = up, positive dy = down
			if (game.isStarted() && !game.isGameOver()) {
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
			}

			// move everything else and check for hits
			game.update(keyStates);

			repaint();
		}
	}
}
