import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Asteroid {


    //Instance Variables
    private int x, y;
    private BufferedImage asteroid;


    // Constructor
    public Asteroid(int x, int y) {
        // initialize the instance variables
        this.x = x;
        this.y = y;


        //Instantiate the image object 
        try {
            asteroid = ImageIO.read(new File("assets/asteroid.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }


    // draw the obstacle
    public void draw(Graphics g) {
        g.drawImage(asteroid,x, y,null);
    }


    
}
