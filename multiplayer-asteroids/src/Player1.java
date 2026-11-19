import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Player1 {

    
   
    public double x, y;
    public int lives;
    private double angle;
    private BufferedImage greenShip;

    public Player1(int x, int y, int lives) {
        this.x = x;
        this.y = y;
        this.lives = lives;
        angle = 0;

        try {
            greenShip = ImageIO.read(new File("assets/greenspaceship.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        
        g2.rotate(Math.toRadians(angle), (int)x + 30, (int)y + 30);
        g2.drawImage(greenShip, (int)x, (int)y, 60, 60, null);
        g2.rotate(-Math.toRadians(angle), (int)x + 30, (int)y + 30);
    }

   


    // shoot a bullet from the center of the ship
    public P1Bullet shoot() {
        return new P1Bullet(x + 30, y + 30);
    }

    public void rotateLeft() {
        angle -= 5;
    }

    public void rotateRight() {
        angle += 5;
    }

    public void moveForward() {
        double predictionX = x + 5 * Math.sin(Math.toRadians(angle));
        double predictionY = y - 5 * Math.cos(Math.toRadians(angle));
        
        if (predictionX > 0 && predictionX + 60 < 1200 && predictionY > 0 && predictionY + 60 < 900) {
            x = predictionX;
            y = predictionY;
        }
    }

    public void moveBack() {
        double predictionX = x - 5 * Math.sin(Math.toRadians(angle));
        double predictionY = y + 5 * Math.cos(Math.toRadians(angle));
        
        if (predictionX > 0 && predictionX + 60 < 1200 && predictionY > 0 && predictionY + 60 < 900) {
            x = predictionX;
            y = predictionY;
        }
    }
    

    

}