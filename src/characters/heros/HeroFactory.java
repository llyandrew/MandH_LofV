package characters.heros;

/*
factory to load hero characters from files
*/

import characters.heros.heroclass.Paladin;
import characters.heros.heroclass.Sorcerer;
import characters.heros.heroclass.Warrior;
import java.io.*;
import java.util.*;
import utils.OutputHelper;

public class HeroFactory {

    private static final String R   = OutputHelper.RESET;
    private static final String Y   = OutputHelper.YELLOW;
    private static final String O   = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;

    public static List<Hero> loadHeroes(String type) {

        String filePath = switch (type.toLowerCase()) {
            case "warrior"  -> "data/Warriors.txt";
            case "paladin"  -> "data/Paladins.txt";
            case "sorcerer" -> "data/Sorcerers.txt";
            default -> null;
        };

        if (filePath == null) {
            System.out.println(RED + "Unknown hero type: " + Y + type + R);
            return new ArrayList<>();
        }

        List<Hero> heroes = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] parts = line.trim().split("\\s+");

                // Format: Name mana strength agility dexterity gold exp
                String name = parts[0];
                int mana = Integer.parseInt(parts[1]);
                int strength = Integer.parseInt(parts[2]);
                int agility = Integer.parseInt(parts[3]);
                int dexterity = Integer.parseInt(parts[4]);
                int gold = Integer.parseInt(parts[5]);
                int exp = Integer.parseInt(parts[6]);

                Hero hero = switch (type.toLowerCase()) {
                    case "warrior" ->
                        new Warrior(name, mana, strength, agility, dexterity, gold, exp);
                    case "paladin" ->
                        new Paladin(name, mana, strength, agility, dexterity, gold, exp);
                    case "sorcerer" ->
                        new Sorcerer(name, mana, strength, agility, dexterity, gold, exp);
                    default -> null;
                };

                if (hero != null) {
                    heroes.add(hero);
                }
            }

        } catch (IOException e) {/*for test */}

        OutputHelper.slowColorPrint(
                O + "Total heroes loaded: " + Y + heroes.size() + R,
                12
        );

        return heroes;
    }
}
