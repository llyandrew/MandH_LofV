package game;

/*
game welcome screen display and instructions
*/

import utils.OutputHelper;

public class WelcomeScreen {


    public static void show() {

        String Y = OutputHelper.YELLOW;
        String C = OutputHelper.RED;
        String G = OutputHelper.ORANGE;
        String W = OutputHelper.WHITE;
        String R = OutputHelper.RESET;

        //title
        OutputHelper.slowPrintBlock(TITLE_ART, 130);
        OutputHelper.slowPrint("", 400);

        //instruction
        OutputHelper.slowPrint(Y + "====================================" + R, 60);
        OutputHelper.slowPrint(Y + "         Welcome to Legends" + R, 60);
        OutputHelper.slowPrint(Y + "         Monsters and Heroes" + R, 60);
        OutputHelper.slowPrint(Y + "====================================\n" + R, 60);

        OutputHelper.slowPrint(C + "Welcome, adventurer!" + R, 60);
        OutputHelper.slowPrint(W + "In this world, brave heroes rise to challenge terrifying monsters." + R, 60);
        OutputHelper.slowPrint(W + "Your goal is simple — fight, grow stronger, and survive." + R, 60);
        OutputHelper.slowPrint(W + "Every victory grants experience and gold. Use them wisely to upgrade your skills and equipment!\n" + R, 60);

        OutputHelper.slowPrint(Y + "========== How to Play ==========\n" + R, 60);

        OutputHelper.slowPrint(W + "Move around the world map using " + G + "W / A / S / D" + R, 60);
        OutputHelper.slowPrint("  " + G + "W" + R + " → Move Up", 60);
        OutputHelper.slowPrint("  " + G + "A" + R + " → Move Left", 60);
        OutputHelper.slowPrint("  " + G + "S" + R + " → Move Down", 60);
        OutputHelper.slowPrint("  " + G + "D" + R + " → Move Right\n", 60);

        OutputHelper.slowPrint(Y + "Explore:" + R, 60);
        OutputHelper.slowPrint("  - " + G + "Market Tiles (M)" + R + " – " + W + "Buy and sell weapons, armor, potions, and spells." + R, 60);
        OutputHelper.slowPrint("  - " + G + "Common Tiles (.)" + R + " – " + W + "You may encounter monsters and enter battle." + R, 60);
        OutputHelper.slowPrint("  - " + G + "Inaccessible Tiles (X)" + R + " – " + W + "These areas cannot be entered.\n" + R, 60);

        OutputHelper.slowPrint(Y + "Battle System:" + R, 60);
        OutputHelper.slowPrint("  - " + W + "Your heroes act first each round." + R, 60);
        OutputHelper.slowPrint("  - " + W + "Choose: " + G + "Attack / Cast Spell / Use Potion / Equip" + R, 60);
        OutputHelper.slowPrint("  - " + W + "Then monsters strike back!" + R, 60);
        OutputHelper.slowPrint("  - " + W + "Win: Kill all monsters. Lose: All heroes fall.\n" + R, 60);

        OutputHelper.slowPrint(Y + "Rewards:" + R, 60);
        OutputHelper.slowPrint("  - " + W + "Earn gold + experience." + R, 60);
        OutputHelper.slowPrint("  - " + W + "Level up to grow stronger.\n" + R, 60);

        OutputHelper.slowPrint(Y + "Hero Management:" + R, 60);
        OutputHelper.slowPrint("  - " + W + "Each hero has stats: Level, HP, MP, Str, Dex, Agi, Gold." + R, 60);
        OutputHelper.slowPrint("  - " + W + "Equip 1 weapon + 1 armor." + R, 60);
        OutputHelper.slowPrint("  - " + W + "Press " + G + "I" + R + " for party info or to use potions.\n", 60);

        OutputHelper.slowPrint(Y + "Map & Commands:" + R, 60);
        OutputHelper.slowPrint("  - " + G + "M" + R + " → View world map", 60);
        OutputHelper.slowPrint("  - " + G + "I" + R + " → Show party info", 60);
        OutputHelper.slowPrint("  - " + G + "Q" + R + " → Quit game\n", 60);

        OutputHelper.slowPrint(Y + "Game Over:" + R, 60);
        OutputHelper.slowPrint("  - " + W + "If all heroes faint, the adventure ends." + R, 60);
        OutputHelper.slowPrint("  - " + W + "Otherwise, journey continues — endless growth.\n" + R, 60);

        OutputHelper.slowPrint(Y + "Tips:" + R, 60);
        OutputHelper.slowPrint("  - " + G + "Buy potions" + R + W + " before dangerous fights!" + R, 60);
        OutputHelper.slowPrint("  - " + G + "Explore often" + R + W + " — markets sell different items!" + R, 60);
        OutputHelper.slowPrint("  - " + G + "Heroes recover HP/MP" + R + W + " slightly each battle round.\n" + R, 60);

        OutputHelper.slowPrint(R + "Press Enter to begin your journey..." + R, 60);

        new java.util.Scanner(System.in).nextLine();
    }


    private static final String[] TITLE_ART = {

        OutputHelper.YELLOW + " _____ ______   ________  ________   ________  _________  _______   ________  ________                  " + OutputHelper.RESET,
        OutputHelper.YELLOW + "|\\   _ \\  _   \\|\\   __  \\|\\   ___  \\|\\   ____\\|\\___   ___\\\\  ___ \\ |\\   __  \\|\\   ____\\                 " + OutputHelper.RESET,
        OutputHelper.YELLOW + "\\ \\  \\\\\\__\\ \\  \\ \\  \\|\\  \\ \\  \\\\ \\  \\ \\  \\___|\\|___ \\  \\_\\ \\   __/|\\ \\  \\|\\  \\ \\  \\___|_                " + OutputHelper.RESET,
        OutputHelper.ORANGE + " \\ \\  \\\\|__| \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\ \\_____  \\   \\ \\  \\ \\ \\  \\_|/_\\ \\   _  _\\ \\_____  \\               " + OutputHelper.RESET,
        OutputHelper.ORANGE + "  \\ \\  \\    \\ \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\|____|\\  \\   \\ \\  \\ \\ \\  \\_|\\ \\ \\  \\\\  \\\\|____|\\  \\              " + OutputHelper.RESET,
        OutputHelper.RED + "   \\ \\__\\    \\ \\__\\ \\_______\\ \\__\\\\ \\__\\____\\_\\  \\   \\ \\__\\ \\ \\_______\\ \\__\\\\ _\\ ____\\_\\  \\             " + OutputHelper.RESET,
        OutputHelper.RED + "    \\|__|     \\|__|\\|_______|\\|__| \\|__|\\_________\\   \\|__|  \\|_______|\\|__|\\|__|\\_________\\            " + OutputHelper.RESET,
        OutputHelper.RED + "                                       \\|_________|                             \\|_________|            " + OutputHelper.RESET,
        "",

        OutputHelper.YELLOW + " ________  ________   ________          ___  ___  _______   ________  ________  _______   ________      " + OutputHelper.RESET,
        OutputHelper.YELLOW + "|\\   __  \\|\\   ___  \\|\\   ___ \\        |\\  \\|\\  \\|\\  ___ \\ |\\   __  \\|\\   __  \\|\\  ___ \\ |\\   ____\\     " + OutputHelper.RESET,
        OutputHelper.YELLOW + "\\ \\  \\|\\  \\ \\  \\\\ \\  \\ \\  \\_|\\ \\       \\ \\  \\\\\\  \\ \\   __/|\\ \\  \\|\\  \\ \\  \\|\\  \\ \\   __/|\\ \\  \\___|_    " + OutputHelper.RESET,
        OutputHelper.ORANGE + " \\ \\   __  \\ \\  \\\\ \\  \\ \\  \\ \\\\ \\       \\ \\   __  \\ \\  \\_|/_\\ \\   _  _\\ \\  \\\\\\  \\ \\  \\_|/_\\ \\_____  \\   " + OutputHelper.RESET,
        OutputHelper.ORANGE + "  \\ \\  \\ \\  \\ \\  \\\\ \\  \\ \\  \\_\\\\ \\       \\ \\  \\ \\  \\ \\  \\_|\\ \\ \\  \\\\  \\\\ \\  \\\\\\  \\ \\  \\_|\\ \\|____|\\  \\  " + OutputHelper.RESET,
        OutputHelper.RED + "   \\ \\__\\ \\__\\ \\__\\\\ \\__\\ \\_______\\       \\ \\__\\ \\__\\ \\_______\\ \\__\\\\ _\\\\ \\_______\\ \\_______\\____\\_\\  \\ " + OutputHelper.RESET,
        OutputHelper.RED + "    \\|__|\\|__|\\|__| \\|__|\\|_______|        \\|__|\\|__|\\|_______|\\|__|\\|__|\\|_______|\\|_______|\\_________\\" + OutputHelper.RESET,
        OutputHelper.RED + "                                                                                            \\|_________|" + OutputHelper.RESET,
        ""
    };



}
