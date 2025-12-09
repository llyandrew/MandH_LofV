package battle.actions;

/*
escape action allowing heroes to flee from battle
*/

import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import java.util.*;

public class EscapeAction implements Action {
    private final Random rand = new Random();

    @Override
    public boolean execute(Hero hero, Party party, List<Monster> monsters) {
        double escapeChance = 0.35 + hero.getAgility() * 0.001;
        escapeChance = Math.min(escapeChance, 0.8);

        if (rand.nextDouble() < escapeChance) {
            System.out.println( hero.getName() + " successfully escaped!");
            System.out.println("The party flees to safety!");
            return true; //tell BattleManager that battle is over
        } else {
            System.out.println("Escape failed!");
            return false;
        }
    }
}
