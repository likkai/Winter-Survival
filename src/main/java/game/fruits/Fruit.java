package game.fruits;

import edu.monash.fit2099.engine.items.Item;
import game.Abilities;
import game.capabilities.Edible;

/**
 * <h1>Fruit</h1>
 * Fruit abstract class to represent a Fruit.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public abstract class Fruit extends Item implements Edible{


    /***
     * Constructor.
     *  @param name the name of this Fruit
     * @param displayChar the character to use to represent this Fruit if it is on the ground
     * @param portable true if and only if the Fruit can be picked up
     */
    public Fruit(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.enableAbility(Abilities.CAN_TAME);
    }


}
