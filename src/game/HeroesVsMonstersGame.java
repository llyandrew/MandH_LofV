package game;

/*
Main controller that runs the game loop, handles movement, menus, and world interactions.
Refactored from GameEngine.
*/

import characters.heros.Hero;
import characters.heros.HeroFactory;
import characters.heros.Party;
import equipment.EquipmentMenu;
import java.util.List;
import java.util.Set;
import market.Market;
import utils.InputHelper;
import utils.OutputHelper;
import world.WorldMap;

public class HeroesVsMonstersGame implements Game {

    private WorldMap map;
    private Party party;
    private boolean isRunning = true;

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;
    private static final String W   = OutputHelper.WHITE;

    @Override
    public void start() {

        WelcomeScreen.show();

        OutputHelper.slowColorPrint(O + "\nPreparing your adventure..." + R, 20);

        setupParty();   //Select heroes

        if (party == null || party.getHeroes().isEmpty()) {
            System.out.println(RED + "No heroes selected. Game cannot start." + R);
            return;
        }

        map = new WorldMap(8, party);

        OutputHelper.slowColorPrint(Y + "\nYour adventure begins!" + R, 15);
        party.displayParty();

        //Main loop
        while (isRunning) {

        map.display();

        //Command instructions
        System.out.println(O + "────────── Commands ──────────" + R);
        System.out.println(Y + " W " + R + " → Move Up");
        System.out.println(Y + " A " + R + " → Move Left");
        System.out.println(Y + " S " + R + " → Move Down");
        System.out.println(Y + " D " + R + " → Move Right");
        System.out.println(Y + " I " + R + " → Show Party & Map Info");
        System.out.println(Y + " E " + R + " → Open Equipment Menu");
        System.out.println(Y + " Q " + R + " → Quit Game (You can always quit the game at any time)");
        System.out.println(O + "────────────────────────────────" + R);

        //input command
        System.out.print(
            Y + "\nEnter command " + R +
            W + "(W/A/S/D/I/E/Q): " + R
        );

        String cmd = InputHelper.getAllowedString(Set.of("W","A","S","D","I","Q","E"));

        handleCommand(cmd.charAt(0));

        //Enter Market
        if (map.heroEnteredMarket()) {

            OutputHelper.slowColorPrint(O + "You discovered a Market!" + R, 15);
            Hero buyer = chooseHeroForMarket();
            new Market().open(buyer, party);

            map.clearMarketFlag();
        }
    }

    }

    //Setup Party
    private void setupParty() {

        System.out.print(Y + "\nHow many heroes do you want (1–3)? " + R);
        int numHeroes = InputHelper.getIntInRange(1, 3);

        party = new Party();
        Set<String> chosenNames = new java.util.HashSet<>();

        for (int i = 1; i <= numHeroes; i++) {

            System.out.println(O + "\n===============================" + R);
            System.out.println(Y + "  Select Hero #" + i + R);
            System.out.println(O + "===============================" + R);

            String type = chooseHeroClass();

            List<Hero> list = HeroFactory.loadHeroes(type);

            List<Hero> available = list.stream()
                .filter(h -> !chosenNames.contains(h.getName()))
                .toList();

            if (available.isEmpty()) {
                System.out.println(RED + "No heroes left in this class!" + R);
                i--;
                continue;
            }

            System.out.println(
                Y + "\nAvailable " + 
                type.toUpperCase() + "s:" + R
            );

            for (int j = 0; j < available.size(); j++) {
                System.out.print(Y + (j + 1) + ". " + R);
                available.get(j).displayBasic();
                System.out.println();
            }

            System.out.print(Y + "Select hero (0 = back): " + R);
            int choice = InputHelper.getIntInRange(0, available.size());

            if (choice == 0) {
                OutputHelper.slowColorPrint(O + "Returning to class selection..." + R, 10);
                i--;
                continue;
            }

            Hero selected = available.get(choice - 1);
            chosenNames.add(selected.getName());
            party.addHero(selected);

            OutputHelper.slowColorPrint(
                O + "Added hero: " + Y + selected.getName() + 
                O + " (" + type + ")" + R, 15
            );
        }

        OutputHelper.slowColorPrint(O + "\n Party successfully created!" + R, 20);
        //party.displayParty();
    }

    //Choose Hero Class
    private String chooseHeroClass() {

        while (true) {
            System.out.println(Y + "Choose a hero class:" + R);
            System.out.println(Y + "1." + R + " Warrior");
            System.out.println(Y + "2." + R + " Paladin");
            System.out.println(Y + "3." + R + " Sorcerer");
            System.out.print("> ");

            String choice = InputHelper.getAllowedString(Set.of("1", "2", "3"));

            return switch (choice) {
                case "1" -> "warrior";
                case "2" -> "paladin";
                case "3" -> "sorcerer";
                default -> "warrior";
            };
        }
    }

    //Choose hero for market
    private Hero chooseHeroForMarket() {

        List<Hero> heroes = party.getHeroes();

        System.out.println(
            O + "\n Choose a hero to shop:" + R
        );

        for (int i = 0; i < heroes.size(); i++) {
            System.out.printf(
                Y + "%d. " + R + "%s (Lv %d)\n",
                (i + 1),
                heroes.get(i).getName(),
                heroes.get(i).getLevel()
            );
        }

        int choice = InputHelper.getIntInRange(Y + "Choose hero: " + R, 1, heroes.size());
        return heroes.get(choice - 1);
    }

    //Game commands
    private void handleCommand(char command) {

        switch (Character.toUpperCase(command)) {

            case 'W':
            case 'A':
            case 'S':
            case 'D':
                map.moveHero(command);
                break;

            case 'I':
                /*System.out.println(O + "\n=== Map Information ===" + R);
                map.display();*/
                System.out.println(O + "\n=== Party Information ===" + R);
                party.displayParty();
                break;

            case 'E':
                Hero h = chooseHeroForMarket();
                EquipmentMenu.open(h);
                break;

            case 'Q':
                OutputHelper.slowColorPrint(
                    RED + "Exiting game..." + R,
                    20
                );
                isRunning = false;
                break;

            default:
                System.out.println(RED + "Invalid command!" + R);
        }
    }
}
