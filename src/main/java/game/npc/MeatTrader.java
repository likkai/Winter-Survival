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
import game.items.Meat;

public class MeatTrader extends Trader {

    public MeatTrader() {
        super("Fitzroy Wickham", 'f', 1000);
    }

    @Override
    public String performTrade(Actor actor, Item offered, GameMap gameMap) {
        if (!offered.hasAbility(TradeType.MEAT)){
            return this.name + ": I only want to trade for Meat.";
        }

        if (!actor.getItemInventory().contains(offered)) {
            return this.name + ": You do not have meat to trade for.";
        }

        if (offered.hasAbility(Edible.RAW) && !offered.hasAbility(Edible.COOKED)){
            actor.removeItemFromInventory(offered);
            actor.addItemToInventory(new Meat("Cooked Meat", '~', true, Edible.COOKED));
            return this + ": Pleasure doing business, you've received a piece of cooked meat";
        } else {
            return this + ": I only want to trade for raw meat.";
        }

    }

    @Override
    public Action playTurn (ActionList actions, Action LastAction, GameMap gameMap, Display display) {

        Actor adjacentPlayer = null;
        String dialogue = "Cooked meat for game, deal?";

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
                    "You are representing a npc Meat trader, that wants to barter for meat using Cooked meat/Steaks " +
                            "from the player. Give me a sentence about 10-15 words long, trying to get the interest of " +
                            "adventurers in the area. For example 'Hi adventurer, could I interest you in this cooked " +
                            "steak for the raw one you have'",
                    null
            );

            if (r1 != null) {
                dialogue = r1.text();
            }
        } catch (Exception e) {
            dialogue = this.name + ": Cooked meat for your game? Come Trade!!";
        }

        return new DialogueAction(dialogue);
    }

}
