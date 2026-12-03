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

	private AsteroidsGame game;
	private Timer timer;


	public Screen() {
		setFocusable(true);

		game = new AsteroidsGame();

		// call animate() about 60 times a second
		timer = new Timer(16, this);
		timer.start();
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
		game.update();
		if (game.isGameOver()) {
			timer.stop();
		}
		repaint();
	}

	// called by the timer
	public void actionPerformed(ActionEvent e) {
		animate();
	}


	public void keyPressed(KeyEvent e) {
		int key = e.getKeyCode();

		// on the start screen, ENTER begins level 1
		if (!game.isStarted()) {
			if (key == 10) { // enter
				game.start();
				repaint();
			}
			return;
		}

		if (game.isGameOver()) {
			return; // no moving or shooting after the game ends
		}

		// testing key: skip to the next round, then to the end
		if (key == 57) { // 9
			game.skipRound();
		}
		//this method should be simplified 
		Player player1 = game.getPlayer1();
		Player player2 = game.getPlayer2();
		//WRITE COMMENTS HERE FOR DESCRIBING MOVEMET SINCE DX, DY IS GOOD FOR NOT CREATING MANY METHODS, BUT IT IS NOT DESCRIPTIVE ENOUGH
		// player 1: W A S D to move, SPACE to shoot
		if (key == 87) { // W
			player1.move(0, -5);
		}
		if (key == 83) { // S
			player1.move(0, 5);
		}
		if (key == 65) { // A
			player1.move(-5, 0);
		}
		if (key == 68) { // D
			player1.move(5, 0);
		}
		if (key == 32) { // space
			player1.shoot();
		}

		// player 2: arrow keys to move, L to shoot
		if (key == 38) { // up arrow
			player2.move(0, -5);
		}
		if (key == 40) { // down arrow
			player2.move(0, 5);
		}
		if (key == 37) { // left arrow
			player2.move(-5, 0);
		}
		if (key == 39) { // right arrow
			player2.move(5, 0);
		}
		if (key == 76) { // L
			player2.shoot();
		}

		repaint();
	}


	// required by KeyListener, but not used
	public void keyReleased(KeyEvent e) {}
	public void keyTyped(KeyEvent e) {}
}
