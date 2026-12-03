import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;


public class Player {

    public int x, y, lives, score;

    private BufferedImage ship;
    private BufferedImage laser;

    // Each player keeps their own bullets.
    // The bullets in use are always at the front. it is index 0 to size-1
    private Bullet[] bullets = new Bullet[20];
    private int bulletCount = 0;

    public Player(int x, int y, int lives, String shipImage, String laserImage) {
        this.x = x;
        this.y = y;
        this.lives = lives;

        try {
            ship = ImageIO.read(new File(shipImage));
            laser = ImageIO.read(new File(laserImage));
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    // draw the ship and its bullets
    public void draw(Graphics g) {
        g.drawImage(ship, x, y, 60, 60, null);
        for (int i = 0; i < bulletCount; i++) {
            bullets[i].draw(g);
        }
    }


    // shoot a bullet from the center of the ship (if there is room for one)
    public void shoot() {
        if (bulletCount < bullets.length) {//control to make sure there are no infitine bullets (limited)
            bullets[bulletCount] = new Bullet(x + 30, y + 30, laser);
            bulletCount++;
        }
    }

    // move every bullet and remove the ones that left the screen
    // (counts backwards because removing moves the last bullet into the empty spot)
    public void moveBullets() {
        for (int i = bulletCount - 1; i >= 0; i--) {
            bullets[i].move();
            if (bullets[i].isOffScreen()) {
                removeBullet(i);
            }
        }
    }

    // true if one of this player's bullets is inside the asteroid (that bullet is removed)
    public boolean bulletHit(Asteroid a) {
        for (int b = 0; b < bulletCount; b++) {
            if (a.contains(bullets[b].getX(), bullets[b].getY())) {
                removeBullet(b);
                return true;
            }
        }
        return false;
    }

    // remove bullet i by moving the last bullet into its spot
    private void removeBullet(int i) {
        bulletCount--;
        bullets[i] = bullets[bulletCount];
    }

    public int getScore(){
        return score;
    }

    public int getLives(){
        return lives;
    }

    public void loseLife(){
        if (lives > 0) lives--;
    }

    // true if this 60x60 ship overlaps the asteroid
    public boolean isTouching(Asteroid a){
        boolean overlapX = x < a.getX() + a.getWidth() && a.getX() < x + 60;
        boolean overlapY = y < a.getY() + a.getWidth() && a.getY() < y + 60;
        return overlapX && overlapY;
    }

    // true if this ship overlaps the other 60x60 ship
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
