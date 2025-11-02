package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CommonAttributes;
import game.actions.EatAction;
import game.actions.TradeAction;
import game.npc.TradeTag;
import game.npc.TradeType;
import game.npc.Trader;

/**
 * Meat Class to represent class for meat item which can be traded with traders
 *
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class Meat extends Item implements game.capabilities.Edible {

    /**
     * An integer set to determine amount of HP increased when consuming cooked meat/steak
     */
    private static final int HEALTH_INCREASED = 40;

    /**
     * An integer set to determine amount of warmth increased when consuming cooked meat/steak
     */
    private static final int WARMTH_INCREASE = 10;

    /**
     * Constructor for Meat object alongside the state of it (Raw/Cooked)
     *
     * @param name Name of object to be seen by player
     * @param DisplayChar Display character to be shown when placed on map
     * @param Portable Boolean to determine if can be placed on map
     * @param edible State of Meat, being raw or cooked
     */
    public Meat(String name, char DisplayChar, boolean Portable, Edible edible) {
        super(name, DisplayChar, Portable);
        this.enableAbility(TradeType.MEAT);
        if (edible == game.items.Edible.RAW) {
            this.enableAbility(game.items.Edible.RAW);
        } else if (edible == game.items.Edible.COOKED) {
            this.enableAbility(game.items.Edible.COOKED);
        }
    }

    /**
     * Method to simulate consuming food, increasing stats and HP
     *
     * @param actor the actor that owns the edible
     * @return return String of effect of food
     */
    public String ateBy(Actor actor) {
        actor.heal(HEALTH_INCREASED);
        String outcome = actor + " ate this " + this + " and regained health";

        // Only players have hydration level
        if (actor.hasAbility(Abilities.IS_PLAYER)) {
            actor.modifyAttribute(CommonAttributes.WARMTH_LEVEL, ActorAttributeOperation.INCREASE, WARMTH_INCREASE);
            outcome += " and warmth level.";
        }

        actor.removeItemFromInventory(this);
        return outcome;
    }

    /**
     * Method to return list of actions that is allowed when owner is in possesion of this item
     *
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return list of actions given to the player
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        if(this.hasAbility(Edible.COOKED)) {
            actionList.add(new EatAction(this));
        }

        if (owner != null) {
            Location here = map.locationOf(owner);
            for (Exit exit: here.getExits()) {
                Location destination = exit.getDestination();
                if (destination.containsAnActor()) {
                    Trader trader = destination.getActorAs(Trader.class);
                    if (trader != null && trader.hasAbility(TradeTag.TRADER)) {
                        actionList.add(new TradeAction(trader, this));
                    }
                }
            }
        }
        return actionList;
    }
}
