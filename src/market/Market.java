package market;

/*
Market menu for buying and selling items for a specific hero.
*/

import characters.heros.Hero;
import characters.heros.Party;
import items.*;
import items.armor.Armor;
import items.potion.Potion;
import items.spell.Spell;
import items.weapon.Weapon;
import java.util.List;
import utils.InputHelper;
import utils.OutputHelper;

public class Market {

    //item lists
    private List<Weapon> weapons = ItemFactory.loadWeapons();
    private List<Armor> armors = ItemFactory.loadArmors();
    private List<Potion> potions = ItemFactory.loadPotions();
    private List<Spell> spells = ItemFactory.loadSpells();

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String G   = OutputHelper.GREEN;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    private Party party;
    private Hero currentHero;

    //main market menu
    public void open(Hero buyer, Party party) {

        this.party = party;
        this.currentHero = buyer;

        System.out.println("\nWelcome to the Market!");

        while (true) {
            System.out.println(O + "\n========================================" + R);
            System.out.println(Y + "Shopping for: " + O + currentHero.getName() + W + " (Lv " + currentHero.getLevel() + ")" + R);
            System.out.println(G + "Gold: " + currentHero.getGold() + R);
            System.out.println(O + "----------------------------------------" + R);

            System.out.println("1. Buy Weapons");
            System.out.println("2. Buy Armor");
            System.out.println("3. Buy Potions");
            System.out.println("4. Buy Spells");
            System.out.println("5. Sell Items");
            System.out.println("6. Change Hero");
            System.out.println("7. Leave Market");

            int choice = InputHelper.getIntInRange(O + "Choose option: " + R, 1, 7);

            switch (choice) {
                case 1 -> buyWeapon();
                case 2 -> buyArmor();
                case 3 -> buyPotion();
                case 4 -> buySpell();
                case 5 -> sellItem();
                case 6 -> changeHero();
                case 7 -> {
                    System.out.println("Leaving the Market...");
                    return;
                }
            }
        }
    }

    //change hero
    private void changeHero() {
        List<Hero> list = party.getHeroes();

        System.out.println(Y + "\nChoose hero:" + R);
        for (int i = 0; i < list.size(); i++) {
            System.out.printf(O + "%d. %s " + W + "(Lv %d)\n" + R, i + 1, list.get(i).getName(), list.get(i).getLevel());        }

        int c = InputHelper.getIntInRange(O + "Select: " + R, 1, list.size());
        currentHero = list.get(c - 1);

        OutputHelper.slowColorPrint(G + "Now shopping for: " + O + currentHero.getName() + R, 10);
    }

    //buy weapon
    private void buyWeapon() {
        OutputHelper.slowColorPrint(Y + "\nWeapons for sale:"+ R, 10);
        displayItemList(weapons);

        System.out.print("Choose weapon number (0 cancel): ");
        int c = InputHelper.getIntAllowZero(weapons.size());
        if (c == 0) return;

        Weapon w = weapons.get(c - 1);
        if (!canBuy(w)) return;   //level and gold check

        currentHero.deductGold(w.getPrice());
        currentHero.addItem(w);

        OutputHelper.slowColorPrint(G + currentHero.getName() + " bought weapon: " + O + w.getName() + R, 10);
    }

    //buy armor
    private void buyArmor() {
        OutputHelper.slowColorPrint(Y + "\nArmor for sale:" + R, 10);
        displayItemList(armors);

        System.out.print("Choose armor number (0 cancel): ");
        int c = InputHelper.getIntAllowZero(armors.size());
        if (c == 0) return;

        Armor a = armors.get(c - 1);
        if (!canBuy(a)) return;

        currentHero.deductGold(a.getPrice());
        currentHero.addItem(a);

        OutputHelper.slowColorPrint(G + currentHero.getName() + " bought armor: " + O + a.getName() + R, 10);
    }

    //buy potion
    private void buyPotion() {
        OutputHelper.slowColorPrint(Y + "\nPotions for sale:" + R, 10);
        displayItemList(potions);

        System.out.print("Choose potion number (0 cancel): ");
        int c = InputHelper.getIntAllowZero(potions.size());
        if (c == 0) return;

        Potion p = potions.get(c - 1);
        if (!canBuy(p)) return;

        currentHero.deductGold(p.getPrice());
        currentHero.addItem(p);

        OutputHelper.slowColorPrint(G + currentHero.getName() + " bought potion: " + O + p.getName() + R, 10);
    }

    //buy spell
    private void buySpell() {
        OutputHelper.slowColorPrint(Y + "\nSpells for sale:" + R, 10);

        //effects description
        System.out.println();
        System.out.println(O + "\nFire Spell: Reduces enemy DEF by 30% for 3 rounds.");
        System.out.println("Ice Spell: Reduces enemy DMG by 25% for 3 rounds.");
        System.out.println("Lightning Spell: Reduces enemy Dodge by 20 for 3 rounds.\n" + R);
        System.out.println();

        displaySpellList();

        System.out.print("Choose spell number (0 cancel): ");
        int c = InputHelper.getIntAllowZero(spells.size());
        if (c == 0) return;

        Spell proto = spells.get(c - 1);

        //level & gold check
        if (currentHero.getLevel() < proto.getRequiredLevel()) {
            System.out.println(RED + "Your level is too low!" + R);
            return;
        }

        if (currentHero.getGold() < proto.getPrice()) {
            System.out.println(RED + "You have not enough gold!" + R);
            return;
        }

        //create new spell instance
        Spell copy = new Spell(proto.getName(), proto.getPrice(), proto.getRequiredLevel(), proto.getDamage(), proto.getManaCost(), proto.getType());

        currentHero.deductGold(proto.getPrice());
        currentHero.learnSpell(copy);

        System.out.println(currentHero.getName() + " learned spell: " + copy.getName());
    }

    //sell item from hero's inventory
    private void sellItem() {
        List<Item> inv = currentHero.getInventory();

        if (inv.isEmpty()) {
            System.out.println(RED + "You have nothing to sell." + R);
            return;
        }

        OutputHelper.slowColorPrint(Y + "\nYour inventory:" + R, 10);
        //display all items with sell price
        for (int i = 0; i < inv.size(); i++) {
            Item it = inv.get(i);
            int sellPrice = it.getPrice() / 2;
            System.out.printf("%d. %-15s | Type:%-8s | %d gold\n",
                    (i + 1), it.getName(), it.getType(), sellPrice);
        }

        System.out.print("Choose item to sell (0 cancel): ");
        int c = InputHelper.getIntAllowZero(inv.size());
        if (c == 0) return;

        Item it = inv.get(c - 1);
        int sellPrice = it.getPrice() / 2;

        currentHero.addGold(sellPrice);
        currentHero.removeItem(it);

        OutputHelper.slowColorPrint(G + "Sold " + O + it.getName() + G + " for " + sellPrice + " gold." + R, 10);    
    }

    //check if hero can buy item
    private boolean canBuy(Item item) {
        if (currentHero.getLevel() < item.getRequiredLevel()) {
            System.out.println(RED + "Level too low!" + R);
            return false;
        }
        if (currentHero.getGold() < item.getPrice()) {
            System.out.println(RED + "Not enough gold!" + R);
            return false;
        }
        return true;
    }

    //display item list
    private void displayItemList(List<? extends Item> list) {
        for (int i = 0; i < list.size(); i++) {

            Item it = list.get(i);

            //weapon formatting
            if (it instanceof Weapon w) {
                System.out.printf(
                    "%d. %-15s | DMG:%4d | Hands:%d | Uses:%2d | Required Lv:%2d | %d gold\n",
                    i + 1, w.getName(), w.getDamage(), w.getHands(), w.getMaxUses(), w.getRequiredLevel(), w.getPrice());
            }
            
            //potion formatting
            else if (it instanceof Potion p) {
                System.out.printf(
                    "%d. %-15s | +%3d %-15s | ReqLv:%2d | %d gold\n",
                    i + 1, p.getName(), p.getValue(), p.getAffectedAttribute(), p.getRequiredLevel(), p.getPrice());
            }

            //armor formatting
            else if (it instanceof Armor a) {
                System.out.printf(
                    "%d. %-15s | DEF:%3d | DUR:%2d | ReqLv:%2d | %d gold\n",
                    i + 1, a.getName(), a.getDefense(), a.getMaxDurability(), a.getRequiredLevel(), a.getPrice());
            }

            //generic item
            else {
                System.out.printf(
                    "%d. %-15s | Required Lv:%2d | %d gold\n",
                    i + 1, it.getName(), it.getRequiredLevel(), it.getPrice());
            }
        }
    }

    //display all spells with stats
    private void displaySpellList() {
        for (int i = 0; i < spells.size(); i++) {
            Spell s = spells.get(i);

            System.out.printf(
                "%d. %-15s | %-10s | DMG:%4d | MP:%3d | Uses:%2d | Lv:%2d | %d gold\n",
                (i + 1), s.getName(), s.getType(), s.getDamage(), s.getManaCost(), s.getRemainingUses(), s.getRequiredLevel(), s.getPrice());
        }
    }

}
