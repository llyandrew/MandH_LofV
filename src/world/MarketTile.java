package world;

/* MarketTile represents a tile on the game map that is a market where characters can buy and sell items. */

public class MarketTile extends Tile {
    @Override
    public String symbol() { return "M"; }
    @Override
    public boolean isMarket() { return true; }
}
