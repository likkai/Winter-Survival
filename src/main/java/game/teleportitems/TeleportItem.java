/**
 * A package that stores all teleport items
 */
package game.teleportitems;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Teleportable;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * A class that represents an Item that can be used to teleport
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public abstract class TeleportItem extends Item implements Teleportable {

    /**
     * The list of locations to teleport to
     */
    private List<Location> destinations;

    /**
     * Random number generator
     */
    private final static Random random = new Random();

    /**
     * Constructor for the TeleDoor class
     * @param name the name of the Tele-Door
     * @param destinations the list of locations to teleport to
     */
    public TeleportItem(String name, List<Location> destinations, char displayChar, boolean portable) {
        super(name,displayChar,portable);
        this.setDestinations(destinations);
    }

    /**
     * A getter for the destinations
     * @return the list of locations to teleport to
     */
    public List<Location> getDestinations() {
        return new ArrayList<>(destinations);
    }

    /**
     * A setter for the destinations
     * @param destinations the list of locations to teleport to
     */
    public void setDestinations(List<Location> destinations) {
        this.destinations = destinations;
    }

    /**
     * A method to get the first destination in the destinations list
     * @return the first destination in the destinations list
     */
    public Location getFirstDestination() {
        return this.getDestinations().get(0);
    }

    /**
     * A getter for the random number generator
     * @return the random number generator
     */
    public Random getRandom() {
        return random;
    }

    public String getTeleportString(Actor actor, Location destination){
        return actor + " attempts to teleport to " + destination + " using " + this;
    }
}
