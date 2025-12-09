package items.potion;

/*
potion item for heroes
*/

import items.Item;

public class Potion extends Item {
    private int value;
    private String affectedAttribute; //STR/DEX/AGI/HP/MP

    public Potion(String name, int price, int requiredLevel, int value, String attr) {
        super(name, price, requiredLevel);
        this.value = value;
        this.affectedAttribute = attr;
    }

    public int getValue() { return value; }
    public String getAffectedAttribute() { return affectedAttribute; }

    @Override
    public String getType() {
        return "Potion";
    }
}
