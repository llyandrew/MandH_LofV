package battle.actions;

/*
action interface for battle actions like escape, attack, etc.
*/

import characters.heros.Hero;
import characters.heros.Party;
import characters.monsters.Monster;
import java.util.List;

public interface Action {
    boolean execute(Hero hero, Party party, List<Monster> monsters);
}
