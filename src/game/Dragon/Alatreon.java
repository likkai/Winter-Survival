package game.Dragon;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.FireState;
import game.states.LightningState;
import game.states.State;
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
