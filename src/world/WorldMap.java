package world;

/*
WorldMap manages the game map grid, hero position, and interactions with different tile types.
*/

import battle.Battle;
import characters.heros.Party;
import java.util.Random;
import utils.OutputHelper;

public class WorldMap {
    private Tile[][] grid;  //2D grid of tiles
    private int size;
    private int heroX, heroY;   //hero's position
    private final Random rand = new Random();
    private Party party;
    private boolean steppedOnMarket = false; //flag for market entry

    public WorldMap(int size, Party party) {
        this.size = size;
        this.party = party; //get reference to party for battles
        grid = new Tile[size][size];
        generateMap();
        heroX = 0; heroY = 0;
    }

    private void generateMap() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                double r = rand.nextDouble();
                if (r < 0.2) grid[i][j] = new InaccessibleTile();
                else if (r < 0.5) grid[i][j] = new MarketTile();
                else grid[i][j] = new CommonTile();
            }
        }
        grid[0][0] = new CommonTile();
    }

    // Display the map with hero position and tile types
    public void display() {

        String R = OutputHelper.RESET;
        String G = OutputHelper.GREEN;
        String Y = OutputHelper.YELLOW;
        String W = OutputHelper.WHITE;
        String O = OutputHelper.ORANGE;
        String RED = OutputHelper.RED;

        String[] MAPWORD = {
            OutputHelper.YELLOW + " _____ ______   ________  ________   " + OutputHelper.RESET,
            OutputHelper.YELLOW + "|\\   _ \\  _   \\|\\   __  \\|\\   __  \\  " + OutputHelper.RESET,
            OutputHelper.YELLOW + "\\ \\  \\\\\\__\\ \\  \\ \\  \\|\\  \\ \\  \\|\\  \\ " + OutputHelper.RESET,

            OutputHelper.ORANGE + " \\ \\  \\\\|__| \\  \\ \\   __  \\ \\   ____\\" + OutputHelper.RESET,
            OutputHelper.ORANGE + "  \\ \\  \\    \\ \\  \\ \\  \\ \\  \\ \\  \\___|" + OutputHelper.RESET,

            OutputHelper.RED + "   \\ \\__\\    \\ \\__\\ \\__\\ \\__\\ \\__\\   " + OutputHelper.RESET,
            OutputHelper.RED + "    \\|__|     \\|__|\\|__|\\|__|\\|__|   " + OutputHelper.RESET,
            ""
        };

        for (String line : MAPWORD) {
            System.out.println(line);
        }

        System.out.println(O + "╔═══════════════════════════════════╗" + R);
        
        //print each row of the map
        for (int i = 0; i < size; i++) {
            System.out.print(O + "║  " + R);

            for (int j = 0; j < size; j++) {

                boolean isHero = (i == heroX && j == heroY);
                Tile t = grid[i][j];

                String cell;

                if (isHero) {
                    cell = G + "[H]" + R;
                }
                else if (t instanceof InaccessibleTile) {
                    cell = RED + "[X]" + R;
                }
                else if (t instanceof MarketTile) {
                    cell = Y + "[M]" + R;
                }
                else { 
                    cell = W + "[.]" + R;
                }

                System.out.print(cell + " ");
            }

            System.out.println(O + " ║" + R);
        }

        System.out.println(O + "╚═══════════════════════════════════╝" + R);

        System.out.println();
        System.out.println("Map Instructions:");
        System.out.println("  " + G + "[H]" + R + " = Your Hero");
        System.out.println("  " + W + "[.]" + R + " = Common Area");
        System.out.println("  " + Y + "[M]" + R + " = Market");
        System.out.println("  " + RED + "[X]" + R + " = Inaccessible");
        System.out.println();
    }


    public boolean heroEnteredMarket() {
        return steppedOnMarket;
    }

    //clear market flag after exiting market
    public void clearMarketFlag() {
        steppedOnMarket = false;
    }

    //move hero on the map based on input direction
    public void moveHero(char dir) {
        int newX = heroX, newY = heroY;
        switch (Character.toUpperCase(dir)) {
            case 'W': newX--; break;
            case 'S': newX++; break;
            case 'A': newY--; break;
            case 'D': newY++; break;
        }

        if (!isValid(newX, newY)) {
            OutputHelper.slowColorPrint(OutputHelper.YELLOW + "You can't move there!" + OutputHelper.RESET, 30);
            return;
        }

        heroX = newX; heroY = newY;
        Tile tile = grid[heroX][heroY];
        
        //trigger events based on tile type
        if (tile instanceof CommonTile) {
            maybeTriggerBattle();
        } 
        
        else if (tile.isMarket()) {
            OutputHelper.slowColorPrint(OutputHelper.YELLOW + "You've arrived at a Market!" + OutputHelper.RESET, 4);
            steppedOnMarket = true;
        }
    }

    //check if new position is valid
    private boolean isValid(int x, int y) {
        return x >= 0 && y >= 0 && x < size && y < size && grid[x][y].isAccessible();
    }

    //maybe trigger a battle with a 25% chance
    private void maybeTriggerBattle() {
        if (rand.nextDouble() < 0.25) {
            OutputHelper.slowColorPrint(OutputHelper.YELLOW + "You sense danger nearby..." + OutputHelper.RESET, 40);
            Battle battle = new Battle(party);
            battle.start();
        } 
        else {
            OutputHelper.slowColorPrint(OutputHelper.YELLOW + "It's safe here... no monsters for now." + OutputHelper.RESET, 40);
        }
    }
}
