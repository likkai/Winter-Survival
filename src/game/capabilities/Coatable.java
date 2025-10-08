package game.capabilities;

import game.CoatingTypes;

/**
 * Coatable interface to represent a coatable.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public interface Coatable {

    /**
     * Method to show that the coatable is coat by a coating types
     * @param coatingTypes the coating types that coat the coatable
     * @return A string that shows that the coatable has been coated
     */
    String coatedBy(CoatingTypes coatingTypes);
}
