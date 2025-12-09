package characters.monsters;

/*
monster class for monster characters
*/

import utils.OutputHelper;

public class Monster {
    private String name;
    private int level;
    private int hp;
    private int baseDamage;
    private int baseDefense;
    private int baseDodge;

    //Dynamic attributes (affected by debuffs)
    private int curDefense;
    private int curDodge;

    //Debuff states
    private int burnRounds;   // Fire -> lower defense
    private int chillRounds;  // Ice  -> lower dodge
    private int stunRounds;   // Lightning -> stun

    public Monster(String name, int level, int damage, int defense, int dodgeChance) {
        this.name = name;
        this.level = level;
        this.hp = level * 600;
        this.baseDamage = damage;
        this.baseDefense = defense;
        this.baseDodge = dodgeChance;

        this.curDefense = defense;
        this.curDodge = dodgeChance;
    }

    //Getters
    public String getName() { return name; }
    public int getLevel() { return level; }
    public int getHP() { return hp; }
    public boolean isAlive() { return hp > 0; }
    public int getDefense() { return curDefense; }
    public int getDodge() { return curDodge; }

    public int getBaseDamage() { return baseDamage; }
    public int getBaseDefense() { return baseDefense; }
    public int getBaseDodge() { return baseDodge; }

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp < 0) hp = 0;
    }

    public boolean tryDodge() {
        return Math.random() * 100 < curDodge;
    }

    //display (show debuff effects)
    public void display() {

        String defDebuff = burnRounds > 0 ? RED + " (-30%)" + R : "";
        String dodgeDebuff = chillRounds > 0 ? RED + " (-30%)" + R : "";

        System.out.printf(
            O + "%-12s" + R + " | " +
            Y + "Lvl:%2d" + R + " | " +
            RED + "HP:%4d" + R + " | " +
            O + "DMG:%3d" + R + " | " +
            Y + "DEF:%3d" + R + "%s | " +
            O + "Dodge:%2d%%" + R + "%s%n",
            name, level, hp,
            baseDamage,
            curDefense, defDebuff,
            curDodge, dodgeDebuff
        );
    }

    public int attack() {
        return baseDamage;
    }

    //apply debuffs
    public void applyFireDebuff(int rounds) {
        burnRounds = Math.max(burnRounds, rounds);
        OutputHelper.slowColorPrint(RED + name + "'s defense is reduced!" + R, 12);
        recalcStats();
    }

    public void applyIceDebuff(int rounds) {
        chillRounds = Math.max(chillRounds, rounds);
        OutputHelper.slowColorPrint(O + name + "'s dodge is reduced!" + R, 12);
        recalcStats();
    }

    public void applyStun(int rounds) {
        stunRounds = Math.max(stunRounds, rounds);
        OutputHelper.slowColorPrint(Y + name + " is stunned!" + R, 12);
    }

    public boolean isStunned() {
        return stunRounds > 0;
    }

    // end of turn: decrement and output messages
    public void tickDebuffs() {

        if (burnRounds > 0) {
            burnRounds--;
            if (burnRounds == 0)
                OutputHelper.slowColorPrint(RED + name + "'s defense returns to normal." + R, 10);
        }

        if (chillRounds > 0) {
            chillRounds--;
            if (chillRounds == 0)
                OutputHelper.slowColorPrint(O + name + "'s dodge returns to normal." + R, 10);
        }

        if (stunRounds > 0) {
            stunRounds--;
            if (stunRounds == 0)
                OutputHelper.slowColorPrint(Y + name + " is no longer stunned." + R, 10);
        }

        recalcStats();
    }

    //apply debuffs
    private void recalcStats() {
        curDefense = baseDefense;
        curDodge = baseDodge;

        if (burnRounds > 0)
            curDefense = Math.max(0, (int)(curDefense * 0.7));  // Fire -> -30% defense

        if (chillRounds > 0)
            curDodge = Math.max(0, (int)(curDodge * 0.7));      // Ice -> -30% dodge
    }
}
