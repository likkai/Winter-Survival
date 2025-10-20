package game;

/**
 * A global counter to generate unique IDs for animal spawning.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class GlobalCounter {

    public static int counter = 1;

    // Private constructor to prevent instantiation
    private GlobalCounter() {}

    /**
     * Get the next unique ID and increment the counter.
     * @return the next unique ID
     */
    public static int getNext() {
        return counter++;
    }
}
