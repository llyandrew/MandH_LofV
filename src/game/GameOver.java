package game;

/*
Game over screen display and options
*/

import utils.InputHelper;
import utils.OutputHelper;

public class GameOver {

    private static final String Y = OutputHelper.YELLOW;
    private static final String G = OutputHelper.ORANGE;
    private static final String R = OutputHelper.RESET;

    public static boolean show() {

        //title
        OutputHelper.slowPrintBlock(ENDING_ART, 100);
        OutputHelper.slowPrint("", 400);

        OutputHelper.slowPrint(Y + "\n==========================" + R, 20);
        OutputHelper.slowPrint(Y + "          GAME OVER " + R, 20);
        OutputHelper.slowPrint(Y + "==========================", 20);
        OutputHelper.slowPrint("Your heroes have all fallen...", 20);
        System.out.println();
        System.out.println(G + "1. Restart Game" + R);
        System.out.println(G + "2. Quit Game" + R);

        int choice = InputHelper.getIntInRange("Choose option: ", 1, 2);
        return choice == 1;
    }

    private static final String[] ENDING_ART = {
        OutputHelper.ORANGE + " ___            ________  ________  _____ ______   _______           ________  ___      ___ _______   ________          ___       " + OutputHelper.RESET,
        OutputHelper.ORANGE + "|\\  \\          |\\   ____\\|\\   __  \\|\\   _ \\  _   \\|\\  ___ \\         |\\   __  \\|\\  \\    /  /|\\  ___ \\ |\\   __  \\        |\\  \\      " + OutputHelper.RESET,
        OutputHelper.ORANGE + "\\ \\  \\         \\ \\  \\___|\\ \\  \\|\\  \\ \\  \\\\\\__\\ \\  \\ \\   __/|        \\ \\  \\|\\  \\ \\  \\  /  / | \\   __/|\\ \\  \\|\\  \\       \\ \\  \\     " + OutputHelper.RESET,
        OutputHelper.RED    + " \\ \\  \\         \\ \\  \\  __\\ \\   __  \\ \\  \\\\|__| \\  \\ \\  \\_|/__       \\ \\  \\\\\\  \\ \\  \\/  / / \\ \\  \\_|/_\\ \\   _  _\\       \\ \\  \\    " + OutputHelper.RESET,
        OutputHelper.RED    + "  \\ \\__\\         \\ \\  \\|\\  \\ \\  \\ \\  \\ \\  \\    \\ \\  \\ \\  \\_|\\ \\       \\ \\  \\\\\\  \\ \\    / /   \\ \\  \\_|\\ \\\\ \\  \\\\  \\|      \\ \\__\\   " + OutputHelper.RESET,
        OutputHelper.RED    + "   \\|__|          \\ \\_______\\ \\__\\ \\__\\ \\__\\    \\ \\__\\ \\_______\\       \\ \\_______\\ \\__/ /     \\ \\_______\\ \\__\\\\ _\\        \\|__|   " + OutputHelper.RESET,
        OutputHelper.YELLOW + "       ___         \\|_______|\\|__|\\|__|\\|__|     \\|__|\\|_______|        \\|_______|\\|__|/       \\|_______|\\|__|\\|__|           ___ " + OutputHelper.RESET,
        OutputHelper.YELLOW + "      |\\__\\                                                                                                                  |\\__\\" + OutputHelper.RESET,
        OutputHelper.YELLOW + "      \\|__|                                                                                                                  \\|__|" + OutputHelper.RESET,
    };

    public static void main(String[] args) {
    boolean restart = GameOver.show();
    System.out.println("Restart? " + restart);
}
}
