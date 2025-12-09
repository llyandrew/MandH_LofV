package world;

public class KoulouTile extends Tile {
    @Override
    public String symbol() {
        return "K";
    }

    public double getStrengthBonus() {
        return 0.10;
    }
}
