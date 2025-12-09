package characters.monsters;

/*
factory class for creating monsters based on hero party level
*/

import characters.heros.Party;
import java.io.*;
import java.util.*;
import utils.OutputHelper;

public class MonsterFactory {

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;

    private static final String DATA_PATH = "data/";
    private static final String[] FILES = {"Dragons.txt", "Exoskeletons.txt", "Spirits.txt"};

    private static final Map<String, List<Monster>> monsterCache = new HashMap<>();
    private static final Random rand = new Random();


    // Load all monsters (cache)
    private static void loadAllMonsters() {

        if (!monsterCache.isEmpty()) return;

        for (String file : FILES) {

            List<Monster> monsters = new ArrayList<>();
            File f = new File(DATA_PATH + file);

            try (BufferedReader br = new BufferedReader(new FileReader(f))) {

                String line;

                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty() || line.startsWith("Name")) continue;

                    String[] p = line.split("\\s+");
                    if (p.length < 5) continue;

                    String name = p[0];
                    int level   = Integer.parseInt(p[1]);
                    int damage  = Integer.parseInt(p[2]);
                    int defense = Integer.parseInt(p[3]);
                    int dodge   = Integer.parseInt(p[4]);

                    monsters.add(new Monster(name, level, damage, defense, dodge));
                }

                monsterCache.put(file, monsters);

            } 
            catch (Exception ignored) {/*test */}
        }
    }


    //create monsters based on hero average level
    public static List<Monster> createMonsters(Party party) {

        loadAllMonsters();

        int count = party.getHeroes().size();
        int heroLevel = party.getHeroes().get(0).getLevel();

        System.out.println();
        OutputHelper.slowColorPrint(
                Y + "Generating monsters for hero level: " + O + heroLevel + R,
                12
        );

        //find same level monsters
        List<Monster> pool = new ArrayList<>();

        for (List<Monster> category : monsterCache.values()) {
            for (Monster m : category) {
                if (Math.abs(m.getLevel() - heroLevel) <= 1) {
                    pool.add(m);
                }
            }
        }

        // pool is empty -> find closest level
        if (pool.isEmpty()) {
            pool = monsterCache.values().stream()
                    .flatMap(List::stream)
                    .sorted(Comparator.comparingInt(m -> Math.abs(m.getLevel() - heroLevel)))
                    .limit(count)
                    .toList();
        }

        List<Monster> result = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Monster base = pool.get(rand.nextInt(pool.size()));

            result.add(new Monster(
                    base.getName(),
                    base.getLevel(),
                    base.getBaseDamage(),
                    base.getBaseDefense(),
                    base.getBaseDodge()
            ));
        }

        OutputHelper.slowColorPrint(
                O + "Monsters have appeared!" + R,
                18
        );

        return result;
    }

}
