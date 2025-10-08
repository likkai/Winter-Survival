package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.CoatingTypes;
import game.capabilities.Coatable;


/**
 * Coat Action class to represent a Coat action done by an actor.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class CoatAction extends Action {

    /**
     * A coatable object
     */
    private Coatable coatable;

    /**
     * A coating types used on the coatable
     */
    private CoatingTypes coatingTypes;

    /**
     * The item used to coat if present
     */
    private Item itemUsedToCoat;

    /**
     * A constructor for the CoatAction Class
     * @param coatable A coatable object
     * @param coatingTypes A coating types used on the coatable
     * @param itemUsedToCoat The item used to coat if present
     */
    public CoatAction(Coatable coatable, CoatingTypes coatingTypes, Item itemUsedToCoat) {
        setCoatable(coatable);
        setCoatingTypes(coatingTypes);
        setItemUsedToCoat(itemUsedToCoat);
    }

    /**
     * Getter method for coatable attribute
     * @return A coatable object
     */
    private Coatable getCoatable() {
        return coatable;
    }

    /**
     * Getter method for coatingTypes attribute
     * @return A coating types used on the coatable
     */
    private CoatingTypes getCoatingTypes(){
        return coatingTypes;
    }

    /**
     * Setter method for coatable attribute
     * @param coatable A coatable object
     */
    private void setCoatable(Coatable coatable) {
        this.coatable = coatable;
    }

    /**
     * Setter method for coatingTypes attribute
     * @param coatingTypes A coating types used on the coatable
     */
    private void setCoatingTypes(CoatingTypes coatingTypes){
        this.coatingTypes = coatingTypes;
    }

    /**
     * Setter method for itemUsedToCoat attribute
     * @param itemUsedToCoat The item used to coat if present
     */
    private void setItemUsedToCoat(Item itemUsedToCoat){
        this.itemUsedToCoat = itemUsedToCoat;
    }

    /**
     * Method to coat the coatable by the actor
     * If it's an item in the backpack, remove the item from the backpack
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the coatable coat by the coating types
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (itemUsedToCoat != null){
            actor.removeItemFromInventory(itemUsedToCoat);
        }
        return getCoatable().coatedBy(coatingTypes);
    }

    /**
     * Method to provide description of the coat action
     * @param actor The actor performing the action.
     * @return A string showing that the actor will coat the weapon with its coating types
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will coat " + getCoatable().getClass().getSimpleName() + " with " + getCoatingTypes();
    }
}
