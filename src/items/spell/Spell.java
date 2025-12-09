package items.spell;

/*
spell item for heroes
*/

public class Spell {

    private String name;
    private int price;
    private int requiredLevel;
    private int damage;
    private int manaCost;
    private String type;

    private int maxUses;
    private int remainingUses;

    public Spell(String name, int price, int requiredLevel, int damage, int manaCost, String type) {
        this.name = name;
        this.price = price;
        this.requiredLevel = requiredLevel;
        this.damage = damage;
        this.manaCost = manaCost;
        this.type = type;

        //use times
        switch (type.toLowerCase()) {
            case "fire" -> { maxUses = 10; remainingUses = 10; }
            case "ice" -> { maxUses = 12; remainingUses = 12; }
            case "lightning" -> { maxUses = 8; remainingUses = 8; }
            default -> { maxUses = 10; remainingUses = 10; }
        }
    }

    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getRequiredLevel() { return requiredLevel; }
    public int getDamage() { return damage; }
    public int getManaCost() { return manaCost; }
    public String getType() { return type; }

    public int getMaxUses() { return maxUses; }
    public int getRemainingUses() { return remainingUses; }

    //use once if no durability left return false
    public boolean useOnce() {
        if (remainingUses <= 0) {
            return false;
        }
        remainingUses--;
        return remainingUses > 0;
    }
}
