package characters.heros;

/*
party class to manage a group of hero characters
*/

import java.util.ArrayList;
import java.util.List;

public class Party {
    private List<Hero> heroes;

    public Party() {
        heroes = new ArrayList<>();
    }

    public void addHero(Hero hero) {
        heroes.add(hero);
    }

    public List<Hero> getHeroes() {
        return heroes;
    }

    public boolean isAlive() {
        for (Hero h : heroes) {
            if (h.getHP() > 0) return true;
        }
        return false;
    }

    public void displayParty() {
        System.out.println("\n Current Party:");
        for (int i = 0; i < heroes.size(); i++) {
            System.out.print((i + 1) + ". ");
            heroes.get(i).display();
        }
        System.out.println("\nPress ENTER to continue...");
        new java.util.Scanner(System.in).nextLine();
    }
}
