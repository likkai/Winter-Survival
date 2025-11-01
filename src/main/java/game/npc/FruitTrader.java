package game.npc;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.capabilities.Tradeable;
import game.fruits.YewBerry;
import game.items.Meat;

public class FruitTrader extends Trader {

    private static final int fruitPerMeat = 5;

    public FruitTrader() {
        super("Knox Barker", 'K', 1000);
    }

    @Override
    public String performTrade(Actor player, Item item, GameMap gameMap) {
        if(!item.hasAbility(TradeType.MEAT)) {
            return this.name + ": I only want to trade for Meat.";
        }

        if (!player.getItemInventory().contains(item)) {
            return this.name + ": You do not have meat to trade for.";
        }

        for (int i = 0; i < fruitPerMeat; i++) {
            player.addItemToInventory(new YewBerry());
        }

        return this.name + ": Pleasure doing business, you've received " + fruitPerMeat + " Yew berries";
    }

    @Override
    public Action playTurn (ActionList actions, Action LastAction, GameMap gameMap, Display display) {
        Location here = gameMap.locationOf(this);
        for (Exit exits : here.getExits()) {
            Location here2 = exits.getDestination();
            if (here2.containsAnActor()) {
                Actor player = here.getActor();
                if (player.hasAbility(Abilities.IS_PLAYER)) {
                    //random voice lines
                    return null;
                }
            }
        }
        return null;
    }
}
