import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Player1 {

    private int x, y, lives;
    public int P1x, P1y;
    private double angle;
    private BufferedImage greenShip;

    public Player1(int x, int y, int lives) {
        this.x = x;
        this.y = y;
        this.lives = lives;
        angle = 0;

        try {
            greenShip = ImageIO.read(new File("greenspaceship.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void draw(Graphics g) {
        
    

        
    }

    public void rotateLeft() {
        angle -= 5;
    }

    public void rotateRight() {
        angle += 5;
    }

    public void moveUp() {
        if (y > 0) {
            y -= 5;
        }
    }

    public void moveDown() {
        if (y + 120 < 900) {
            y += 5;
        }
    }

    public void moveLeft() {
        if (x - 5 > 0) {
            x -= 5;
        }
    }

    public void moveRight() {
        if (x + 55 < 1200) {
            x += 5;
        }
    }
}