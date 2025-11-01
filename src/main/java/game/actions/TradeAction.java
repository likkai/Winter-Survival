package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Tradeable;
import game.npc.Trader;

/**
 * Action class for trading to be used by player and traders
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class TradeAction extends Action {

    private final Trader trader;
    private final Item offered;

    public TradeAction(Trader trader, Item offered) {
        this.trader = trader;
        this.offered = offered;
    }

    public String execute(Actor actor, GameMap map) {
        return trader.performTrade(actor, offered, map);
    }

    public String menuDescription(Actor actor) {
        return actor + " trades " + offered.getClass().getSimpleName() + " with " + trader.getClass().getName();
    }
}
