package items;

/*
item factory to load items from files
*/

import items.armor.Armor;
import items.potion.Potion;
import items.spell.Spell;
import items.weapon.Weapon;
import java.io.*;
import java.util.*;
import utils.OutputHelper;

public class ItemFactory {

    private static final String DATA_PATH = "data/";

    private static final String R = OutputHelper.RESET;
    private static final String Y = OutputHelper.YELLOW;
    private static final String O = OutputHelper.ORANGE;
    private static final String RED = OutputHelper.RED;

    //load all weapons
    public static List<Weapon> loadWeapons() {
        return loadWeaponsFromFile(DATA_PATH + "Weaponry.txt");
    }

    private static List<Weapon> loadWeaponsFromFile(String path) {

        List<Weapon> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] p = line.trim().split("\\s+");

                String name = p[0];
                int cost = Integer.parseInt(p[1]);
                int level = Integer.parseInt(p[2]);
                int damage = Integer.parseInt(p[3]);
                int hands = Integer.parseInt(p[4]);

                list.add(new Weapon(name, cost, level, damage, hands));
            }

        } catch (Exception e) {/*test */}

        return list;
    }


    //load all armors
    public static List<Armor> loadArmors() {
        return loadArmorsFromFile(DATA_PATH + "Armory.txt");
    }

    private static List<Armor> loadArmorsFromFile(String path) {

        List<Armor> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] p = line.trim().split("\\s+");

                String name = p[0];
                int cost = Integer.parseInt(p[1]);
                int level = Integer.parseInt(p[2]);
                int reduction = Integer.parseInt(p[3]);

                list.add(new Armor(name, cost, level, reduction));

            }

        } catch (Exception e) {/*test */}

        return list;
    }


    //load all potions
    public static List<Potion> loadPotions() {
        return loadPotionsFromFile(DATA_PATH + "Potions.txt");
    }

    private static List<Potion> loadPotionsFromFile(String path) {

        List<Potion> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] p = line.trim().split("\\s+");

                String name = p[0];
                int cost = Integer.parseInt(p[1]);
                int level = Integer.parseInt(p[2]);
                int increase = Integer.parseInt(p[3]);
                String affected = p[4];

                list.add(new Potion(name, cost, level, increase, affected));

            }

        } catch (Exception e) {/*test */}

        return list;
    }


    //load all spells
    public static List<Spell> loadSpells() {
        List<Spell> list = new ArrayList<>();

        list.addAll(loadSpellFile(DATA_PATH + "FireSpells.txt",      "Fire"));
        list.addAll(loadSpellFile(DATA_PATH + "IceSpells.txt",       "Ice"));
        list.addAll(loadSpellFile(DATA_PATH + "LightningSpells.txt", "Lightning"));

        return list;
    }

    private static List<Spell> loadSpellFile(String path, String type) {

        List<Spell> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {

                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] p = line.trim().split("\\s+");

                String name = p[0];
                int cost = Integer.parseInt(p[1]);
                int level = Integer.parseInt(p[2]);
                int damage = Integer.parseInt(p[3]);
                int mana = Integer.parseInt(p[4]);

                list.add(new Spell(name, cost, level, damage, mana, type));
            }

        } catch (Exception e) {/*test */}

        return list;
    }
}
