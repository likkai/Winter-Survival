package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

import java.util.List;

/**
 * <h1>Fire Dragon Attack Action</h1>
 *
 * Effects of Dragon entering fire form
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class InfernoAction extends Action {

    private List<Actor> actors;

    public InfernoAction(List<Actor> actors) {
        this.actors = actors;
    }

    @Override
    public String execute (Actor actor, GameMap gameMap) {
        for  (Actor hit : actors) {
            hit.hurt(20);
            return actor + " has been hit by the flames spit out by " + actor.getClass().getName();
        }
        return actor + " scorches its surroundings with flames";
    }

    @Override
    public String menuDescription(Actor actor) {
        return null;
    }
}
