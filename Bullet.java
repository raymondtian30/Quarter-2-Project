import java.awt.Graphics;
import java.awt.image.BufferedImage;


public class Bullet {


    //Instance Variables
    private int x, y;
    private BufferedImage laser;


    // Constructor: starts at (x, y) and is drawn with the shooter's laser image
    public Bullet(int x, int y, BufferedImage laser) {
        this.x = x;
        this.y = y;
        this.laser = laser;
    }


    // move the bullet 10 pixels straight up
    public void move() {
        y -= 15;
    }


    // true once the bullet has left the 1200x900 window
    public boolean isOffScreen() {
        return x < 0 || x > 1200 || y < 0 || y > 900;
    }


    // draw two lasers, one on each side of the ship
    public void draw(Graphics g) {
        g.drawImage(laser, x-25, y+5, 20, 20, null);
        g.drawImage(laser, x+5, y+5, 20, 20, null);
    }
    // true if either of the two lasers overlaps the asteroid
    // (uses the same boxes that draw() uses, so what you see is what hits)
    public boolean hits(Asteroid a) {
        return a.overlaps(x - 25, y + 5, 20, 20) || a.overlaps(x + 5, y + 5, 20, 20);
    }

    //getters
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }

}
