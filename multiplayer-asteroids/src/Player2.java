import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Player2 {

    
   
    public int x, y, lives, score;
    
    private double angle;
    private BufferedImage redShip;

    public Player2(int x, int y, int lives) {
        this.x = x;
        this.y = y;
        this.lives = lives;
        angle = 0;

        try {
            redShip = ImageIO.read(new File("assets/redspaceship.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        
        
        g2.drawImage(redShip, (int)x, (int)y, 60, 60, null);
        
    }

   


    // shoot a bullet from the center of the ship
    public P2Bullet shoot() {
        return new P2Bullet(x + 30, y + 30);
    }

    public int getScore(){
        return(score);
    }

    public int getLives(){
        return lives;
    }

    public void loseLife(){
        if (lives > 0){ 
            lives--;
        }
    }

    // true if this 60x60 ship overlaps the asteroid
    public boolean isTouching(Asteroid a){
        return x < a.getX() + a.getWidth() && x + 60 > a.getX() && y < a.getY() + a.getWidth() && y + 60 > a.getY();
    }

    //prediction checks to see if the ship will move into a wall before actually moving it
    public void moveLeft() {
        int predictionX = x - 5;
        
        
        if (predictionX > 0 && predictionX + 60 < 1200 ) {
            x = predictionX;
            
        }
    }

    public void moveRight() {
        int predictionX = x + 5;
       
        
        if (predictionX > 0 && predictionX + 60 < 1200) {
            x = predictionX;
            
        }
    }

    public void moveForward() {
        
        int predictionY = y - 5;
        
        if (predictionY > 0 && predictionY + 60 < 900) {
            
            y = predictionY;
        }
    }

    public void moveBack() {
        
        int predictionY = y + 5;
        
        if (predictionY > 0 && predictionY + 60 < 900) {
            
            y = predictionY;
        }
    }

    

}