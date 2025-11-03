package game;

import java.util.List;
import java.util.Random;

/**
 * A class that is used to choose a random element from a collection.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class RandomElement {

    private static final Random random = new Random();

    // Private constructor to prevent instantiation
    private RandomElement() {}

    /**
     * Choose a random element from the given list.
     *
     * @param list the list to choose from
     * @return a random element from the list, or null if the list is empty
     */
    public static <T> T choice(List<T> list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(random.nextInt(list.size()));
    }
}
