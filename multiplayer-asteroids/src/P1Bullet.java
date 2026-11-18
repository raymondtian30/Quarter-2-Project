import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class P1Bullet {


    //Instance Variables
    private int x, y;
    private BufferedImage bullet;


    // Constructor
    public P1Bullet(int x, int y) {
        // initialize the instance variables
        this.x = x;
        this.y = y;


        //Instantiate the image object 
        try {
            bullet = ImageIO.read(new File("LaserShot.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }


    // draw the obstacle
    public void draw(Graphics g) {
        g.drawImage(bullet,x, y,null);
    }

    


    
}
