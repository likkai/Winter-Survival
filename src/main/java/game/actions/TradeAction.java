package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.npc.Trader;

/**
 * Action class for trading to be used by player and traders
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class TradeAction extends Action {

    /**
     * Intended target to trade with when calling action
     */
    private final Trader trader;

    /**
     * Intended object to trade using (What player wants to trade using)
     */
    private final Item offered;

    /**
     * Constructor for TradeAction
     *
     * @param trader npc intended to trade with by player
     * @param offered offered item to trade with by player
     */
    public TradeAction(Trader trader, Item offered) {
        this.trader = trader;
        this.offered = offered;
    }

    /**
     * Method to start trading action between player and npc trader, calling trade method in trader class
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return calls the performTrade method in each trader
     */
    public String execute(Actor actor, GameMap map) {
        return trader.performTrade(actor, offered, map);
    }

    /**
     * A string to be printed back in the menu
     *
     * @param actor The actor performing the action.
     * @return returns a description in the menu
     */
    public String menuDescription(Actor actor) {
        return actor + " trades " + offered.getClass().getSimpleName() + " with " + trader.getClass().getName();
    }
}
