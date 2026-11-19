import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Asteroid {

    //create a split boolean to indicate whether a asteroid is split, and track how many times it has been split
    //Instance Variables
    private int x, y;
    private BufferedImage asteroid;
    private boolean split;
    private int splitCount; //use this variable in methods to check how many splits, and update splits
    private int dx,dy;


    private int size; // 3 = large, 2 = medium, 1 = small

    // Constructor: position, size, and the direction it moves
    public Asteroid(int x, int y, int size, int dx, int dy) {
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
       
        if (!split) {
            y += dx; // Moves down by 5
        } else {
            // Example behavior when split: move diagonally
            x += dx;
            y += dy;
        }
    }
    public int getSplit(){
        return splitCount;
    }
    private int randomSpeed() {
        int speed = 0;
        while (speed == 0) {
            speed = (int)(Math.random() * 7) - 3;
        }
        return speed;
    }
    
    public Asteroid[] split() {
        if (size <= 1) {
            return new Asteroid[0];
        }

        Asteroid[] pieces = new Asteroid[2];
        pieces[0] = new Asteroid(x, y, size - 1, randomSpeed(), randomSpeed());
        pieces[1] = new Asteroid(x, y, size - 1, randomSpeed(), randomSpeed());
        return pieces;
    }
    
    // draw the obstacle
    public void draw(Graphics g) {
        //add something here to make size increment less as the object becomes smaller
        g.drawImage(asteroid, x, y, size * 30, size * 30, null);
    }


    
}
