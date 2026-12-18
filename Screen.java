import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;


public class Screen extends JPanel implements KeyListener {

	// instance variable
	private Game game;
	private boolean restartHeld;


	public Screen() {
		setFocusable(true);
		setLayout(null);

		// instantiate the game object
		game = new Game();
		// add Key listener
		addKeyListener(this);
		addFocusListener(new java.awt.event.FocusAdapter() {
			@Override
			public void focusLost(java.awt.event.FocusEvent event) {
				restartHeld = false;
			}
		});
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
		if (key == KeyEvent.VK_R && game.isStarted()) {
			if (restartHeld) return;
			restartHeld = true;
			game = new Game();
			game.start();
			return;
		}

		// every other key is handled by the game
		game.keyPressed(key);
	}

	// when a key is released, the game marks it as no longer held down
	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_R) restartHeld = false;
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

			repaint();
		}
	}
}
