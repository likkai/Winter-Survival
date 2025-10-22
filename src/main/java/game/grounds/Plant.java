/**
 * A package that stores all positions
 */
package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import game.Abilities;

/**
 * A class representing Plant
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public abstract class Plant extends Ground {

    /**
     * The age of the plant
     */
    private int age;

    /**
     * The amount of age to increment when a turn has passed
     */
    private final static int INCREMENT = 1;

    /**
     * The age that a plant starts with
     */
    private final static int STARTING_AGE = 0;

    /**
     * The minimum number of age that can be increased
     */
    private final static int MINIMUM_INCREMENT = 1;

    /**
     * Constructor for the Plant class
     *
     * @param displayChar character to display for this type of terrain
     * @param name The name of this tree
     */
    public Plant(char displayChar, String name) {
        super(displayChar, name);
        this.setAge(Plant.getStartingAge());
        this.enableAbility(Abilities.CANNOT_BE_GROWN_ON);
    }

    /**
     * A getter for the Age
     * @return the age of the plant
     */
    public int getAge() {
        return this.age;
    }

    /**
     * A setter for the Age
     * @param age the age of the plant
     */
    public void setAge(int age) {
        if (age>=Plant.getStartingAge()) {
            this.age = age;
        } else {
            throw new IllegalArgumentException("Age must be greater than or equal to 0");
        }
    }

    /**
     * A method to increase the age by a certain amount
     * @param increment the amount of age to increment
     */
    public void incrementAge(int increment) {

        if (increment>=Plant.getMinimumIncrement()) {
            this.age += increment;
        } else {
            throw new IllegalArgumentException("Age must be a positive integer");
        }
    }

    /**
     * A getter for the INCREMENT
     * @return the amount of age to increment when a turn has passed
     */
    public static int getIncrement() {
        return INCREMENT;
    }

    /**
     * A getter for the STARTING_AGE
     * @return The age that a plant starts with
     */
    public static int getStartingAge() {
        return STARTING_AGE;
    }

    /**
     * A getter for the MINIMUM_INCREMENT
     * @return The minimum number of age that can be increased
     */
    public static int getMinimumIncrement() {
        return MINIMUM_INCREMENT;
    }
}
