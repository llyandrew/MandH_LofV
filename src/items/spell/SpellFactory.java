package items.spell;

/*
spell factory to load spells from files
*/

import java.io.*;
import java.util.*;

public class SpellFactory {

    public static List<Spell> loadAllSpells() {
        List<Spell> spells = new ArrayList<>();
        spells.addAll(loadSpellsFromFile("data/FireSpells.txt", "Fire"));
        spells.addAll(loadSpellsFromFile("data/IceSpells.txt", "Ice"));
        spells.addAll(loadSpellsFromFile("data/LightningSpells.txt", "Lightning"));
        return spells;
    }

    private static List<Spell> loadSpellsFromFile(String filePath, String type) {
        List<Spell> spells = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            boolean skipHeader = true;

            while ((line = br.readLine()) != null) {
                if (skipHeader) { skipHeader = false; continue; }
                if (line.trim().isEmpty()) continue;

                String[] parts = line.trim().split("\\s+");

                String name = parts[0];
                int price = Integer.parseInt(parts[1]);         // gold price
                int requiredLevel = Integer.parseInt(parts[2]); // need level
                int damage = Integer.parseInt(parts[3]);        // damage
                int manaCost = Integer.parseInt(parts[4]);      // MP cost

                spells.add(new Spell(name, price, requiredLevel, damage, manaCost, type));
            }

        } 
        catch (IOException e) {/*test */}

        return spells;
    }
}
