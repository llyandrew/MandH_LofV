package items.armor;

/*
armor item for heroes
*/

import items.Item;

public class Armor extends Item {

    private int defense;

    private int maxDurability;
    private int durability;

    public Armor(String name, int price, int requiredLevel, int defense) {
        super(name, price, requiredLevel);
        this.defense = defense;

        this.maxDurability = Math.max(10, defense / 10);
        this.durability = maxDurability;
    }

    public int getDefense() { return defense; }

    public int getDurability() { return durability; }
    public int getMaxDurability() { return maxDurability; }

    public boolean loseDurability() {
        durability--;
        return durability > 0;
    }

    @Override
    public String getType() {
        return "Armor";
    }
}
