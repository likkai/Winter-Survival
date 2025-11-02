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
import game.items.Edible;
import game.weapons.Axe;
import game.weapons.Bow;
import game.weapons.Torch;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * WeaponTrader class extending off abstract trader class to represent Weapon Trader NPC
 *
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class WeaponTrader extends Trader{

    /**
     * Constructor for Weapon Trader NPC
     */
    public WeaponTrader() {
        super("Godfrey Knight", 'G', 1000);
    }

    /**
     * Method to simulate action of performing trade, to be called by TradeAction class for each individual NPC
     *
     * @param actor Player interacting with the NPC
     * @param offered Item offered by player to trade with
     * @param gameMap Map containing the Player and NPC
     * @return return response line from NPC
     */
    @Override
    public String performTrade(Actor actor, Item offered, GameMap gameMap) {

        List<Item> choices = new ArrayList<>();
        choices.add(new Bow()); choices.add(new Axe()); choices.add(new Torch());
        Random rand = new Random();
        Item ware = choices.get(rand.nextInt(choices.size()));

        if (!offered.hasAbility(TradeType.MEAT)){
            return this.name + ": I only want to trade for Meat.";
        }

        if (!actor.getItemInventory().contains(offered)) {
            return this.name + ": You do not have meat to trade for.";
        }

        if (offered.hasAbility(Edible.RAW) && !offered.hasAbility(Edible.COOKED)){
            actor.removeItemFromInventory(offered);
            actor.addItemToInventory(ware);
            return this + ": Pleasure doing business, here is your " + ware.getClass().getSimpleName();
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
    public Action playTurn(ActionList actions, Action LastAction, GameMap gameMap, Display display){

        Actor adjacentPlayer = null;
        String dialogue = "Game for wares, deal?";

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
                    "You are representing a npc Weapon trader, that wants to barter for meat using Cooked meat/Steaks " +
                            "from the player. Give me a sentence about 10-15 words long, trying to get the interest of " +
                            "adventurers in the area. For example 'Hi adventurer, could I interest you in this assortment " +
                            "of weapons for some raw meat?'",
                    null
            );

            if (r1 != null) {
                dialogue = r1.text();
            }
        } catch (Exception e) {
            dialogue = this.name + ": Weapons for your game? Come Trade!!";
        }

        return new DialogueAction(dialogue);
    }
}
