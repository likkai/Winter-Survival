package game.states.stateBehaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.ThunderAction;

public class LightningStateBehaviour implements Behaviour {

    @Override
    public Action generateAction (Actor actor, GameMap gameMap) {
        return new ThunderAction();
    }

}
