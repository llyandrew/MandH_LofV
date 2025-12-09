package characters.heros;

/*
hero base class
*/
  
import items.*;
import items.armor.Armor;
import items.spell.Spell;
import items.weapon.Weapon;
import java.util.ArrayList;
import java.util.List;

public abstract class Hero {

    // ===== Base Attributes =====
    protected String name;
    protected int level;
    protected int hp;
    protected int mp;

    protected int strength;
    protected int dexterity;
    protected int agility;

    protected int gold;
    protected int experience;
    protected int expToLevel = 100;

    protected int maxHP;
    protected int maxMP;

    //inventory and spells data put in here
    protected List<Item> inventory = new ArrayList<>();
    protected List<Spell> spellBook = new ArrayList<>();

    //equipment (fields kept for direct use elsewhere)
    public Weapon mainHand = null;
    public Weapon offHand = null;
    public Armor armor = null;   //single armor slot

    //helper classes
    private final HeroEquipment equipmentHelper;
    private final HeroInventory inventoryHelper;

    public Hero(String name, int mana, int strength, int agility, int dexterity, int gold, int exp) {
        this.name = name;
        this.level = 1;

        this.maxHP = 1000;
        this.maxMP = mana;

        this.hp = maxHP;
        this.mp = maxMP;

        this.strength = strength;
        this.agility = agility;
        this.dexterity = dexterity;

        this.gold = gold;
        this.experience = exp;

        //initialize two helpers
        this.equipmentHelper = new HeroEquipment(this);
        this.inventoryHelper = new HeroInventory(this);
    }

    //getters
    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHP() { return hp; }
    public int getMP() { return mp; }

    //STR will include weapon bonus
    public int getStrength() { return strength + getWeaponDamageBonus(); }
    public int getDexterity() { return dexterity; }
    public int getAgility() { return agility; }

    public int getGold() { return gold; }
    public int getExperience() { return experience; }

    public int getMaxHP() { return maxHP; }
    public int getMaxMP() { return maxMP; }

    public Weapon getMainHand() { return mainHand; }
    public Weapon getOffHand()  { return offHand; }
    public Armor getArmor()     { return armor; }

    //setters
    public void setHP(int hp) { this.hp = Math.max(0, Math.min(hp, maxHP)); }
    public void setMP(int mp) { this.mp = Math.max(0, Math.min(mp, maxMP)); }
    public void addGold(int g) { gold += g; }
    public void deductGold(int g) { gold -= g; }

    //experience & leveling
    public void gainExperience(int exp) {
        experience += exp;
        System.out.println( name + " gained " + exp + " XP!");

        while (experience >= expToLevel) {
            experience -= expToLevel;
            levelUp();
            expToLevel = (int) (expToLevel * 1.2);
        }
    }

    //level up process
    private void levelUp() {
        level++;

        strength += (int) (strength * getStrengthGrowth());
        dexterity += (int) (dexterity * getDexterityGrowth());
        agility  += (int) (agility  * getAgilityGrowth());

        maxHP = (int) (maxHP * 1.2);
        maxMP = (int) (maxMP * 1.2);

        hp = maxHP;
        mp = maxMP;

        System.out.println("\n LEVEL UP! " + name + " is now Lv " + level);
    }

    protected double getStrengthGrowth()  { return 1.2; }
    protected double getDexterityGrowth() { return 1.2; }
    protected double getAgilityGrowth()   { return 1.2; }

    //exp bar
    public String getExpBar() {
        int length = 20;
        double ratio = (double) experience / expToLevel;
        int filled = (int) (ratio * length);

        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < length; i++)
            bar.append(i < filled ? "█" : " ");
        bar.append("] ").append(experience).append("/").append(expToLevel);

        return bar.toString();
    }

    // buffs (potions)
    public void addStrength(int amount)  { strength += amount; }
    public void addAgility(int amount)   { agility += amount; }
    public void addDexterity(int amount) { dexterity += amount; }

    //spells (delegated to HeroInventory)
    public void learnSpell(Spell s) {
        inventoryHelper.learnSpell(s);
    }

    public List<Spell> getSpellBook() {
        return inventoryHelper.getSpellBook();
    }

    //inventory (delegated to HeroInventory)
    public List<Item> getInventory() {
        return inventoryHelper.getInventory();
    }

    public void addItem(Item item) {
        inventoryHelper.addItem(item);
    }

    public void removeItem(Item item) {
        inventoryHelper.removeItem(item);
    }


    //equipment system (delegated to HeroEquipment)
    public void equipWeapon(Weapon w) {
        equipmentHelper.equipWeapon(w);
    }

    public void unequipMainHand() {
        equipmentHelper.unequipMainHand();
    }

    public void unequipOffHand() {
        equipmentHelper.unequipOffHand();
    }

    public void equipArmor(Armor a) {
        equipmentHelper.equipArmor(a);
    }

    public void unequipArmor() {
        equipmentHelper.unequipArmor();
    }

    public int getArmorDefense() {
        return equipmentHelper.getArmorDefense();
    }

    private int getWeaponDamageBonus() {
        return equipmentHelper.getWeaponDamageBonus();
    }

    //display
    public void display() {
        System.out.printf(
            "%-15s | Lv:%2d | HP:%4d/%4d | MP:%4d/%4d | STR:%4d | AGI:%4d | DEX:%4d | Gold:%5d\n",
            name, level, hp, maxHP, mp, maxMP, getStrength(), agility, dexterity, gold
        );

        System.out.println("EXP: " + getExpBar());

        //show equipment
        equipmentHelper.displayEquipment();

        //show spells & potions
        inventoryHelper.displaySpellsAndPotions();

        System.out.println();
    }

    public void displayBasic() {
        System.out.printf(
            "%-15s | Lv:%2d | HP:%4d | MP:%4d | STR:%4d | AGI:%4d | DEX:%4d | Gold:%4d\n",
            name, level, hp, mp, strength, agility, dexterity, gold
        );
    }

    //rest
    public void restoreFullHPMP() {
        hp = maxHP;
        mp = maxMP;
    }
}
