package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.statuses.TamedStatus;

import java.util.List;

/**
 * <h1>ProtectBehaviour</h1>
 * ProtectBehaviour class to represent a behaviour to protect the protectee by attacking actor in protectee surrounding
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class ProtectBehaviour implements Behaviour {

    /**
     * Priority of this behaviour
     */
    private static final int PRIORITY = 1;
    /**
     * The person to be protected
     */
    private Actor protectee;
    /**
     * The radius around the protectee that will trigger the protector to attack the actors around the protectee
     */
    public static final int RADIUS = 1;

    /**
     * Constructor for the class
     * @param protectee The person to be protected
     */
    public ProtectBehaviour(Actor protectee) {
        setProtectee(protectee);
    }

    /**
     * Getter method for the protectee attribute
     * @return The person to be protected
     */
    public Actor getProtectee() {
        return protectee;
    }

    /**
     * Setter method for the protectee attribute
     * @param protectee The person to be protected
     */
    public void setProtectee(Actor protectee) {
        this.protectee = protectee;
    }

    /**
     * Method to generate attack action to attack the first target around the protectee
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return An attack action to attack the first target around the protectee
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        Location here = map.locationOf(getProtectee());
        List<Location> nearbyLocations = here.getNearbyLocations(RADIUS);
        for (Location location : nearbyLocations) {
            if (location.containsAnActor()) {
                Actor target = location.getActor();
                if (!target.hasStatus(TamedStatus.class) && !target.equals(getProtectee())) {
                    return new AttackAction(target);
                }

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
