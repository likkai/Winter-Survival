package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Tameable;

/**
 * <h1>TameAction</h1>
 * Tame Action class to represent a tame action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class TameAction extends Action {

    /**
     * The tameable that is about to be tamed
     */
    private Tameable tameable;
    /**
     * The item used to tame the animal
     */
    private Item item;

    /**
     * Constructor for the class
     * @param tameable The tameable that is about to be tamed
     * @param item The item used to tame the animal
     */
    public TameAction(Tameable tameable, Item item ) {
        setTameable(tameable);
        setItem(item);
    }

    /**
     * Getter method for item attribute
     * @return The item used to tame the animal
     */
    public Item getItem() {
        return item;
    }

    /**
     * Setter method for item attribute
     * @param item The item used to tame the animal
     */
    public void setItem(Item item) {
        this.item = item;
    }

    /**
     * Getter method for tameable attribute
     * @return The tameable that is about to be tamed
     */
    public Tameable getTameable() {
        return tameable;
    }

    /**
     * Setter method for tameable attribute
     * @param tameable The tameable that is about to be tamed
     */
    public void setTameable(Tameable tameable) {
        this.tameable = tameable;
    }

    /**
     * Method to show the description of the tame action
     * @param actor The actor performing the action.
     * @return A string showing the that the actor can tame this tameable with this item
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " can tame this " + getTameable().getClass().getSimpleName() + " with "+
                getItem().getClass().getSimpleName()+" to be a pet.";
    }

    /**
     * Method to show that the actor tame the tameable
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the tameable has been tamed by the actor using the item
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return getTameable().tamedBy(actor,getItem());
    }
}
