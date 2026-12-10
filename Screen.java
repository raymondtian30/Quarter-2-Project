import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;


// Quarter 2 Project Screen
public class Screen extends JPanel implements KeyListener {

	// instance variable
	private AsteroidsGame game;


	public Screen() {
		setFocusable(true);
		setLayout(null);

		// instantiate the game object
		game = new AsteroidsGame();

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

		//when pressing r (restart) after the game has started, make a new game and start it
		if (key == 82 && game.isStarted()) {
			game = new AsteroidsGame();
			game.start();
			return;
		}

		// every other key is handled by the game
		game.keyPressed(key);
	}

	// when a key is released, the game marks it as no longer held down
	public void keyReleased(KeyEvent e) {
		game.keyReleased(e.getKeyCode());
	}

	// required by KeyListener, but not used
	public void keyTyped(KeyEvent e) {}


	// Animation method
	public void animate() {
		while (true) {
			//pause for .01 second
			try {
				Thread.sleep(10);    // 10 milliseconds
			} catch (InterruptedException ex) {
				Thread.currentThread().interrupt();
			}

			// move everything and check for hits
			game.update();

			/* Repaint the graphics drawn. You MUST have this in your code
			because each time an object is moved, the panel needs to
			be updated. */
			repaint();
		}
	}
}
