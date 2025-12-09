package battle;

/*
battle manager handles the flow of battle between heroes and monsters
*/

import battle.actions.*;
import battle.generators.*;
import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import items.armor.Armor;
import java.util.*;
import utils.OutputHelper;

public class BattleManager {

    private Party party;
    private List<Monster> monsters;
    private boolean battleEnded = false;

    //1: Attack, 2: Spell, 3: Potion, 4: Run
    private final List<Action> actions = List.of(
            new AttackAction(),
            new CastSpellAction(),
            new UsePotionAction(),
            new EscapeAction()
    );

    private final Random rand = new Random();

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    public BattleManager(Party party, List<Monster> monsters) {
        this.party = party;
        this.monsters = monsters;
    }

    //hero phase
    public boolean heroPhase(Scanner sc) {

        for (Hero hero : party.getHeroes()) {
            if (hero.getHP() <= 0) continue;  //skip dead heroes

            while (true) {
                
                OutputHelper.slowColorPrint("\n" + Y + "> " + hero.getName() + "'s turn!" + R, 10);

                displayEnemies();

                System.out.println(Y + "1. Attack"       + R);
                System.out.println(Y + "2. Cast Spell"   + R);
                System.out.println(Y + "3. Use Potion"   + R);
                System.out.println(Y + "4. Run"          + R);
                System.out.println(O + "I. Show Information" + R);
                System.out.print(W + "> " + R);

                String input = sc.nextLine().trim();

                if (input.equalsIgnoreCase("I")) {
                    System.out.println();
                    OutputHelper.slowColorPrint(Y + "=== Party Information ===" + R, 5);
                    party.displayParty();

                    OutputHelper.slowColorPrint(Y + "\n=== Enemy Information ===" + R, 5);
                    displayEnemies();

                    System.out.println(W + "(Press Enter to continue)" + R);
                    sc.nextLine();
                    continue;
                }

                int idx = switch (input) {
                    case "1" -> 0;
                    case "2" -> 1;
                    case "3" -> 2;
                    case "4" -> 3;
                    default -> -1;
                };

                if (idx < 0 || idx >= actions.size()) {
                    OutputHelper.slowColorPrint(RED + " Invalid choice." + R, 10);
                    continue;
                }

                boolean result = actions.get(idx).execute(hero, party, monsters);

                //MP insufficient or no potion → do not consume action (reselect)
                if (!result && (actions.get(idx) instanceof CastSpellAction || actions.get(idx) instanceof UsePotionAction)) {
                    OutputHelper.slowColorPrint(O + " Action cancelled. Choose again." + R, 10);
                    continue;
                }

                //escape success
                if (result && actions.get(idx) instanceof EscapeAction) {
                    OutputHelper.typeWriter(O + "You escaped!" + R,15);
                    battleEnded = true;
                    return true;
                }

                //this hero's turn ends
                break;
            }

            if (isBattleOver()) return true;
        }

        return false;
    }

    //monster phase
    public void monsterPhase() {
        for (Monster m : monsters) {
            if (!m.isAlive()) continue;

            //stunned
            if (m.isStunned()) {
                OutputHelper.typeWriter(O + m.getName() + " is stunned and skips its turn!" + R,12);
                m.tickDebuffs();
                continue;
            }

            //choose target
            Hero target = getRandomHero();
            if (target == null) return;

            int raw = m.attack();

            //armor damage reduction
            int armorBlock = target.getArmorDefense();
            int damage = Math.max(0, raw - armorBlock);

            //apply damage
            target.setHP(target.getHP() - damage);

            //monster attack (important event → verbatim output, red color)
            String hitMsg = RED + m.getName() + " hits " + target.getName() + " for " + damage + " damage! " + "(Raw:" + raw + " - Armor:" + armorBlock + ")" + R;
            OutputHelper.typeWriter(hitMsg, 15);

            //armor durability handling
            Armor armor = target.getArmor();
            if (armor != null) {

                boolean ok = armor.loseDurability();

                if (!ok) {
                    // durability reached 0（very important event → verbatim + red）
                    OutputHelper.typeWriter( RED + target.getName() + "'s armor " + armor.getName() + " broke into pieces!" + R, 20);
                    target.unequipArmor();
                } 
                
                else {
                    // durability hint, print one line slowly in orange
                    OutputHelper.slowColorPrint(Y + armor.getName() + " durability left: " + armor.getDurability() + "/" + armor.getMaxDurability() + R,8);
                }
            }

            //update monster debuffs
            m.tickDebuffs();
        }
    }

    //mp regenerateion for all heroes
    public void regenerateMana() {
        for (Hero hero : party.getHeroes()) {
            if (hero.getHP() <= 0) continue;

            int regen = (int) (hero.getMaxMP() * 0.3);
            int before = hero.getMP();

            hero.setMP(hero.getMP() + regen);

            //mp regeneration
            OutputHelper.slowColorPrint(Y + hero.getName() + " recovered " + (hero.getMP() - before) + " MP." + R, 8);
        }
        System.out.println();
    }

    //check battle end
    public boolean isBattleOver() {
        boolean allMonstersDead = monsters.stream().noneMatch(Monster::isAlive);
        boolean allHeroesDead   = party.getHeroes().stream().noneMatch(h -> h.getHP() > 0);
        return allMonstersDead || allHeroesDead || battleEnded;
    }

    //resolve outcome
    public void resolveOutcome() {
        if (battleEnded) {
            //escape outcome
            OutputHelper.typeWriter(O + "You escaped the battle. No rewards gained." + R,18);
            RewardManager.giveNoRewards(party);
            return;
        }

        if (party.isAlive()) {
            //victory
            OutputHelper.typeWriter(Y + "Victory!" + R,20);
            RewardManager.giveRewards(party);
        } 
        
        else {
            //all dead (go to GameOver screen)
            boolean restart = game.GameOver.show();
            if (restart) {
                new game.HeroesVsMonstersGame().start();
            }
            System.exit(0);
        }
    }

    //utility
    private Hero getRandomHero() {
        List<Hero> alive = party.getHeroes().stream()
                .filter(h -> h.getHP() > 0)
                .toList();
        if (alive.isEmpty()) return null;
        return alive.get(rand.nextInt(alive.size()));
    }

    //display current state
    public void displayState() {
        party.displayParty();
        displayEnemies();
    }

    //display enemies
    private void displayEnemies() {
        OutputHelper.slowColorPrint("\n" + Y + " Enemies:" + R, 5);
        for (Monster m : monsters) m.display();
    }
}
