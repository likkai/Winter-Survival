package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SleepAction;
import game.capabilities.Sleepable;

/**
 * <h1>BedRoll</h1>
 * BedRoll class to represent a BedRoll item.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class BedRoll extends Item implements Sleepable {


    /***
     * Constructor for the BedRoll Class
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public BedRoll(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
    }

    /**
     * Method to describe the bedroll
     * @return A string explaining the bedroll and its function
     */
    @Override
    public String toString() {
        return super.toString() + " - to rest.";
    }

    /**
     * Method to show a list of allowableActions in this location
     * @param location the location of the ground on which the item lies
     * @return A list of allowableActions in this location
     */
    @Override
    public ActionList allowableActions(Location location) {
        ActionList actionList = new ActionList();
        actionList.add(new SleepAction(this));
        return actionList;
    }

    /**
     * Method to show that the bedroll has been slept by the actor
     * @param actor the actor that owns the sleepable
     * @return Method showing that the bedroll has been slept by the actor
     */
    @Override
    public String sleptBy(Actor actor) {

        return this.getClass().getSimpleName() + " is slept by " + actor.getClass().getSimpleName();
    }

}
