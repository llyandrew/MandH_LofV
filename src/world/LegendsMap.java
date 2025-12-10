package world;

import characters.heros.Hero;
import characters.monsters.Monster;
import java.util.*;
import utils.OutputHelper;

public class LegendsMap {
    private final int size = 8;
    private Tile[][] grid;
    
    // Track positions
    private final Map<Hero, int[]> heroPositions = new HashMap<>();
    private final Map<Monster, int[]> monsterPositions = new HashMap<>();
    
    // Reverse lookups for fast rendering/collision
    private final Hero[][] heroGrid = new Hero[size][size];
    private final Monster[][] monsterGrid = new Monster[size][size];

    private final Random rand = new Random();

    public LegendsMap() {
        grid = new Tile[size][size];
        generateMap();
    }

    private void generateMap() {
        // Initialize lanes and walls
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                // Default to Plain
                grid[r][c] = new CommonTile(); // Plain
                
                // Walls
                if (c == 2 || c == 5) {
                    grid[r][c] = new InaccessibleTile(); // Wall? Actually standard Inaccessible
                }
            }
        }
        
        // Nexus Rows
        for (int c = 0; c < size; c++) {
            if (c == 2 || c == 5) continue; // Skip walls
            grid[0][c] = new NexusTile(); // Monster Nexus
            grid[7][c] = new NexusTile(); // Hero Nexus
        }
        
        // Random Terrain in rows 1-6 for Lanes
        for (int r = 1; r < 7; r++) {
            for (int c = 0; c < size; c++) {
                if (c == 2 || c == 5) continue; // Skip walls
                
                // 20% bush, 20% cave, 20% koulou, 20% obstacle, 20% plain
                double roll = rand.nextDouble();
                if (roll < 0.2) grid[r][c] = new BushTile();
                else if (roll < 0.4) grid[r][c] = new CaveTile();
                else if (roll < 0.6) grid[r][c] = new KoulouTile();
                else if (roll < 0.8) grid[r][c] = new ObstacleTile();
                else grid[r][c] = new CommonTile();
            }
        }
    }
    
    public void display() {
        String R = OutputHelper.RESET;
        String O = OutputHelper.ORANGE;
        
        System.out.println(O + "╔═════════════════════════════════════════╗" + R);
        
        for (int r = 0; r < size; r++) {
            System.out.print(O + "║ " + R);
            for (int c = 0; c < size; c++) {
                String cell = getCellString(r, c);
                System.out.print(cell + " ");
            }
            System.out.println(O + "║" + R);
        }
        
        System.out.println(O + "╚═════════════════════════════════════════╝" + R);
        
        // Legend
        System.out.println(
            OutputHelper.BLUE    + "H#: Hero" + R + " | " +
            OutputHelper.RED     + "M#: Monster" + R + " | " +
            "X: Wall" + " | " + // Wall has no color in getCellString
            OutputHelper.YELLOW  + "N: Nexus" + R + " | " +
            OutputHelper.GREEN   + "O: Obstacle" + R + " | " +
            OutputHelper.GREEN   + "B: Bush" + R + " | " +
            OutputHelper.WHITE   + "C: Cave" + R + " | " +
            OutputHelper.MAGENTA + "K: Koulou" + R
        );
    }

    private String getCellString(int r, int c) {
        // All cells should be visually 4 characters wide: " XXX" or " ABC"
        // The display loop adds a space " " after each cell
        
        Hero h = heroGrid[r][c];
        Monster m = monsterGrid[r][c];
        Tile t = grid[r][c];
        
        if (h != null) {
            String name = h.getName();
            if (name.length() > 3) name = name.substring(0, 3);
            while (name.length() < 3) name += " ";
            return OutputHelper.BLUE + " " + name + OutputHelper.RESET; 
        }
        if (m != null) {
            String n = m.getName().substring(0, 1);
            return OutputHelper.RED + " M-" + n + OutputHelper.RESET;
        }
         
        if (t instanceof InaccessibleTile) return " X-X"; // Wall
        if (t instanceof NexusTile) return OutputHelper.YELLOW + " N-N" + OutputHelper.RESET;
        if (t instanceof BushTile) return OutputHelper.GREEN + " B-B" + OutputHelper.RESET;
        if (t instanceof CaveTile) return OutputHelper.WHITE + " C-C" + OutputHelper.RESET;
        if (t instanceof KoulouTile) return OutputHelper.MAGENTA + " K-K" + OutputHelper.RESET; // Purple
        if (t instanceof ObstacleTile) return OutputHelper.GREEN + " O-O" + OutputHelper.RESET;
        
        return " .-."; // Plain
    }

    // Unit Management
    public boolean placeHero(Hero h, int r, int c) {
        if (!isValid(r, c) || isOccupied(r, c)) return false;
        
        heroGrid[r][c] = h;
        heroPositions.put(h, new int[]{r, c});
        return true;
    }
    
    public boolean placeMonster(Monster m, int r, int c) {
        if (!isValid(r, c) || isOccupied(r, c)) return false;
        
        monsterGrid[r][c] = m;
        monsterPositions.put(m, new int[]{r, c});
        return true;
    }
    
    public void removeMonster(Monster m) {
        int[] pos = monsterPositions.remove(m);
        if (pos != null) {
            monsterGrid[pos[0]][pos[1]] = null;
        }
    }
    
    public void moveHero(Hero h, int newR, int newC) {
        int[] oldPos = heroPositions.get(h);
        if (oldPos != null) {
            heroGrid[oldPos[0]][oldPos[1]] = null;
        }
        placeHero(h, newR, newC);
    }
    
    public void moveMonster(Monster m, int newR, int newC) {
        int[] oldPos = monsterPositions.get(m);
        if (oldPos != null) {
            monsterGrid[oldPos[0]][oldPos[1]] = null;
        }
        placeMonster(m, newR, newC);
    }
    
    public int[] getHeroPosition(Hero h) { return heroPositions.get(h); }
    public int[] getMonsterPosition(Monster m) { return monsterPositions.get(m); }
    
    public Hero getHeroAt(int r, int c) {
        if (!isValid(r, c)) return null;
        return heroGrid[r][c];
    }
    
    public Monster getMonsterAt(int r, int c) {
        if (!isValid(r, c)) return null;
        return monsterGrid[r][c];
    }

    public boolean isValid(int r, int c) {
        return r >= 0 && r < size && c >= 0 && c < size;
    }
    
    public boolean isAccessible(int r, int c) {
        if (!isValid(r, c)) return false;
        return grid[r][c].isAccessible();
    }
    
    public boolean isOccupied(int r, int c) {
        if (!isValid(r, c)) return true;
        return heroGrid[r][c] != null || monsterGrid[r][c] != null;
    }
    
    public Tile getTile(int r, int c) {
        if (!isValid(r, c)) return null;
        return grid[r][c];
    }
    
    // Lane helpers
    // Lane 0: cols 0,1. Lane 1: cols 3,4. Lane 2: cols 6,7
    public int getLane(int c) {
        if (c < 2) return 0;
        if (c < 5) return 1;
        return 2;
    }
}
