package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;

/**
 * <h1>AttackBehaviour</h1>
 * Attack Behaviour class to represent a behaviour to attack first surrounding actor
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class AttackBehaviour implements Behaviour {

    /**
     * Constant to show the priority of this behaviour
     */
    private static final int PRIORITY = 1;

    /**
     * Method to generate attack action on the first target it founds when getting surrounding actors
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return Attack Action where the target is the first actor found
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        for (Exit exit : map.locationOf(actor).getExits()) {
            if(exit.getDestination().containsAnActor()){
                Actor target = exit.getDestination().getActor();
                return new AttackAction(target,exit.getName());

            }
        }
        return null;
    }

    /**
     * Get the priority of this behaviour.
     * @return the priority of this behaviour
     */
    public static int getPriority() {
        return PRIORITY;
    }
}
