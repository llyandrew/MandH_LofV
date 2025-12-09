package world;

public class BushTile extends Tile {
    @Override
    public String symbol() {
        return "B"; 
    }
    
    public double getDexterityBonus() {
        return 0.10; // 10% bonus
    }
}
