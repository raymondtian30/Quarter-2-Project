import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;
import javax.swing.Timer;






public class Screen extends JPanel implements KeyListener, ActionListener{


	
	private Player1 player1;
    private Player2 player2;
	// each player can have up to 20 bullets on screen, empty spots are null
	private P1Bullet[] p1Bullets;
	private P2Bullet[] p2Bullets;
	private Timer timer;
	private Asteroid[] asteroid;
	private int round = 1;
	private boolean gameOver = false;

	


	public Screen(){
                setFocusable(true); 
		setLayout(null);


		player1 = new Player1(400, 400, 3);
        player2 = new Player2(800, 400, 3);

		p1Bullets = new P1Bullet[20];
		p2Bullets = new P2Bullet[20];

		asteroid = new Asteroid[50]; // room for split pieces
		summonAsteroids(5);

		

		


		// move the bullets about 60 times a second
		timer = new Timer(16, this);
		timer.start();
		
	


		// add Key listener
		addKeyListener(this);
	}


	@Override
	public Dimension getPreferredSize() {
		//Sets the size of the panel
        	return new Dimension(1200,900);
	}
	
	@Override
	public void paintComponent(Graphics g) {
        super.paintComponent(g);


                // draw the background
		drawBackground(g);
		writeText(g);


		// draw the player and obstacle
		player1.draw(g);
        player2.draw(g);

		// draw the bullets
		for (int i = 0; i < p1Bullets.length; i++) {
			if (p1Bullets[i] != null) {
				p1Bullets[i].draw(g);
			}
		}

		for (int i = 0; i < p2Bullets.length; i++) {
			if (p2Bullets[i] != null) {
				p2Bullets[i].draw(g);
			}
		}

		for (int i = 0; i < asteroid.length; i++) {
			if (asteroid[i] != null) {
					asteroid[i].draw(g);
			}
		}

		
		if (gameOver) {
			String winner = "TIE";
			if (player1.getScore() > player2.getScore()) winner = "PLAYER ONE WINS";
			if (player2.getScore() > player1.getScore()) winner = "PLAYER TWO WINS";
			g.setColor(Color.WHITE);
			g.drawString("GAME OVER - " + winner, 520, 450);
		}

	} 
		public void summonAsteroids(int count){
			for (int i = 0; i < count; i++){
			int x = (int)(Math.random() * 1200);
			int y = (int)(Math.random() * 900);
			double dx = (Math.random() * 4 - 2) * round; // faster each round
			double dy = (Math.random() * 4 - 2) * round;
			addAsteroid(new Asteroid(x, y, 3, dx, dy));
		}
			

		}

	// color the background
	private void drawBackground(Graphics g) {
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 1200, 900);
	}

	public void writeText(Graphics g){
		g.setColor(Color.WHITE);
		g.drawString("PLAYER ONE SCORE: " + player1.getScore(), 100, 50);
		g.drawString("PLAYER TWO SCORE: " + player2.getScore(), 900, 50);
		g.drawString("LIVES: " + player1.getLives(), 100, 70);
		g.drawString("LIVES: " + player2.getLives(), 900, 70);
		g.drawString("ROUND " + round, 570, 50);
	}

	
	
	public void keyPressed(KeyEvent e){
		if (gameOver) {
			return; // no moving or shooting after the game ends
		}

        if (e.getKeyCode() == 87){   
			player1.moveForward();
		}
		
		if (e.getKeyCode() == 83){  
			player1.moveBack();
		}
		if (e.getKeyCode() == 65){   
			player1.moveLeft();
		}

		if (e.getKeyCode() == 68){   
			player1.moveRight();
		}
	
		

        
        
        if (e.getKeyCode() == 38){   
			player2.moveForward();
		}
		
		if (e.getKeyCode() == 40){  
			player2.moveBack();
		}
		if (e.getKeyCode() == 37){   
			player2.moveLeft();
		}

		if (e.getKeyCode() == 39){   
			player2.moveRight();
		}

		if (e.getKeyCode() == 32){   
			// put the bullet in the first empty spot
			for (int i = 0; i < p1Bullets.length; i++) {
				if (p1Bullets[i] == null) {
					p1Bullets[i] = player1.shoot();
					break;
				}
			}
		}

		if (e.getKeyCode() == 76){   
			for (int i = 0; i < p2Bullets.length; i++) {
				if (p2Bullets[i] == null) {
					p2Bullets[i] = player2.shoot();
					break;
				}
			}
		}

		

		repaint();
		
	}














	// called by the timer: move every bullet and remove the ones that left the screen
	public void actionPerformed(ActionEvent e){
		for (int i = 0; i < p1Bullets.length; i++) {
			if (p1Bullets[i] != null) {
				p1Bullets[i].move();
				if (p1Bullets[i].isOffScreen()) {
					p1Bullets[i] = null;
				}
				
			}
		}
		for (int i = 0; i < p2Bullets.length; i++) {
			if (p2Bullets[i] != null) {
				p2Bullets[i].move();
				if (p2Bullets[i].isOffScreen()) {
					p2Bullets[i] = null;
				}
			}
		}
		for (int i = 0; i < asteroid.length; i++) {
			if (asteroid[i] != null) {
				asteroid[i].moveAsteroid();
			}
		}

		// bullets hit asteroids: split it and give the shooter a point
		for (int i = 0; i < asteroid.length; i++) {
			for (int b = 0; b < p1Bullets.length; b++) {
				if (asteroid[i] != null && p1Bullets[b] != null
						&& asteroid[i].contains(p1Bullets[b].getX(), p1Bullets[b].getY())) {
					hitAsteroid(i);
					p1Bullets[b] = null;
					player1.score++;
				}
			}
			for (int b = 0; b < p2Bullets.length; b++) {
				if (asteroid[i] != null && p2Bullets[b] != null
						&& asteroid[i].contains(p2Bullets[b].getX(), p2Bullets[b].getY())) {
					hitAsteroid(i);
					p2Bullets[b] = null;
					player2.score++;
				}
			}
		}

		// asteroids hit players: lose a life and destroy the asteroid
		// (not split, or the pieces would hit the ship again right away)
		for (int i = 0; i < asteroid.length; i++) {
			if (asteroid[i] != null && player1.isTouching(asteroid[i])) {
				player1.loseLife();
				asteroid[i] = null;
			}
			if (asteroid[i] != null && player2.isTouching(asteroid[i])) {
				player2.loseLife();
				asteroid[i] = null;
			}
		}

		// next round when every asteroid is destroyed
		boolean allGone = true;
		for (int i = 0; i < asteroid.length; i++) {
			if (asteroid[i] != null) allGone = false;
		}
		if (allGone) {
			if (round == 4) {
				gameOver = true; // beat the last round
			} else {
				round++;
				summonAsteroids(3 + round * 2); // 7, 9, 11 asteroids
			}
		}

		// game ends if someone runs out of lives or the ships crash
		boolean shipsCollide = player1.x < player2.x + 60 && player1.x + 60 > player2.x
				&& player1.y < player2.y + 60 && player1.y + 60 > player2.y;
		if (player1.getLives() == 0 || player2.getLives() == 0 || shipsCollide) {
			gameOver = true;
		}
		if (gameOver) {
			timer.stop();
		}

		repaint();
	}
	private void addAsteroid(Asteroid a) {
		for (int i = 0; i < asteroid.length; i++) {
			if (asteroid[i] == null) {
				asteroid[i] = a;
				return;
			}
		}
	}

	// split the asteroid at index i into its smaller pieces
	private void hitAsteroid(int i) {
		Asteroid[] pieces = asteroid[i].split();
		asteroid[i] = null;
		for (int p = 0; p < pieces.length; p++) {
			addAsteroid(pieces[p]);
		}
	}



	// You must have method signatures for all methods that are
	// part of an interface.
	public void keyReleased(KeyEvent e){}
	public void keyTyped(KeyEvent e){}
}
	
