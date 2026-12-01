import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class P2Bullet {


    //Instance Variables
    private int x, y;
    private BufferedImage laser;


    // Constructor: starts at (x, y)
    public P2Bullet(int x, int y) {
        this.x = x;
        this.y = y;

        try {
            laser = ImageIO.read(new File("assets/redLaserShot.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    // move the bullet 10 pixels straight up
    public void move() {
        y -= 5;
    }


    // true once the bullet has left the 1200x900 window
    public boolean isOffScreen() {
        return x < 0 || x > 1200 || y < 0 || y > 900;
    }


    // draw the bullet as a dot
    public void draw(Graphics g) {
        g.drawImage(laser, x-25, y+5, 20, 20, null);
        g.drawImage(laser, x+5, y+5, 20, 20, null);
    }
    //getters 
    public int getX() { 
        return x; 
    }
    public int getY() { 
        return y; 
    }

}
