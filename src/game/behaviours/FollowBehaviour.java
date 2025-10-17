package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

/**
 * <h1>FollowBehaviour</h1>
 * FollowBehaviour class to represent a behaviour to follow the target
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class FollowBehaviour implements Behaviour {

    /**
     * Constant to show the Priority of the behaviour
     */
    private static final int PRIORITY = 2;
    /**
     * The target to follow
     */
    private final Actor target;

    /**
     * Constructor for the class
     * @param subject the Actor to follow
     */
    public FollowBehaviour(Actor subject) {
        this.target = subject;
    }

    public Actor getTarget() {
        return target;
    }

    /**
     * Method to generate move action to follow the target
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return Move action to allow actor to follow the target
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        if(!map.contains(getTarget()) || !map.contains(actor))
            return null;

        Location here = map.locationOf(actor);
        Location there = map.locationOf(getTarget());

        int currentDistance = distance(here, there);
        for (Exit exit : here.getExits()) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(actor)) {
                int newDistance = distance(destination, there);
                if (newDistance < currentDistance) {
                    return new MoveActorAction(destination, exit.getName());
                }
            }
        }

        return null;
    }

    /**
     * Compute the Manhattan distance between two locations.
     *
     * @param a the first location
     * @param b the first location
     * @return the number of steps between a and b if you only move in the four cardinal directions.
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }

    /**
     * Get the priority of this behaviour.
     * @return the priority of this behaviour
     */
    public static int getPriority() {
        return PRIORITY;
    }
}
