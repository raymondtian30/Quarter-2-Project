import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Player {

    public int x, y, lives, score;
    public int shotsFired = 0; // for the end screen stats

    private final int startingLives;
    private BufferedImage ship;
    private BufferedImage laser;

    // each player keeps their own bullets.
    // the bullets in use are always at the front. it is index 0 to size-1
    private Bullet[] bullets = new Bullet[20];
    private int bulletCount = 0;

    public Player(int x, int y, int lives, String shipImage, String laserImage) {
        this.x = x;
        this.y = y;
        this.lives = lives;
        startingLives = lives;

        try {
            ship = ImageIO.read(new File(shipImage));
            laser = ImageIO.read(new File(laserImage));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // draw the ship and its bullets
    public void draw(Graphics g) {
        g.drawImage(ship, x, y, 60, 60, null); // null because image is already loaded, won't compile without it
        for (int i = 0; i < bulletCount; i++) {
            bullets[i].draw(g);
        }
    }


    // shoot a bullet from the center of the ship (if there is room for one)
    public void shoot() {
        if (bulletCount < bullets.length) {//control to make sure there are no infitine bullets (limited)
        //compares bullets on the screen versus array size. only shoots if there is an empty spot in the array, otherwise doesnt
            bullets[bulletCount] = new Bullet(x + 30, y + 30, laser);
            bulletCount++;
            shotsFired++;
        }
    }

    // move every bullet and remove the ones that left the screen
    
    public void moveBullets() {
        for (int i = bulletCount - 1; i >= 0; i--) {
            bullets[i].move();
            if (bullets[i].isOffScreen()) {
                removeBullet(i);
            }
        }
    }
    //move into shoot

    // true if one of this player's bullets is inside the asteroid (that bullet is removed)
    public boolean bulletHit(Asteroid a) {
        for (int b = 0; b < bulletCount; b++) {
            if (bullets[b].hits(a)) {
                removeBullet(b);
                return true;
            }
        }
        return false;
    }

    // remove bullet i by moving the last bullet into its spot
    private void removeBullet(int i) {
        bulletCount--;
        bullets[i] = bullets[bulletCount]; //bullets[bulletCount-1] is moved to position i. order doesn't matter
    }

    public int getScore(){
        return score;
    }

    public int getLives(){
        return lives;
    }

    // put the ship back at the start with full lives and no bullets, for a new round
    public void reset(int startX, int startY) {
        x = startX;
        y = startY;
        lives = startingLives;
        bulletCount = 0;
    }

    public void loseLife(){
        if (lives > 0){
            lives--;
        } 
    }

    // true if this ship overlaps with any asteroid
    public boolean isTouching(Asteroid a){
        boolean overlapX = x < a.getX() + a.getWidth() && a.getX() < x + 60;
        boolean overlapY = y < a.getY() + a.getWidth() && a.getY() < y + 60;
        return overlapX && overlapY;
    }

    // true if this ship overlaps the other  ship
    public boolean isTouching(Player other){
        boolean overlapX = x < other.x + 60 && other.x < x + 60;
        boolean overlapY = y < other.y + 60 && other.y < y + 60;
        return overlapX && overlapY;
    }

    //prediction checks to see if the ship will move into a wall before actually moving it
    public void move(int dx, int dy) {
        int predictionX = x + dx;
        int predictionY = y + dy;

        if (predictionX > 0 && predictionX + 60 < 1200 && predictionY > 0 && predictionY + 60 < 900) {
            x = predictionX;
            y = predictionY;
        }
    }

}
