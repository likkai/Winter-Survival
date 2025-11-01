package game.capabilities;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.npc.TradeType;

/**
 * Interface representing a Tradeable
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public interface Tradeable{
    default String displayName() {return this.getClass().getSimpleName();}
}
