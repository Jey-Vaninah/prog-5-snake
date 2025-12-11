package snake;

import java.util.*;

public class Snake {
    private Deque<Position> body = new ArrayDeque<>();
    private Direction direction = Direction.RIGHT;
    private boolean alive = true;

    public Snake() {
        body.add(new Position(10, 10));
        body.add(new Position(10, 9));
        body.add(new Position(10, 8));
    }

    public List<Position> getBody() { return new ArrayList<>(body); }
    public boolean isAlive() { return alive; }

    public void changeDirection(Direction d) {
        // Anti-retour
        if ((direction == Direction.LEFT && d == Direction.RIGHT) ||
                (direction == Direction.RIGHT && d == Direction.LEFT) ||
                (direction == Direction.UP && d == Direction.DOWN) ||
                (direction == Direction.DOWN && d == Direction.UP))
            return;

        direction = d;
    }

    public Position move() {
        Position head = body.peekFirst().move(direction);
        body.addFirst(head);
        return head;
    }

    public void shrinkTail() {
        body.removeLast();
    }

    public void die() {
        alive = false;
    }
}
