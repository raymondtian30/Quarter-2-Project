import java.awt.Color;
import java.awt.Graphics;


public class P1Bullet {


    //Instance Variables
    private double x, y;


    // Constructor: starts at (x, y)
    public P1Bullet(double x, double y) {
        this.x = x;
        this.y = y;
    }


    // move the bullet 10 pixels straight up
    public void move() {
        y -= 10;
    }


    // true once the bullet has left the 1200x900 window
    public boolean isOffScreen() {
        return x < 0 || x > 1200 || y < 0 || y > 900;
    }


    // draw the bullet as a dot
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillOval((int) x - 3, (int) y - 3, 6, 6);
    }
}
