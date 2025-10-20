package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.actions.DrinkAction;
import game.capabilities.Drinkable;
import game.players.PlayerAttributes;

/**
 * <h1>Bottle</h1>
 * Bottle class to represent a Bottle item.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class Bottle extends Item implements Drinkable {

    /**
     * Constant to represent the maximum amount of uses of each bottle
     */
    private static final int MAXIMUM_USES = 5;

    /**
     * This indicates the amount of times the Player can drink from this bottle
     */
    private int uses;

    /**
     * Constant to represent how much hydration level can be increased every time it's been drunk by the actor
     */
    private static final int INCREASE_HYDRATION_LEVEL = 4;
    /***
     * Constructor for the Bottle Class
     *  @param name the name of this Item
     * @param displayChar the character to use to represent this item if it is on the ground
     * @param portable true if and only if the Item can be picked up
     */
    public Bottle(String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        setUses(MAXIMUM_USES);

    }

    /**
     * Method to describe the bottle
     * @return A string describing the bottle object and its function and how many uses remaining
     */
    @Override
    public String toString() {
        return super.toString() + " - to drink and have " + uses + " uses left.";
    }

    /**
     * Method to check if the bottle can be drunk
     * @return true if the bottle has more than 0 uses left
     */
    @Override
    public boolean canDrink() {
        return getUses() > 0;
    }

    /**
     * Method to show that the bottle has been drunk by the camper
     * @param actor the actor that owns the item
     * @return A string showing that the bottle has been drunk by the actor and how many hydration levels has been
     *         increased
     */
    @Override
    public String drunkBy(Actor actor) {
        setUses(getUses() - 1);
        String description = this.getClass().getSimpleName() + " is drunk by " + actor;

        // Only players can gain hydration levels from drinking the bottle
        // Animal drinking it will have no effect
        if (actor.hasAbility(Abilities.IS_PLAYER)) {
            actor.modifyAttribute(PlayerAttributes.HYDRATION_LEVEL, ActorAttributeOperation.INCREASE, INCREASE_HYDRATION_LEVEL);
            return description + " and gain " + INCREASE_HYDRATION_LEVEL + " hydration levels.";
        }

        return description + " but has no effect.";
    }

    /**
     * Method to show a list of allowableActions that the camper can make on this Bottle
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return a list of allowableActions that the camper can make on this Bottle
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        if (canDrink()) {
            actionList.add(new DrinkAction(this));
        }
        return actionList;
    }

    /**
     * Getter method for uses attribute
     * @return The amount of times the Player can drink from this bottle
     */
    private int getUses() {
        return uses;
    }

    /**
     * Setter method for uses attribute
     * @param uses The current uses remaining
     */
    private void setUses(int uses) {
        this.uses = uses;
    }
}
