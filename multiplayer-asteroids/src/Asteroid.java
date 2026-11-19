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


    // Constructor
    public Asteroid(int x, int y) {
        // initialize the instance variables
        
        boolean split = false;
        this.x = x;
        this.y = y;


        //Instantiate the image object 
        try {
            asteroid = ImageIO.read(new File("assets/asteroid.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
    public void moveAsteroid() {

        if (!split) {
            x += dx; // Moves left by 5
        } else {
            // Example behavior when split: move diagonally
            x += dx;
            y += dy;
        }
    }
    public int getSplit(){
        return splitCount;
    }
    public void updateSplit(){
        splitCount += 1;
    }


    // draw the obstacle
    public void draw(Graphics g) {
        g.drawImage(asteroid,x, y,null);
    }


    
}
