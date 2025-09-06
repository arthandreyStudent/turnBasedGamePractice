package main;

import java.util.concurrent.TimeUnit;

public class GameUtils {

    // Default delay in milliseconds
    private static final long DEFAULT_DELAY = 700;

    /**
     * Prints a message with a delay after it
     * @param message The message to print
     */
    public static void delayedPrint(String message) {
        delayedPrint(message, DEFAULT_DELAY);
    }

    /**
     * Prints a message with a custom delay after it
     * @param message The message to print
     * @param delayMs The delay in milliseconds
     */
    public static void delayedPrint(String message, long delayMs) {
        System.out.println(message);
        try {
            TimeUnit.MILLISECONDS.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Creates a dramatic pause
     */
    public static void dramaticPause() {
        try {
            TimeUnit.MILLISECONDS.sleep(1000); // 1 second pause
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
