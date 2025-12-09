package battle.actions;

/*
spell casting action for heroes during battle
*/

import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import items.spell.Spell;
import java.util.*;
import utils.OutputHelper;

public class CastSpellAction implements Action {

    private final Random rand = new Random();

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    //show spell list, let player choose spell, target monster, execute spell effects
    private static class SpellSummary {
        String name;
        String type;
        int damage;
        int manaCost;
        int requiredLevel;
        int totalUses;

        SpellSummary(Spell s) {
            this.name = s.getName();
            this.type = s.getType();
            this.damage = s.getDamage();
            this.manaCost = s.getManaCost();
            this.requiredLevel = s.getRequiredLevel();
            this.totalUses = s.getRemainingUses();
        }

        void addUses(int more) {
            this.totalUses += more;
        }
    }

    @Override
    public boolean execute(Hero hero, Party party, List<Monster> monsters) {

        while (true) {

            List<Spell> all = hero.getSpellBook();
            if (all.isEmpty()) {
                OutputHelper.slowColorPrint(RED + "You haven't learned any spells yet!" + R, 12);
                return false;
            }

            //merge same-name spells (only show usable ones)
            Map<String, SpellSummary> merged = new LinkedHashMap<>();
            for (Spell s : all) {
                if (s.getRemainingUses() <= 0) continue;

                merged.compute(s.getName(), (k, v) -> {
                    if (v == null) return new SpellSummary(s);
                    v.addUses(s.getRemainingUses());
                    return v;
                });
            }

            if (merged.isEmpty()) {
                OutputHelper.slowColorPrint(RED + "You have no usable spells left!" + R, 15);
                return false;
            }

            List<SpellSummary> menuList = new ArrayList<>(merged.values());

            //display merged spell list
            OutputHelper.slowColorPrint(Y + "\nLearned Spells:" + R, 8);

            for (int i = 0; i < menuList.size(); i++) {
                SpellSummary s = menuList.get(i);
                System.out.printf(
                    "%s%d.%s %-15s | %-10s | MP:%3d | DMG:%3d | Uses:%2d | Lv:%2d%s%n",
                    O, (i + 1), R, s.name, s.type, s.manaCost, s.damage, s.totalUses, s.requiredLevel, R
                );
            }

            //player chooses spell
            Scanner sc = new Scanner(System.in);
            System.out.print(W + "Choose spell (0 to cancel): " + R);

            int spellChoice;
            try {
                spellChoice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                OutputHelper.slowColorPrint(RED + "Invalid input!" + R, 12);
                continue;
            }

            if (spellChoice == 0) return false;

            if (spellChoice < 1 || spellChoice > menuList.size()) {
                OutputHelper.slowColorPrint(RED + "Invalid spell." + R, 12);
                continue;
            }

            SpellSummary chosenSummary = menuList.get(spellChoice - 1);
            String chosenName = chosenSummary.name;

            //Find the actual spell object to cast
            Spell spell = null;
            for (Spell s : all) {
                if (s.getName().equals(chosenName) && s.getRemainingUses() > 0) {
                    spell = s;
                    break;
                }
            }

            if (spell == null) {
                OutputHelper.slowColorPrint(RED + "You cannot use this spell anymore." + R, 12);
                continue;
            }

            //MP check
            if (hero.getMP() < spell.getManaCost()) {
                OutputHelper.slowColorPrint(RED + "Not enough MP!" + R, 12);
                continue;
            }

            //Choose target
            List<Monster> alive = monsters.stream().filter(Monster::isAlive).toList();
            if (alive.isEmpty()) {
                OutputHelper.slowColorPrint(RED + "There are no monsters left to attack!" + R, 12);
                return true;
            }

            OutputHelper.slowColorPrint(Y + "\nChoose target:" + R, 10);

            for (int i = 0; i < alive.size(); i++) {
                Monster m = alive.get(i);
                System.out.printf(
                        "%s%d.%s %-12s | HP:%3d | DEF:%2d | Dodge:%2d%%%s%n",
                        O, (i + 1), R, m.getName(), m.getHP(), m.getDefense(), m.getDodge(),R
                );
            }

            System.out.print(W + "> " + R);

            //player chooses target monster
            int targetChoice;
            try {
                targetChoice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                OutputHelper.slowColorPrint(RED + "Invalid target." + R, 12);   //invalid input
                continue;
            }

            if (targetChoice < 1 || targetChoice > alive.size()) {
                OutputHelper.slowColorPrint(RED + "Invalid target." + R, 12);
                continue;
            }

            Monster target = alive.get(targetChoice - 1);

            //minus MP
            hero.setMP(hero.getMP() - spell.getManaCost());
            OutputHelper.slowColorPrint(
                    O + "MP left: " + hero.getMP() + R,
                    10
            );

            //calculate damage
            int damage = spell.getDamage() + hero.getDexterity() / 10 + rand.nextInt(10);
            target.takeDamage(damage);

            //apply special effects (major event → typewriter)
            switch (spell.getType().toLowerCase()) {
                case "fire" -> {
                    target.applyFireDebuff(3);
                    OutputHelper.typeWriter(
                            O + "The flames weaken " + target.getName() + "'s DEF!" + R,
                            15
                    );
                }
                case "ice" -> {
                    target.applyIceDebuff(3);
                    OutputHelper.typeWriter(
                            O + "A chilling frost reduces " + target.getName() + "'s DMG!" + R,
                            15
                    );
                }
                case "lightning" -> {
                    target.applyStun(1);
                    OutputHelper.typeWriter(
                            O + "Lightning shocks " + target.getName() + ", stunning it!" + R,
                            15
                    );
                }
            }

            OutputHelper.slowColorPrint(
                    O + hero.getName() + " casts " + spell.getName() +
                    " dealing " + damage + " damage!" + R,
                    12
            );

            //decrement usage count
            if (!spell.useOnce()) {
                OutputHelper.typeWriter(
                        RED + "The spell " + spell.getName() + " is depleted and vanishes!" + R,
                        15
                );
                hero.getSpellBook().remove(spell);
            } else {
                OutputHelper.slowColorPrint(
                        O + "🔮 " + spell.getName() + " uses left: "
                                + spell.getRemainingUses() + "/" + spell.getMaxUses() + R,
                        10
                );
            }

            //check if monster is defeated (major event → typewriter + red)
            if (target.getHP() <= 0) {
                OutputHelper.typeWriter(
                        RED + target.getName() + " is defeated!" + R,
                        18
                );
                return true;
            }

            return true;
        }
    }
}
