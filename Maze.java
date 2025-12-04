import java.util.Iterator;

public class Maze implements Application {
    
    public static final byte WALL = 0;
    public static final byte CORRIDOR = 1;
    public static final byte PATH = 9;
    public static final byte DEAD_END = 2;

    protected byte[][] grid;

    protected Position start, finish;

    public Maze(byte[][] user_grid, Position start, Position finish) {

        grid = new byte[user_grid.length][user_grid[0].length];

        for (int i = 0; i < user_grid.length; i++) {

            for (int j = 0; j < user_grid[i].length; j++) {

                grid[i][j] = user_grid[i][j];

            }

        }

        this.start = start;
        this.finish = finish;

    }



    @Override
    public boolean isOK(Position pos) {
        
        return pos.getRow() >= 0 && pos.getRow() < grid.length &&
               pos.getCol() >= 0 && pos.getCol() < grid[0].length &&
               grid[pos.getRow()][pos.getCol()] == CORRIDOR;

    }

    @Override
    public void markAsPossible(Position pos) {
        
        grid[pos.getRow()][pos.getCol()] = PATH;

    }

    @Override
    public boolean isGoal(Position pos) {
        
        return pos.getRow() == finish.getRow()
                && pos.getCol() == finish.getCol();

    }

    @Override
    public void markAsDeadEnd(Position pos) {
        
        grid[pos.getRow()][pos.getCol()] = DEAD_END;

    }

    @Override
    public String toString(){

        String result = "\n";

        result += start.getRow() + " " + start.getCol() + "\n";
        result += finish.getRow() + " " + finish.getCol() + "\n";

        for (byte[] grid1 : grid) {

            for (int j = 0; j < grid1.length; j++) {

                result += String.valueOf(grid1[j]) + " ";

            }

            result += "\n";
        }

        return result;

    }

    @Override
    public Iterator<Position> iterator(Position pos) {
        
        return new MazeIterator(pos);
    
    }

    public Position getStart() {

        return start;

    }

    public Position getFinish() {

        return finish;

    }

    @SuppressWarnings("ManualArrayToCollectionCopy")
    public byte[][] getGrid() {

        byte[][] gridCopy = new byte[grid.length][grid[0].length];

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[i].length; j++) {

                gridCopy[i][j] = grid[i][j];

            }

        }

        return gridCopy;

    }
    
    protected class MazeIterator implements Iterator<Position> {

    protected static final int MAX_MOVES = 8; // now 8 directions

    protected int row, col, count;

    public MazeIterator(Position pos) {

        row = pos.getRow();
        col = pos.getCol();
        count = 0;
        
    }

    @Override
    public boolean hasNext() {

        return count < MAX_MOVES;

    }

    @Override
    public Position next() {

        Position newPos;

        switch (count++) {

            case 0 -> newPos = new Position(row - 1, col);// North
            case 1 -> newPos = new Position(row, col + 1);// East
            case 2 -> newPos = new Position(row + 1, col);// South
            case 3 -> newPos = new Position(row, col - 1);// West

            case 4 -> newPos = new Position(row - 1, col + 1);// NE
            case 5 -> newPos = new Position(row + 1, col + 1);// SE
            case 6 -> newPos = new Position(row + 1, col - 1);// SW
            case 7 -> newPos = new Position(row - 1, col - 1);// NW

            default -> throw new IllegalStateException("Invalid move index");

        }

        return newPos;

    }

    @Override
    public void remove() {

        throw new UnsupportedOperationException();

    }
}

}
