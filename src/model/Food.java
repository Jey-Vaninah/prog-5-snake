package src.model;

import java.util.Random;

public class Food {
    private Position pos;
    private final int height, width;
    private final Random rand = new Random();

    public Food(int h, int w) { height=h; width=w; respawn(); }
    public Position getPos() { return pos; }
    public void respawn() { pos=new Position(rand.nextInt(height-2)+1, rand.nextInt(width-2)+1); }
}
