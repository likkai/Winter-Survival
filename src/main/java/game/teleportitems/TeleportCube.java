/**
 * A package that stores all teleport items
 */
package game.teleportitems;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;

import java.util.List;

/**
 * A class that represents a teleport cube
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class TeleportCube extends TeleportItem {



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
     * @param destinations the location to teleport to
     */
    public TeleportCube(String name, List<Location> destinations) {
        super(name,destinations,'□',true);
    }

    /**
     * A getter for the SUCCESS_CHANCE
     * @return the % chance of a successful teleport
     */
    private int getSuccessChance(){
        return SUCCESS_CHANCE;
    }

    /**
     * A getter for the TOTAL_CHANCE
     * @return the total % chance of a teleport
     */
    private int getTotalChance(){
        return TOTAL_CHANCE;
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
        actionsList.add(Teleportable.generateTeleportAction(this.getFirstDestination(),owner,this));
        return actionsList;
    }

    /**
     * A method to generate the outcome of the teleport attempt
     * @return a boolean representing if the teleportation was a success or a failure, true if success, false if failure
     */
    @Override
    public boolean generateTeleportOutcome() {
        double successfulRoll = this.getRandom().nextDouble(this.getTotalChance());
        return successfulRoll >= this.getSuccessChance();
    }

    /**
     * A method to show the actor teleporting using the teleport cube
     * Additionally activates all effects that trigger upon the use of the teleport cube
     * @param actor the actor using this teleport cube
     * @param map the map that the actor is in
     * @param destination the destination of the teleportation
     * @return a string that shows the actor using the teleport cube
     */
    @Override
    public String teleportedBy(Actor actor, GameMap map,Location destination) {

        return this.getTeleportString(actor,destination);
    }
}
