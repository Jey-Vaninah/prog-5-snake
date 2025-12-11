package snake;

import java.util.Random;

public class Food {
    private Position position;
    private final int height, width;

    public Food(int height, int width) {
        this.height = height;
        this.width = width;
        respawn();
    }

    public Position getPos() {
        return position;
    }

    public void respawn() {
        Random r = new Random();
        position = new Position(r.nextInt(height - 2) + 1,
                r.nextInt(width - 2) + 1);
    }
}
