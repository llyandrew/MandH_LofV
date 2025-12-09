package world;

/* InaccessibleTile represents a tile on the game map that cannot be accessed by characters. */

public class InaccessibleTile extends Tile {
    @Override
    public String symbol() { return "X"; }
    @Override
    public boolean isAccessible() { return false; }
}
