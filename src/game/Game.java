package src.game;


import src.model.Direction;
import src.model.Food;
import src.model.Position;
import src.model.Snake;

import java.io.IOException;

public class Game {
    private static final int H=20, W=40, TICK=120;
    private final Snake snake = new Snake();
    private final Food food = new Food(H,W);

    public Snake getSnake(){ return snake; }

    public void start() throws Exception {
        while(snake.isAlive()){
            handleInput();
            update();
            render();
            Thread.sleep(TICK);
        }
        System.out.println("GAME OVER — Score: "+snake.getBody().size());
    }

    private void handleInput() throws IOException{
        if(System.in.available()==0) return;
        char c = (char)System.in.read();
        switch(c){
            case 'w' -> snake.changeDirection(Direction.UP);
            case 's' -> snake.changeDirection(Direction.DOWN);
            case 'a' -> snake.changeDirection(Direction.LEFT);
            case 'd' -> snake.changeDirection(Direction.RIGHT);
        }
    }

    private void update(){
        Position head = snake.move();

        if(head.row<=0 || head.row>=H-1 || head.col<=0 || head.col>=W-1)
            snake.die();

        for(Position p: snake.getBody().subList(1, snake.getBody().size()))
            if(p.equals(head)) snake.die();

        if(head.equals(food.getPos())) food.respawn();
        else snake.shrinkTail();
    }

    private void render(){
        StringBuilder sb = new StringBuilder();
        for(int r=0;r<H;r++){
            for(int c=0;c<W;c++){
                boolean printed=false;
                if(r==0||c==0||r==H-1||c==W-1) sb.append('X');
                else if(food.getPos().row==r && food.getPos().col==c) sb.append('*');
                else for(Position p:snake.getBody())
                        if(p.row==r && p.col==c){ sb.append('#'); printed=true; break;}
                if(!printed && sb.length()<(r+1)*W) sb.append(' ');
            }
            sb.append('\n');
        }
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(sb.toString());
        System.out.println("Score: "+snake.getBody().size());
    }
}
