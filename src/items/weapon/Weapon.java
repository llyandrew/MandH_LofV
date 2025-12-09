package items.weapon;

import items.Item;

public class Weapon extends Item {

    private int damage;
    private int hands;

    private int maxUses;
    private int remainingUses;

    public Weapon(String name, int price, int requiredLevel, int damage, int hands) {
        super(name, price, requiredLevel);
        this.damage = damage;
        this.hands = hands;

        // ⭐ 雙手 30 次，單手 20 次
        if (hands == 2) {
            this.maxUses = 30;
            this.remainingUses = 30;
        } else {
            this.maxUses = 20;
            this.remainingUses = 20;
        }
    }

    public int getDamage() { return damage; }
    public int getHands() { return hands; }

    public int getMaxUses() { return maxUses; }
    public int getRemainingUses() { return remainingUses; }

    /** 使用一次，扣 1 次 */
    public boolean useOnce() {
        if (remainingUses <= 0) return false;
        remainingUses = remainingUses - 1;
        return true;
    }

    @Override
    public String getType() {
        return "Weapon";
    }
}
