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
		;

	


	public Screen(){
                setFocusable(true); 
		setLayout(null);


		player1 = new Player1(400, 400, 3);
        player2 = new Player2(800, 400, 3);

		p1Bullets = new P1Bullet[20];
		p2Bullets = new P2Bullet[20];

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

		


	} 
		public void summonAsteroids(int count){
			for (int i = 0; i < count; i++){
			int x = (int)(Math.random() * 1200);
			int y = (int)(Math.random() * 900);
			double dx = Math.random() * 4 - 2; // -2 to 2
			double dy = Math.random() * 4 - 2;
			asteroid[i] = new Asteroid(x, y, 3, dx, dy);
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
	}

	
	
	public void keyPressed(KeyEvent e){
		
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

		repaint();
	}


	// You must have method signatures for all methods that are
	// part of an interface.
	public void keyReleased(KeyEvent e){}
	public void keyTyped(KeyEvent e){}
}
	
