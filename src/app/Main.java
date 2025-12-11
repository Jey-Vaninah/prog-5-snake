package src.app;

import src.game.Game;
import src.game.GameFactory;

public class Main {
    public static void main(String[] args) throws Exception {
        Game game = GameFactory.createGame();
        game.start();
    }
}
