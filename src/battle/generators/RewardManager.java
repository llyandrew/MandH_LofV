package battle.generators;

/*
reward manager handles giving rewards to heroes after battles.
*/

import characters.heros.Hero;
import characters.heros.Party;

public class RewardManager {

    //give rewards to party after battle
    public static void giveRewards(Party party) {

        //calculate average level of party
        int totalLevel = party.getHeroes().stream().mapToInt(Hero::getLevel).sum();
        int avgLevel = Math.max(1, totalLevel / party.getHeroes().size());

        //reward formula (can be adjusted)
        int goldReward = 100 * avgLevel;
        int expReward = 40 * avgLevel;

        System.out.println("\n === Battle Rewards ===");

        for (Hero hero : party.getHeroes()) {

            //if hero is alive → give full rewards
                hero.addGold(goldReward);
                hero.gainExperience(expReward); //level up handled in gainExperience

                int restoreHP = (int)(hero.getMaxHP());
                int restoreMP = (int)(hero.getMaxMP());

                hero.setHP(hero.getHP() + restoreHP);
                hero.setMP(hero.getMP() + restoreMP);

                System.out.printf("%-15s gained +%d gold, +%d XP. Restored 100%% HP/MP.%n", hero.getName(), goldReward, expReward);

        }

        System.out.println("============================\n");
    }

    //give no rewards (for escape)
    public static void giveNoRewards(Party party) {

        for (Hero hero : party.getHeroes()) {

                int restoreHP = (int)(hero.getMaxHP());
                int restoreMP = (int)(hero.getMaxMP());

                hero.setHP(hero.getHP() + restoreHP);
                hero.setMP(hero.getMP() + restoreMP);

                System.out.printf("%-15s restored 100%% HP/MP.%n", hero.getName());

        }

        System.out.println("============================\n");
    }
}
