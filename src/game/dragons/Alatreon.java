package game.dragons;

import game.states.FireState;
import game.states.LightningState;
import game.states.SteelState;

/**
 * <h1>Alatreon (Dragon) Constructor Class</h1>
 *
 * Constructor class containing action method and base stats that will be
 * initialised alongside the dragon
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class Alatreon extends Dragon{

    public Alatreon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        addState(new FireState());
        addState(new LightningState());
        addState(new SteelState());
    }

}
