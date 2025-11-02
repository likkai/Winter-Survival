package game.npc;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.actions.DialogueAction;
import game.fruits.YewBerry;
import game.items.Edible;

/**
 * FruitTrader class extending off abstract trader class to represent Fruit Trader NPC
 *
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class FruitTrader extends Trader {

    /**
     * Set integer of number of fruit to be given to player, when trading with a piece of meat
     */
    private static final int fruitPerMeat = 3;

    /**
     * Constructor for fruit trader NPC
     */
    public FruitTrader() {
        super("Knox Barker", 'K', 1000);
    }


    /**
     * Method to simulate action of performing trade, to be called by TradeAction class for each individual NPC
     *
     * @param player Player interacting with the NPC
     * @param item Item offered by player to trade with
     * @param gameMap Map containing the Player and NPC
     * @return return response line from NPC
     */
    @Override
    public String performTrade(Actor player, Item item, GameMap gameMap) {
        if(!item.hasAbility(TradeType.MEAT)) {
            return this.name + ": I only want to trade for Meat.";
        }

        if (!player.getItemInventory().contains(item)) {
            return this.name + ": You do not have meat to trade for.";
        }

        if (item.hasAbility(Edible.RAW) && !item.hasAbility(Edible.COOKED)){
            player.removeItemFromInventory(item);
            for (int i = 0; i < fruitPerMeat; i++) {
                player.addItemToInventory(new YewBerry());
            }
            return this.name + ": Pleasure doing business, you've received " + fruitPerMeat + " Yew berries";
        } else {
            return this + ": I only want to trade for raw meat.";
        }

    }

    /**
     * Implements Gemini API to create voicelines and dialogue to interest the player during the game
     *
     * @param actions collection of possible Actions for this Actor
     * @param LastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param gameMap the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return return action taken by NPC
     */
    @Override
    public Action playTurn (ActionList actions, Action LastAction, GameMap gameMap, Display display) {

        Actor adjacentPlayer = null;
        String dialogue = "Coating berries for meat, deal?";

        Location here = gameMap.locationOf(this);
        for (Exit exits : here.getExits()) {
            Location here2 = exits.getDestination();
            if (here2.containsAnActor()) {
                Actor player = here2.getActor();
                if (player.hasAbility(Abilities.IS_PLAYER)) {
                    adjacentPlayer = player;
                }
            }
        }

        if (adjacentPlayer == null) {
            return new DoNothingAction();
        }

        try {
            Client client = new Client();
            GenerateContentResponse r1 = client.models.generateContent(
                    "gemini-2.5-flash",
                    "You are representing a npc Fruit trader, that wants to barter for meat using Fruits that can be " +
                            "used for coating weapons from the player. Give me a sentence about 10-15 words long, trying " +
                            "to get the interest of adventurers in the area. For example 'Hi adventurer, would you like " +
                            "to trade a piece of meat that you have for a couple of yew berries?'",
                    null
            );

            if (r1 != null) {
                dialogue = r1.text();
            }
        } catch (Exception e) {
            dialogue = this.name + ": Coating Berries for meat? Come Trade!!";
        }

        return new DialogueAction(dialogue);
    }
}
