/**
 * A package that stores all actionable
 */
package game.actionables;

/**
 * An interface representing a flammable
 */
public interface Flammable {

    /**
     * A method that represents the flammable burning
     * @param damage the damage done to the flammable per tick
     */
    void burn(int damage);
}

