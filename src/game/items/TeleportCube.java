/**
 * A package that stores all actionable
 */
package game.items;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;

import java.util.Random;

/**
 * A class that represents a teleport cube
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class TeleportCube extends Item implements Teleportable {

    /**
     * Random number generator
     */
    private final Random random = new Random();

    /**
     * The location to teleport to
     */
    private final Location destination;

    /**
     * The % chance of a successful teleport
     */
    private static final int SUCCESS_CHANCE = 50;

    /**
     * The total % chance of a teleport
     */
    private static final int TOTAL_CHANCE = 100;

    /**
     * Constructor for the TeleportCube class
     * @param name the name of the teleport cube
     * @param destination the location to teleport to
     */
    public TeleportCube(String name, Location destination) {
        super(name,'□',true);
        this.destination = destination;
    }

    /**
     * List of allowable actions that the teleport cube can perform to its owner
     * or to the current map while being carried by an actor
     *
     * @param owner the actor that owns the teleport cube
     * @param map the map where the actor is performing the action on
     * @return an unmodifiable list of Actions
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionsList = new ActionList();
        actionsList.add(Teleportable.generateTeleportAction(destination,owner,this));
        return actionsList;
    }

    /**
     * A method to generate the outcome of the teleport attempt
     * @return a boolean representing if the teleportation was a success or a failure, true if success, false if failure
     */
    @Override
    public boolean generateTeleportOutcome() {
        double successfulRoll = random.nextDouble(TOTAL_CHANCE);
        return successfulRoll >= SUCCESS_CHANCE;
    }

    /**
     * A method to show the actor teleporting using the teleport cube
     * @param actor the actor using this teleport cube
     * @param map the map that the actor is in
     * @param destination the destination of the teleportation
     * @return a string that shows the actor using the teleport cube
     */
    @Override
    public String teleportedBy(Actor actor, GameMap map,Location destination) {

        return actor + " attempts to teleport to " + destination + " using " + this;
    }
}
