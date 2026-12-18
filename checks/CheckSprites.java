import java.nio.file.Path;
import javax.imageio.ImageIO;

public class CheckSprites {
    public static void main(String[] args) throws Exception {
        String[] names = {"greenspaceship.png", "redspaceship.png", "asteroid.png",
                          "LaserShot3.png", "redLaserShot.png"};
        for (String name : names) {
            Path path = Path.of("assets", name);
            if (ImageIO.read(path.toFile()) == null) {
                throw new IllegalStateException("Cannot decode " + path);
            }
        }
    }
}
