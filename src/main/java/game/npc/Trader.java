package game.npc;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * An abstract class to create a trader which will appear in the map to trade with player
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public abstract class Trader extends Actor {

    /**
     * Abstract constructor for a Trader NPC
     *
     * @param name Name of NPC
     * @param DisplayChar Display Character on the map for NPC
     * @param hp Hitpoints of the NPC
     */
    public Trader(String name, char DisplayChar, int hp) {
        super(name, DisplayChar, hp);
        this.enableAbility(TradeTag.TRADER);
    }

    /**
     * Abstract method to be implemented by child classes to simulate trade action for different traders
     *
     * @param actor Player interacting with the NPC
     * @param offered Item offered by player to trade with
     * @param gameMap Map containing the Player and NPC
     * @return return response line from NPC
     */
    public abstract String performTrade(Actor actor, Item offered, GameMap gameMap);

    /**
     * Method to simulate actions taken by NPCs during the span of game
     *
     * @param actions collection of possible Actions for this Actor
     * @param LastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param gameMap the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return return action taken by NPC
     */
    public Action playTurn (ActionList actions, Action LastAction, GameMap gameMap, Display display) {
        return null;
    }
}
