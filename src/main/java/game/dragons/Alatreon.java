package game.dragons;

import game.states.FireState;
import game.states.LightningState;
import game.states.SteelState;

/**
 * <h1>Alatreon (Dragon) Constructor Class</h1>
 *
 * Constructor class containing action method and base stats that will be
 * initialised alongside the dragon
 * This dragon will be initialised with 3 states being Fire State, Lightning State
 * and Steel State, all having different effects.
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class Alatreon extends Dragon{

    /**
     * Constructor for the Alatreon class
     * @param name The name of the Alatreon
     * @param displayChar the character that will represent the Alatreon in the display
     * @param hitPoints The Alatreon's starting hit point
     */
    public Alatreon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        addState(new LightningState());
        addState(new FireState());
        addState(new SteelState());
    }

}
