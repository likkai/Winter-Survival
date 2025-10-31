package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Action class for trading to be used by player and traders
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class TradeAction extends Action {

    public String execute(Actor actor, GameMap map) {
        return "TradeAction.execute";
    }

    public String menuDescription(Actor actor) {
        return "";
    }
}
