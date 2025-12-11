package src.command;

import src.model.Direction;
import src.model.Snake;

public class ChangeDirectionCommand {
    private final Snake snake;
    private final Direction direction;
    public ChangeDirectionCommand(Snake s, Direction d){ snake=s; direction=d; }
    public void execute(){ snake.changeDirection(direction); }
}
