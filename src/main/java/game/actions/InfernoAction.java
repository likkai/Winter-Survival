package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.statuses.BurnStatus;

import java.util.List;

/**
 * <h1>Fire Dragon Attack Action / Inferno Action</h1>
 *
 * Effects of Dragon entering fire form
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class InfernoAction extends Action {

    /**
     * A list of actors saved by constructor for actors nearby that can be hit
     */
    private final List<Actor> actors;

    /**
     * A preset number that dictates damage dealt by this action
     */
    private static final int dmg = 20;

    /**
     * Constructor for the action that takes in the list of actors that can be hit
     * @param actors List of actors that can be hit in the radius
     */
    public InfernoAction(List<Actor> actors) {
        this.actors = actors;
    }

    /**
     * Method to attack all around actor with "fire"
     * @param actor The actor performing the action.
     * @param gameMap The map the actor is on.
     * @return A string showing the actor has attacked around it
     */
    @Override
    public String execute (Actor actor, GameMap gameMap) {
        for (Actor hit : actors) {
            hit.hurt(dmg);
            hit.addStatus(new BurnStatus(5,2));
            System.out.printf(hit + " has been burned by the flames spit out by " + actor + "\n");
        }
        return actor + " scorches its surroundings with flames";
    }

    /**
     * Menu to describe the ThunderAction performed by dragon
     * @param actor The actor performing the action.
     * @return A string saying that the actor can place a rock in this location
     */
    @Override
    public String menuDescription(Actor actor) {
        return this.getClass().getName() + "attacks ";
    }
}
