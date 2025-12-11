package src.model;

public class Position {
    public int row, col;
    public Position(int r, int c) { row = r; col = c; }

    public Position move(Direction d) {
        return switch(d) {
            case UP -> new Position(row-1, col);
            case DOWN -> new Position(row+1, col);
            case LEFT -> new Position(row, col-1);
            case RIGHT -> new Position(row, col+1);
        };
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Position p)) return false;
        return row==p.row && col==p.col;
    }

    @Override
    public int hashCode() { return row*31 + col; }
}
