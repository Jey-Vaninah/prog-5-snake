package snake;

import java.io.IOException;

public class Game {

    private static final int H = 20;
    private static final int W = 40;
    private static final int TICK = 120;

    private Snake snake = new Snake();
    private Food food = new Food(H, W);

    public void start() throws Exception {
        while (snake.isAlive()) {
            handleInput();
            update();
            render();
            Thread.sleep(TICK);
        }

        System.out.println("GAME OVER — SCORE = " + snake.getBody().size());
    }

    private void handleInput() throws IOException {
        if (System.in.available() == 0) return;

        char c = (char) System.in.read();

        switch (c) {
            case 'w' -> snake.changeDirection(Direction.UP);
            case 's' -> snake.changeDirection(Direction.DOWN);
            case 'a' -> snake.changeDirection(Direction.LEFT);
            case 'd' -> snake.changeDirection(Direction.RIGHT);
        }
    }

    private void update() {
        Position newHead = snake.move();

        if (newHead.row <= 0 || newHead.row >= H - 1 ||
                newHead.col <= 0 || newHead.col >= W - 1) {
            snake.die();
        }

        for (Position p : snake.getBody().subList(1, snake.getBody().size())) {
            if (p.row == newHead.row && p.col == newHead.col) {
                snake.die();
            }
        }

        if (newHead.row == food.getPos().row && newHead.col == food.getPos().col) {
            food.respawn();
        } else {
            snake.shrinkTail();
        }
    }

    private void render() {
        StringBuilder sb = new StringBuilder();

        for (int r = 0; r < H; r++) {
            for (int c = 0; c < W; c++) {

                boolean printed = false;

                if (r == food.getPos().row && c == food.getPos().col) {
                    sb.append("*");
                    printed = true;
                }

                for (Position p : snake.getBody()) {
                    if (p.row == r && p.col == c) {
                        sb.append("#");
                        printed = true;
                        break;
                    }
                }

                if (!printed)
                    sb.append((r == 0 || c == 0 || r == H - 1 || c == W - 1) ? "X" : " ");
            }
            sb.append("\n");
        }

        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println(sb.toString());
        System.out.println("Score : " + snake.getBody().size());
    }
}
