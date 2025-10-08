package game.Dragon;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.states.EarthState;
import game.states.IceState;
import game.states.State;
import game.states.WindState;

public class Velkhana extends Dragon{

    public Velkhana(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addState(new WindState());
        this.addState(new IceState());
        this.addState(new EarthState());
    }


}
