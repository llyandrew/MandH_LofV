package battle;

/* 
battle class manages the flow of a battle between the player's party and monsters.
*/

import characters.heros.Party;
import characters.monsters.Monster;
import characters.monsters.MonsterFactory;
import java.util.*;
import utils.OutputHelper;

public class Battle {
    private Party party;
    private List<Monster> monsters;
    private BattleManager manager;
    private final Scanner scanner = new Scanner(System.in);
    private int round = 1;

    public Battle(Party party) {
        this.party = party;
        this.monsters = MonsterFactory.createMonsters(party);
        this.manager = new BattleManager(party, monsters);
    }

    public void start() {
        OutputHelper.slowColorPrint(OutputHelper.YELLOW + "\nBattle Start! Your party encounters " + monsters.size() + " monsters!" + OutputHelper.RESET, 20);
        manager.displayState();

        //fight start banning
        printBattleStart();

        while (!manager.isBattleOver()) {

            System.out.println("\n==========================");
            OutputHelper.slowColorPrint(OutputHelper.YELLOW + "        ROUND " + round + OutputHelper.RESET, 20);
            System.out.println("==========================");
            
            if(round != 1){
                //mana regeneration every new round after the first
                manager.regenerateMana();
            }

            //hero phase
            boolean escaped = manager.heroPhase(scanner);
            if (escaped) break;

            if (manager.isBattleOver()) break;

            //monster phase
            manager.monsterPhase();
            if (manager.isBattleOver()) break;

            round++;
        }

        //post-battle resolution
        manager.resolveOutcome();
    }

    private void printBattleStart() {

        String[] BATTLESTART = {
            OutputHelper.YELLOW + " ________  ________  _________  _________  ___       _______           ________  _________  ________  ________  _________        ___       " + OutputHelper.RESET,
            OutputHelper.YELLOW + "|\\   __  \\|\\   __  \\|\\___   ___\\\\___   ___\\\\  \\     |\\  ___ \\         |\\   ____\\|\\___   ___\\\\   __  \\|\\   __  \\|\\___   ___\\     |\\  \\      " + OutputHelper.RESET,
            OutputHelper.YELLOW + "\\ \\  \\|\\ /\\ \\  \\|\\  \\|___ \\  \\_\\|___ \\  \\_\\ \\  \\    \\ \\   __/|        \\ \\  \\___|\\|___ \\  \\_\\ \\  \\|\\  \\ \\  \\|\\  \\|___ \\  \\_|     \\ \\  \\     " + OutputHelper.RESET,
            OutputHelper.ORANGE + " \\ \\   __  \\ \\   __  \\   \\ \\  \\     \\ \\  \\ \\ \\  \\    \\ \\  \\_|/__       \\ \\_____  \\   \\ \\  \\ \\ \\   __  \\ \\   _  _\\   \\ \\  \\       \\ \\  \\    " + OutputHelper.RESET,
            OutputHelper.ORANGE + "  \\ \\  \\|\\  \\ \\  \\ \\  \\   \\ \\  \\     \\ \\  \\ \\ \\  \\____\\ \\  \\_|\\ \\       \\|____|\\  \\   \\ \\  \\ \\ \\  \\ \\  \\ \\  \\\\  \\|   \\ \\  \\       \\ \\__\\   " + OutputHelper.RESET,
            OutputHelper.RED    + "   \\ \\_______\\ \\__\\ \\__\\   \\ \\__\\     \\ \\__\\ \\ \\_______\\ \\_______\\        ____\\_\\  \\   \\ \\__\\ \\ \\__\\ \\__\\ \\__\\\\ _\\    \\ \\__\\       \\|__|   " + OutputHelper.RESET,
            OutputHelper.RED    + "    \\|_______|\\|__|\\|__|    \\|__|      \\|__|  \\|_______|\\|_______|       |\\_________\\   \\|__|  \\|__|\\|__|\\|__|\\|__|    \\|__|             ___ " + OutputHelper.RESET,
            OutputHelper.RED    + "                                                                         \\|_________|                                                 |\\__\\" + OutputHelper.RESET,
            OutputHelper.RED    + "                                                                                                                                      \\|__|" + OutputHelper.RESET
        };

        for (String line : BATTLESTART) {
            OutputHelper.slowColorPrint(line, 3);
        }
    }

}
