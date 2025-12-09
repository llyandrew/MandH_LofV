package characters.heros;

/*
hero equipment management (weapons / armor)
*/

import items.Item;
import items.armor.Armor;
import items.weapon.Weapon;
import java.util.List;
import utils.OutputHelper;

//data satill put in hero.mainHand / offHand / armor
class HeroEquipment {

    private final Hero owner;

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;

    HeroEquipment(Hero owner) {
        this.owner = owner;
    }

    //read inventory
    private List<Item> getInventory() {
        return owner.inventory;
    }

    //equip weapon
    public void equipWeapon(Weapon w) {

        List<Item> inventory = getInventory();

        //remove the weapon to be equipped from inventory if it was there
        if (inventory.contains(w)) {
            inventory.remove(w);
        }

        //two-handed weapon
        if (w.getHands() == 2) {

            // put original weapons back to inventory
            if (owner.mainHand != null) inventory.add(owner.mainHand);
            if (owner.offHand  != null) inventory.add(owner.offHand);

            owner.mainHand = w;
            owner.offHand  = null;

            OutputHelper.slowColorPrint(
                O + "Equipped 2-handed weapon: " + Y + w.getName() + R,
                12
            );
            return;
        }

        //single-handed weapon

        //main hand empty
        if (owner.mainHand == null) {
            owner.mainHand = w;
            OutputHelper.slowColorPrint(
                O + "Equipped in main hand: " + Y + w.getName() + R,
                12
            );
            return;
        }

        // 2. off hand empty and main hand is single-handed weapon
        if (owner.offHand == null && owner.mainHand.getHands() == 1) {
            owner.offHand = w;
            OutputHelper.slowColorPrint(
                O + "Equipped in off hand: " + Y + w.getName() + R,
                12
            );
            return;
        }

        // 3. all hands occupied
        OutputHelper.slowColorPrint(
            RED + "No free hand to equip this weapon." + R,
            12
        );
        inventory.add(w);
    }

    // unequip weapon (does not automatically return to inventory → user decides)
    public void unequipMainHand() {
        if (owner.mainHand != null) {
            OutputHelper.slowColorPrint(
                O + " Unequipped main hand: " + Y + owner.mainHand.getName() + R,
                10
            );
            owner.mainHand = null;
        } else {
            System.out.println(RED + "No weapon equipped in main hand." + R);
        }
    }

    public void unequipOffHand() {
        if (owner.offHand != null) {
            OutputHelper.slowColorPrint(
                O + " Unequipped off hand: " + Y + owner.offHand.getName() + R,
                10
            );
            owner.offHand = null;
        } else {
            System.out.println(RED + "No weapon equipped in off hand." + R);
        }
    }


    //equip armor
    public void equipArmor(Armor a) {

        List<Item> inventory = getInventory();

        if (owner.armor != null) {
            inventory.add(owner.armor);
        }

        owner.armor = a;

        OutputHelper.slowColorPrint(
            O + "Equipped armor: " + Y + a.getName() + R,
            12
        );
    }

    //unequip armor
    public void unequipArmor() {
        if (owner.armor != null) {
            OutputHelper.slowColorPrint(
                O + "Unequipped armor: " + Y + owner.armor.getName() + R,
                10
            );
            getInventory().add(owner.armor);
            owner.armor = null;
        } else {
            System.out.println(RED + "No armor equipped." + R);
        }
    }

    public int getArmorDefense() {
        return owner.armor == null ? 0 : owner.armor.getDefense();
    }

    // STR bonus calculation
    int getWeaponDamageBonus() {
        if (owner.mainHand != null && owner.mainHand.getHands() == 2) {
            return owner.mainHand.getDamage();
        }

        int bonus = 0;
        if (owner.mainHand != null) bonus += owner.mainHand.getDamage();
        if (owner.offHand  != null) bonus += owner.offHand.getDamage();
        return bonus;
    }

    // display equipment info       called by Hero.display
    void displayEquipment() {

        // Weapon
        if (owner.mainHand != null) {
            System.out.print( O + "Weapon: [Main] " + Y + owner.mainHand.getName() + R + " (" + owner.mainHand.getRemainingUses() + "/" + owner.mainHand.getMaxUses() + ")");
        } else {
            System.out.print(O + "Weapon: " + RED + "None" + R);
        }

        if (owner.offHand != null) {
            System.out.println();
            System.out.print(O + "Weapon: [Off] " + Y + owner.offHand.getName() + R + " (" + owner.offHand.getRemainingUses() + "/" + owner.offHand.getMaxUses() + ")");
        }

        System.out.println();

        // Armor
        System.out.print(O + "Armor: " + R);
        if (owner.armor != null) {
            System.out.println(Y + owner.armor.getName() + R + " (DEF: " + owner.armor.getDefense() + ", DUR: " + owner.armor.getDurability() + "/" + owner.armor.getMaxDurability() + ")");
        } else {
            System.out.println(RED + "None" + R);
        }
    }
}
