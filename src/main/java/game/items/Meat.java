package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.CommonAttributes;
import game.actions.EatAction;
import game.capabilities.Tradeable;
import game.players.PlayerAttributes;

/**
 * Meat Class to represent class for meat item which can be traded with traders
 * @author Ethan
 * @version 1.0.0
 */

public class Meat extends Item implements game.capabilities.Edible {

    private static int HEALTH_INCREASED = 40;
    private static int WARMTH_INCREASE = 10;

    public Meat(String name, char DisplayChar, boolean Portable) {
        super(name, DisplayChar, Portable);
        this.enableAbility(Edible.RAW);
    }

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

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        if(this.hasAbility(Edible.COOKED)) {
            actionList.add(new EatAction(this));
        }
        return actionList;
    }
}
