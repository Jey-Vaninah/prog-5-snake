package src.model;

import src.observer.DirectionObserver;
import java.util.*;

public class Snake implements DirectionObserver {
    private Deque<Position> body = new ArrayDeque<>();
    private Direction dir = Direction.RIGHT;
    private boolean alive = true;

    public Snake() {
        body.add(new Position(10,10));
        body.add(new Position(10,9));
        body.add(new Position(10,8));
    }

    public List<Position> getBody(){ return new ArrayList<>(body); }
    public boolean isAlive(){ return alive; }

    public void changeDirection(Direction d){
        if((dir==Direction.UP && d==Direction.DOWN) ||
                (dir==Direction.DOWN && d==Direction.UP) ||
                (dir==Direction.LEFT && d==Direction.RIGHT) ||
                (dir==Direction.RIGHT && d==Direction.LEFT)) return;
        dir=d;
    }

    @Override
    public void onDirection(Direction d){ changeDirection(d); }

    public Position move(){
        Position head = body.peekFirst().move(dir);
        body.addFirst(head);
        return head;
    }

    public void shrinkTail(){ body.removeLast(); }
    public void die(){ alive=false; }
}
