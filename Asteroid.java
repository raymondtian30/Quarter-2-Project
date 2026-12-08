import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Asteroid {

    //Instance Variables
    private double x, y;    
    private double dx, dy;  // how far it moves each frame(change in y, change in x)
    private BufferedImage asteroid;
    private int size; // 3 = large, 2 = medium, 1 = small

    // Constructor for asteroids that tracks coordinantes, size of ast, and its speed in vertical and horizontal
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
        //moving as to boundaries and player speed that was set in the constructor
        x += dx;
        y += dy;
        if (x > 1200){
            x = -getWidth();
        } 
        if (x < -getWidth()){
            x = 1200;
        } 
        if (y > 900){
            y = -getWidth();
        } 
        if (y < -getWidth()) {
            y = 900;
        }
            

    }

    // breaks into 2 smaller asteroids that branch off 45 degrees to each side
    // returns an empty array if it is already the smallest size
    public Asteroid[] split() {
        if (size <= 1) {
            return new Asteroid[0];
        }

        /* 
        basically, we create a vector movement that tracks the movement of the asteroid after it is shot
        atan2 is arctan, but automatically figures out quandrant so no need to account for that
        speed is basically how you would calc magnitude of a normal vector
        */ 

        double angle = Math.atan2(dy,dx);
        double speed = Math.sqrt(dx * dx + dy * dy); 


        // turn 45 degrees each way (reference angle is the angle calculated above)
        int angleShift = (int)(Math.random() * 16) + 45;
        
        double leftAngle = angle + Math.toRadians(angleShift);
        double rightAngle = angle - Math.toRadians(angleShift);
        //generates a random angle between 45 to 60 (different split angles. though same reference angle)
        
        //vector drawn from both of these angles resemble a V shape. (from the original angle)

        Asteroid[] pieces = new Asteroid[2];
        pieces[0] = new Asteroid(x, y, size - 1, speed * Math.cos(leftAngle), speed * Math.sin(leftAngle));
        pieces[1] = new Asteroid(x, y, size - 1, speed * Math.cos(rightAngle), speed * Math.sin(rightAngle));
        //speed * cos and speed * sin basically allow us to turn the speed and angle into vector components for velocity(x is horizontal, y is vertical)
        //cos and sin dictate angular movement, while the speed dictates how far it goes per unit of time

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
    // true if a box (top-left at bx, by, size w x h) overlaps the asteroid
    public boolean overlaps(int bx, int by, int w, int h) {
        boolean overlapX = bx < x + getWidth() && x < bx + w;
        boolean overlapY = by < y + getWidth() && y < by + h;
        return overlapX && overlapY;
    }

}
