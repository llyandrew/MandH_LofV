package world;

/* Abstract base class for different types of tiles on the game map. */

public abstract class Tile {
    public abstract String symbol();
    public boolean isAccessible() { return true; }
    public boolean isMarket() { return false; }
}

/* 
class CommonTile extends Tile {
    public String symbol() { return "."; }
}

class MarketTile extends Tile {
    public String symbol() { return "M"; }
}

class InaccessibleTile extends Tile {
    public String symbol() { return "X"; }
}
*/