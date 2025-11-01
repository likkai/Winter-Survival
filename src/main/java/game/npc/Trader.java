package game.npc;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Tradeable;

/**
 * An abstract class to create a trader which will appear in the map to trade with player
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public abstract class Trader extends Actor {

    public Trader(String name, char DisplayChar, int hp) {
        super(name, DisplayChar, hp);
        this.enableAbility(TradeTag.TRADER);
    }

    public abstract String performTrade(Actor actor, Item offered, GameMap gameMap);

    public Action playTurn (ActionList actions, Action LastAction, GameMap gameMap, Display display) {
        return null;
    }
}
