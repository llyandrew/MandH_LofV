// File: game/Main.java
package game;

/*
Entry point for the Hero vs Monster game.
*/

import utils.InputHelper;
import utils.OutputHelper;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        System.out.println(OutputHelper.YELLOW + "Select Game Mode:" + OutputHelper.RESET);
        System.out.println("1. Heroes vs Monsters");
        System.out.println("2. Legends of Valor");
        System.out.print("> ");
        
        String choice = InputHelper.getAllowedString(Set.of("1", "2"));
        
        Game game;
        if (choice.equals("1")) {
            game = new HeroesVsMonstersGame();
        } else {
            game = new LegendsOfValorGame();
        }
        
        game.start();
    }
}
