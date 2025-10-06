package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;

public class LightningStateBehaviour implements Behaviour {

    public Action generateAction (Actor actor, GameMap gameMap) {
        return new DoNothingAction();
    }

}
