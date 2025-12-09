package characters.heros;

/*
inventory management for hero characters
*/

import items.Item;
import items.potion.Potion;
import items.spell.Spell;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import utils.OutputHelper;


// data still stored in Hero.inventory / Hero.spellBook
//only handle hero's bag and spell display logic
class HeroInventory {

    private final Hero owner;

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    HeroInventory(Hero owner) {
        this.owner = owner;
    }

    //Spell related
    void learnSpell(Spell s) {
        owner.spellBook.add(s);
        System.out.println(O + owner.getName() + " learned a new spell: "
                + Y + s.getName() + R);
    }

    List<Spell> getSpellBook() {
        return owner.spellBook;
    }

    // Inventory related
    List<Item> getInventory() {
        return owner.inventory;
    }

    void addItem(Item item) {
        owner.inventory.add(item);
    }

    void removeItem(Item item) {
        owner.inventory.remove(item);
        System.out.println(RED + "Removed: " + O + item.getName() + R);
    }

    // display Spells & Potions (called by Hero.display())
    void displaySpellsAndPotions() {

        //spells
        Map<String, Integer> spellUses = new LinkedHashMap<>();
        for (Spell s : owner.spellBook) {
            if (s.getRemainingUses() > 0) {
                spellUses.merge(s.getName(), s.getRemainingUses(), Integer::sum);
            }
        }

        System.out.println(O + "Spells " + Y + "(" + spellUses.size() + ")" + R + ":");
        if (spellUses.isEmpty()) {
            System.out.println(W + "  - None" + R);
        } else {
            for (var entry : spellUses.entrySet()) {
                System.out.println(
                        Y + "  - " + entry.getKey() +
                        O + "  x" + entry.getValue() + R
                );
            }
        }
        System.out.println();

        //potions
        Map<String, Integer> potionCounts = new LinkedHashMap<>();
        for (Item item : owner.inventory) {
            if (item instanceof Potion) {
                potionCounts.merge(item.getName(), 1, Integer::sum);
            }
        }

        System.out.println(O + "Potions " + Y + "(" + potionCounts.size() + ")" + R + ":");
        if (potionCounts.isEmpty()) {
            System.out.println(W + "  - None" + R);
        } else {
            for (var entry : potionCounts.entrySet()) {
                System.out.println(
                        Y + "  - " + entry.getKey() +
                        O + " ×" + entry.getValue() + R
                );
            }
        }

        System.out.println();
    }
}
