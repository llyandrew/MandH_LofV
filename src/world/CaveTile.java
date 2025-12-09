package world;

public class CaveTile extends Tile {
    @Override
    public String symbol() {
        return "C";
    }

    public double getAgilityBonus() {
        return 0.10;
    }
}
