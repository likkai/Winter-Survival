package game.npc;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.TradeAction;
import game.capabilities.Tradeable;

import java.util.Random;

public class WeaponTrader extends Trader{

    public WeaponTrader() {
        super("Godfrey Knight", 'G', 1000);
    }

    @Override
    public String performTrade(Actor actor, Item offered, GameMap gameMap) {
        return null;
    }

    @Override
    public Action playTurn(ActionList actions, Action LastAction, GameMap gameMap, Display display){
        return null;
    }
}
