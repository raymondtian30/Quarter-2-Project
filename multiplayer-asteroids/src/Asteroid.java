import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Asteroid {

    //Instance Variables
    private double x, y;    // double so the 45 degree angles stay accurate
    private double dx, dy;  // how far it moves each frame
    private BufferedImage asteroid;
    private int size; // 3 = large, 2 = medium, 1 = small

    // Constructor: position, size, and the direction it moves
    public Asteroid(double x, double y, int size, double dx, double dy) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.dx = dx;
        this.dy = dy;

        try {
            asteroid = ImageIO.read(new File("assets/asteroid.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void moveAsteroid() {
        x += dx;
        y += dy;
        if (x > 1200) x = -getWidth();
        if (x < -getWidth()) x = 1200;
        if (y > 900) y = -getWidth();
        if (y < -getWidth()) y = 900;

    }

    // breaks into 2 smaller asteroids that branch off 45 degrees to each side
    // returns an empty array if it is already the smallest size
    public Asteroid[] split() {
        if (size <= 1) {
            return new Asteroid[0];
        }

        // the direction and speed this asteroid is moving
        double angle = Math.atan2(dy,dx);
        double speed = Math.sqrt(dx * dx + dy * dy); 


        // turn 45 degrees each way
        double leftAngle = angle + Math.toRadians(45);
        double rightAngle = angle - Math.toRadians(45);
        //vector drawn from both of these angles resemble a V shape. 

        Asteroid[] pieces = new Asteroid[2];
        pieces[0] = new Asteroid(x, y, size - 1, speed * Math.cos(leftAngle), speed * Math.sin(leftAngle));
        pieces[1] = new Asteroid(x, y, size - 1, speed * Math.cos(rightAngle), speed * Math.sin(rightAngle));
        return pieces;
    }

    //getter methods
    public int getX() { 
        return (int) x;
    }
    public int getY() { 
        return (int) y; 
    }
    public int getSize() { 
        return size; 
    }
    public int getWidth() { 
        return size * 30; 
    }


    // draw the obstacle
    public void draw(Graphics g) {
        g.drawImage(asteroid, (int) x, (int) y, size * 30, size * 30, null);
    }
    //returns true if a point is inside the asteroid
    public boolean contains(int px, int py) {
        //player x and player y
        boolean  insideX = (px >= x) && (px <= x + getWidth());
        boolean  insideY = (py >= y) && (py <= y + getWidth());
    
    return insideX & insideY;
}


}
