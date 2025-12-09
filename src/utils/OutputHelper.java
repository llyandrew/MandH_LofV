package utils;

/*
OutputHelper provides methods for colored and slow printing to enhance the RPG atmosphere.
*/

public class OutputHelper {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";
    public static final String ORANGE = "\u001B[38;5;208m";

    public static void slowPrint(String text, int delayMillis) {
        try { Thread.sleep(delayMillis); } 
        catch (InterruptedException e) { e.printStackTrace(); }
        System.out.println(text);
    }

    //typewriter effect: print text character by character with delay
    public static void typeWriter(String text, int charDelay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(charDelay); } 
            catch (InterruptedException e) { e.printStackTrace(); }
        }
        System.out.println();
    }

    //slow color print: print colored text character by character with delay
    public static void slowColorPrint(String coloredText, int charDelay) {
        for (char c : coloredText.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(charDelay); } 
            catch (InterruptedException e) {}
        }
        System.out.println(RESET);
    }

    //slowly print a block of text line by line with delay
    public static void slowPrintBlock(String[] block, int delay) {
        for (String line : block) {
            slowPrint(line, delay);
        }
    }
}
