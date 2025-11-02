package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Action returns string for dialogue by npc, or any class that calls it
 *
 * @author Ethan Yeng Ke Zhong
 * @version 1.0.0
 */

public class DialogueAction extends Action {

    /**
     * String variable initialised to store dialogue options for NPC trader
     */
    public final String dialogue;

    /**
     * Constructor for dialogue to take in String to print to player
     *
     * @param dialogue String of words by Gemini API according to prompt
     */
    public DialogueAction(String dialogue) {
        this.dialogue = dialogue;
    }

    /**
     * Displays dialogue produced by Gemini API to represent npc trader inviting player to trade
     *
     * @param actor The actor performing the action.
     * @param gameMap The map the actor is on.
     * @return returns the dialogue format for the caller
     */
    @Override
    public String execute(Actor actor, GameMap gameMap) {
        return actor + ": " + dialogue;
    }

    /**
     * A string to be printed back in the menu, ignored as only npc trader will call this, not shown to player
     *
     * @param actor The actor performing the action.
     * @return ignored menu description
     */
    @Override
    public String menuDescription (Actor actor) {
        return "";
    }
}
