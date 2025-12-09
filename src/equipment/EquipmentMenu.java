package equipment;

/*
equipment menu for heroes to manage their equipped items
*/

import characters.heros.Hero;
import items.*;
import items.armor.Armor;
import items.potion.Potion;
import items.spell.Spell;
import items.weapon.Weapon;
import java.util.*;
import utils.InputHelper;
import utils.OutputHelper;

public class EquipmentMenu {

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    public static void open(Hero hero) {

        while (true) {
            System.out.println(
                O + "\n=====  EQUIPMENT MENU — " + 
                Y + hero.getName() + 
                O + " =====" + R
            );

            System.out.println(Y + "1." + R + " View Equipped Items");
            System.out.println(Y + "2." + R + " Equip Weapon");
            System.out.println(Y + "3." + R + " Unequip Weapon");
            System.out.println(Y + "4." + R + " Equip Armor");
            System.out.println(Y + "5." + R + " Unequip Armor");
            System.out.println(Y + "6." + R + " Exit Equipment Menu");

            int choice = InputHelper.getIntInRange(Y + "Choose option: " + R, 1, 6);

            switch (choice) {
                case 1 -> showEquipped(hero);
                case 2 -> equipWeapon(hero);
                case 3 -> unequipWeapon(hero);
                case 4 -> equipArmor(hero);
                case 5 -> unequipArmor(hero);
                case 6 -> {
                    System.out.println(O + "Leaving equipment menu..." + R);
                    return;
                }
            }
        }
    }

    // 1. View Equipped Items
    private static void showEquipped(Hero hero) {

        System.out.println(
            O + "\n===== Equipped Items for " + 
            Y + hero.getName() + 
            O + " =====" + R
        );

        //weapons
        System.out.println(O + "Weapons:" + R);

        if (hero.getMainHand() == null && hero.getOffHand() == null) {
            System.out.println(W + "  - None" + R);
        } else {

            if (hero.getMainHand() != null) {
                Weapon w = hero.getMainHand();
                System.out.println("  " + Y + "- Main Hand: " + O + w.getName() + R + " (Uses " + Y + w.getRemainingUses() + "/" + w.getMaxUses() + R + ")");
            }

            if (hero.getOffHand() != null) {
                Weapon w = hero.getOffHand();
                System.out.println("  " + Y + "- Off Hand : " + O + w.getName() + R + " (Uses " + Y + w.getRemainingUses() + "/" + w.getMaxUses() + R + ")");
            }
        }

        //armor
        System.out.println(O + "\nArmor:" + R);

        if (hero.getArmor() == null) {
            System.out.println(W + "  - None" + R);
        } else {
            Armor a = hero.getArmor();
            System.out.println("  - " + O + a.getName() + R + " | DEF:" + Y + a.getDefense() + R + " | Dur:" + Y + a.getDurability() + "/" + a.getMaxDurability() + R);
        }

        //spells
        Map<String, Integer> spellMap = new LinkedHashMap<>();
        for (Spell s : hero.getSpellBook()) {
            if (s.getRemainingUses() > 0)
                spellMap.merge(s.getName(), s.getRemainingUses(), Integer::sum);
        }

        System.out.println(O + "\nSpells (" + Y + spellMap.size() + O + "):" + R);

        if (spellMap.isEmpty()) {
            System.out.println(W + "  - None" + R);
        } else {
            for (var e : spellMap.entrySet()) {
                System.out.println(  "  - " + O + e.getKey() + R + " x" + Y + e.getValue() + R);
            }
        }

        //potions
        Map<String, Integer> potionMap = new LinkedHashMap<>();
        for (Item item : hero.getInventory()) {
            if (item instanceof Potion)
                potionMap.merge(item.getName(), 1, Integer::sum);
        }

        System.out.println(O + "\nPotions (" + Y + potionMap.size() + O + "):" + R);

        if (potionMap.isEmpty()) {
            System.out.println(W + "  - None" + R);
        } else {
            for (var e : potionMap.entrySet()) {
                System.out.println("  - " + O + e.getKey() + R + " ×" + Y + e.getValue() + R);
            }
        }

        System.out.println();
    }

    // 2. Equip Weapon
    private static void equipWeapon(Hero hero) {

        List<Item> inv = hero.getInventory();
        List<Weapon> weapons = inv.stream()
                .filter(i -> i instanceof Weapon)
                .map(i -> (Weapon)i)
                .toList();

        if (weapons.isEmpty()) {
            System.out.println(RED + "You have no weapons in your inventory." + R);
            return;
        }

        System.out.println(O + "\n Available Weapons:" + R);

        for (int i = 0; i < weapons.size(); i++) {
            Weapon w = weapons.get(i);

            System.out.printf(
                Y + "%d." + R + " %-15s | DMG:%s%4d%s | Hands:%d | Uses:%s%2d%s/%2d\n",
                i + 1, O + w.getName() + R, Y, w.getDamage(), R, w.getHands(), Y, w.getRemainingUses(), R, w.getMaxUses());
        }

        int c = InputHelper.getIntInRange(Y + "Choose weapon to equip (0 = cancel): " + R, 0, weapons.size());

        if (c == 0) return;

        Weapon w = weapons.get(c - 1);

        hero.getInventory().remove(w);
        hero.equipWeapon(w);
    }

    // 3. Unequip Weapon
    private static void unequipWeapon(Hero hero) {

        if (hero.getMainHand() == null && hero.getOffHand() == null) {
            System.out.println(RED + "No weapons equipped." + R);
            return;
        }

        System.out.println("\n" + O + "Which weapon do you want to unequip?" + R);
        System.out.println(Y + "1." + R + " Main Hand");
        System.out.println(Y + "2." + R + " Off Hand");
        System.out.println(Y + "3." + R + " Cancel");

        int c = InputHelper.getIntInRange(Y + "Choose: " + R, 1, 3);

        switch (c) {
            case 1 -> {
                if (hero.getMainHand() != null) {
                    System.out.println("🗡 Unequipped: " + O + hero.getMainHand().getName() + R);
                    hero.getInventory().add(hero.getMainHand());
                    hero.mainHand = null;
                } else {
                    System.out.println(RED + "No weapon in main hand." + R);
                }
            }

            case 2 -> {
                if (hero.getOffHand() != null) {
                    System.out.println("🗡 Unequipped: " + O + hero.getOffHand().getName() + R);
                    hero.getInventory().add(hero.getOffHand());
                    hero.offHand = null;
                } else {
                    System.out.println(RED + "No weapon in off hand." + R);
                }
            }
        }
    }

    // 4. equip Armor
    private static void equipArmor(Hero hero) {

        List<Item> inv = hero.getInventory();
        List<Armor> armors = inv.stream()
                .filter(i -> i instanceof Armor)
                .map(i -> (Armor)i)
                .toList();

        if (armors.isEmpty()) {
            System.out.println(RED + "You have no armor in your inventory." + R);
            return;
        }

        System.out.println(O + "\nAvailable Armor:" + R);

        for (int i = 0; i < armors.size(); i++) {
            Armor a = armors.get(i);

            System.out.printf(
                Y + "%d." + R + " %-15s | DEF:%s%4d%s | Dur:%s%2d%s/%2d | Lv:%d\n",
                i + 1, O + a.getName() + R, Y, a.getDefense(), R, Y, a.getDurability(), R, a.getMaxDurability(), a.getRequiredLevel());
        }

        int c = InputHelper.getIntInRange(
            Y + "Choose armor to equip (0 = cancel): " + R, 0, armors.size()
        );

        if (c == 0) return;

        Armor a = armors.get(c - 1);

        hero.getInventory().remove(a);
        hero.equipArmor(a);
    }

    // 5. unequip Armor
    private static void unequipArmor(Hero hero) {

        if (hero.getArmor() == null) {
            System.out.println(RED + "No armor equipped." + R);
            return;
        }

        hero.unequipArmor();
    }
}
