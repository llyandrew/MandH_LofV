package world;

public class NexusTile extends Tile {
    @Override
    public String symbol() {
        return "N";
    }

    @Override
    public boolean isMarket() {
        return true; // Hero Nexus acts as market
    }
}
