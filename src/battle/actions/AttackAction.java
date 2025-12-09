package battle.actions;

/*
attack action implementation for battles
*/

import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import items.weapon.Weapon;
import java.util.*;
import utils.OutputHelper;

public class AttackAction implements Action {
    private final Random rand = new Random();

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    @Override
    public boolean execute(Hero hero, Party party, List<Monster> monsters) {

        //filter alive monsters
        List<Monster> alive = monsters.stream()
                .filter(Monster::isAlive)
                .toList();

        if (alive.isEmpty()) {
            OutputHelper.slowColorPrint(RED + " There are no monsters left to attack!" + R, 12);
            return true;
        }

        //display monster list
        OutputHelper.slowColorPrint(Y + "\nChoose a monster to attack:" + R, 8);

        for (int i = 0; i < alive.size(); i++) {
            Monster m = alive.get(i);
            System.out.printf(
                    "%s%d.%s %-12s | HP:%4d | DEF:%3d | Dodge:%2d%%%s\n",
                    O, (i + 1), R,
                    m.getName(), m.getHP(), m.getDefense(), m.getDodge(),
                    R
            );
        }

        //player chooses target
        Scanner sc = new Scanner(System.in);
        System.out.print(W + "> " + R);

        int choice;
        try {
            choice = Integer.parseInt(sc.nextLine());
            if (choice < 1 || choice > alive.size()) {
                OutputHelper.slowColorPrint(RED + " Invalid target." + R, 10);
                return false;
            }
        } catch (Exception e) {
            OutputHelper.slowColorPrint(RED + " Invalid input." + R, 10);
            return false;
        }

        Monster target = alive.get(choice - 1);

        //dodge check
        if (target.tryDodge()) {
            OutputHelper.typeWriter(
                    O + target.getName() + " dodged the attack!" + R,
                    15
            );
            handleWeaponUsage(hero);
            return false;
        }

        //calculate damage
        int raw = (int)(hero.getStrength() * 0.6 + rand.nextInt(15));
        int damage = Math.max(0, raw - target.getDefense());
        target.takeDamage(damage);

        //attack message (orange + slow)
        OutputHelper.slowColorPrint(
                O + hero.getName() + " attacks " + target.getName()
                + " for " + damage + " damage!" + R,
                10
        );

        handleWeaponUsage(hero);

        //monster defeated (major event → typewriter + red)
        if (target.getHP() <= 0) {
            OutputHelper.typeWriter(
                    RED + target.getName() + " is defeated!" + R,
                    18
            );
            return true;
        }

        return false;
    }


    //handle weapon usage decrement & break logic
    private void handleWeaponUsage(Hero hero) {

        Weapon main = hero.getMainHand();
        Weapon off  = hero.getOffHand();

        //MAIN HAND uses 1 time
        if (main != null) {
            if (!main.useOnce()) {
                OutputHelper.typeWriter(
                        RED + "Your " + main.getName() + " broke!" + R,
                        15
                );
                hero.unequipMainHand();
            } else {
                OutputHelper.slowColorPrint(
                        O + main.getName() + " uses left: " +
                                main.getRemainingUses() + R,
                        8
                );
            }
        }

        //OFF HAND uses 1 time
        if (off != null) {
            if (!off.useOnce()) {
                OutputHelper.typeWriter(
                        RED + "Your " + off.getName() + " broke!" + R,
                        15
                );
                hero.unequipOffHand();
            } else {
                OutputHelper.slowColorPrint(
                        O + off.getName() + " uses left: " +
                                off.getRemainingUses() + R,
                        8
                );
            }
        }
    }

}
