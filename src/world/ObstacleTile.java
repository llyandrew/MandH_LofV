package world;

public class ObstacleTile extends Tile {
    @Override
    public String symbol() {
        return "O";
    }

    @Override
    public boolean isAccessible() {
        return false;
    }
}
