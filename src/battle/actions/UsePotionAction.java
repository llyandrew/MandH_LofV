package battle.actions;

/*
potion usage action allowing heroes to use potions during battle
*/

import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import items.Item;
import items.potion.Potion;
import java.util.*;
import utils.OutputHelper;

public class UsePotionAction implements Action {

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;
    private static final String G   = OutputHelper.GREEN;

    @Override
    public boolean execute(Hero hero, Party party, List<Monster> monsters) {

        while (true) {

            List<Item> inventory = hero.getInventory();

            //No items
            if (inventory.isEmpty()) {
                OutputHelper.slowColorPrint(RED + " Your inventory is empty!" + R, 10);
                return false;
            }

            //filter potions
            List<Potion> potions = inventory.stream()
                    .filter(item -> item instanceof Potion)
                    .map(item -> (Potion) item)
                    .toList();

            if (potions.isEmpty()) {
                OutputHelper.slowColorPrint(RED + " You have no potions to use!" + R, 10);
                return false;
            }

            //display potion list
            OutputHelper.slowColorPrint(O + "\n Available Potions:" + R, 10);

            for (int i = 0; i < potions.size(); i++) {
                Potion p = potions.get(i);
                System.out.printf(
                    "%s%d.%s %-15s | %s+%d %s%s | Lv:%d%s\n",
                    Y, (i + 1), R, p.getName(), G, p.getValue(), p.getAffectedAttribute(), R, p.getRequiredLevel(), R
                );
            }

            //player chooses potion
            Scanner sc = new Scanner(System.in);
            System.out.print(Y + "Choose potion (0 to cancel): " + R);

            int choice;
            try {
                choice = Integer.parseInt(sc.nextLine());
                if (choice == 0) return false;
                if (choice < 1 || choice > potions.size()) {
                    OutputHelper.slowColorPrint(RED + " Invalid choice, try again." + R, 10);
                    continue;
                }
            } catch (Exception e) {
                OutputHelper.slowColorPrint(RED + " Invalid input, try again." + R, 10);
                continue;
            }

            Potion potion = potions.get(choice - 1);

            //apply potion effects
            applyPotion(hero, potion);

            //remove item
            hero.removeItem(potion);

            return false; //Using a potion does not end the hero's turn
        }
    }

    //apply potion effects with color and atmosphere
    private void applyPotion(Hero hero, Potion p) {

        String attr = p.getAffectedAttribute().toLowerCase();
        int val = p.getValue();

        OutputHelper.slowColorPrint(
            O + hero.getName() + " uses " + p.getName() + "..." + R, 
            15
        );

        //apply effects based on affected attribute
        switch (attr) {

            case "health" -> {
                hero.setHP(hero.getHP() + val);
                OutputHelper.typeWriter(G + " HP +" + val + R, 12);
            }

            case "mana" -> {
                hero.setMP(hero.getMP() + val);
                OutputHelper.typeWriter(O + " MP +" + val + R, 12);
            }

            case "strength" -> {
                hero.addStrength(val);
                OutputHelper.typeWriter(Y + " STR +" + val + R, 12);
            }

            case "dexterity" -> {
                hero.addDexterity(val);
                OutputHelper.typeWriter(Y + " DEX +" + val + R, 12);
            }

            case "agility" -> {
                hero.addAgility(val);
                OutputHelper.typeWriter(Y + " AGI +" + val + R, 12);
            }

            //all power up
            case "health/mana/strength/agility", "all", "health/mana/strength/dexterity/defense/agility" -> {

                hero.setHP(hero.getMaxHP());
                hero.setMP(hero.getMaxMP());
                hero.addStrength(val);
                hero.addAgility(val);
                hero.addDexterity(val);

                OutputHelper.typeWriter(O + "All stats boosted by +" + val + "!" + R, 15);
                OutputHelper.typeWriter(G + "HP / MP fully restored!" + R, 12);
            }

            default -> {
                OutputHelper.typeWriter(W + "The potion has no noticeable effect..." + R,10);
            }
        }
        OutputHelper.slowColorPrint(O + " Potion applied!" + R, 10);
    }
}
