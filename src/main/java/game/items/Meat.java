package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.TradeAction;
import game.capabilities.Tradeable;

/**
 * Meat Class to represent class for meat item which can be traded with traders
 * @author Ethan
 * @version 1.0.0
 */

public class Meat extends Item implements Tradeable {

    public Meat(String name, char DisplayChar, boolean Portable) {
        super(name, DisplayChar, Portable);
    }

    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionList = new ActionList();
        actionList.add(new TradeAction(this));
        return actionList;
    }
}
