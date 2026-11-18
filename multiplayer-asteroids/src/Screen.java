import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;






public class Screen extends JPanel implements KeyListener{


	
	private Player1 player1;
    private Player2 player2;
	//private Asteroid asteroid;
	


	public Screen(){
                setFocusable(true); 
		setLayout(null);


		player1 = new Player1(400, 400, 3);
        player2 = new Player2(800, 400, 3);
		
	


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


		// draw the player and obstacle
		player1.draw(g);
        player2.draw(g);
		


	} 
	// color the background
	private void drawBackground(Graphics g) {
		g.setColor(Color.BLACK);
		g.fillRect(0, 0, 1200, 900);
	}
	
	public void keyPressed(KeyEvent e){
		
        if (e.getKeyCode() == 87){   
			player1.moveForward();
		}
		
		if (e.getKeyCode() == 83){  
			player1.moveBack();
		}
		if (e.getKeyCode() == 65){   
			player1.rotateLeft();
		}

		if (e.getKeyCode() == 68){   
			player1.rotateRight();
		}
	
		

        
        
        if (e.getKeyCode() == 38){   
			player2.moveForward();
		}
		
		if (e.getKeyCode() == 40){  
			player2.moveBack();
		}
		if (e.getKeyCode() == 37){   
			player2.rotateLeft();
		}

		if (e.getKeyCode() == 39){   
			player2.rotateRight();
		}

		if (e.getKeyCode() == 32){   
			
		}

		if (e.getKeyCode() == 76){   
			//p2
		}

		

		repaint();
		
	}




	// You must have method signatures for all methods that are
	// part of an interface.
	public void keyReleased(KeyEvent e){}
	public void keyTyped(KeyEvent e){}
}
	
