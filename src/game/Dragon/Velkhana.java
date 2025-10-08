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
        this.addStates(new WindState());
        this.addStates(new IceState());
        this.addStates(new EarthState());
    }

    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        for (State state: getStates()) {
            Behaviour stateBehaviour = state.getBehaviour();
            Action action = stateBehaviour.generateAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
    }

}
