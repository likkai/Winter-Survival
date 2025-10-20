package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.grounds.Rock;

/**
 * <h1>CreateRockAction</h1>
 * Attack Action class to represent an Attack action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class CreateRockAction extends Action {

    /**
     * The location to create the rock
     */
    private Location location;

    /**
     * Constructor for the CreateRockAction class
     * @param location The location to create the rock
     */
    public CreateRockAction(Location location) {
        setLocation(location);
    }

    /**
     * Getter method for location
     * @return The location to create the rock
     */
    public Location getLocation() {
        return location;
    }

    /**
     * Setter method for location
     * @param location The location to create the rock
     */
    public void setLocation(Location location) {
        this.location = location;
    }

    /**
     * Method to set the ground of the location to Rock
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing the actor has placed a rock at this location
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        getLocation().setGround(new Rock());
        return "The " + actor + " has placed a Rock at this "+getLocation();
    }

    /**
     * Menu to describe the CreateRockAction
     * @param actor The actor performing the action.
     * @return A string saying that the actor can place a rock in this location
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor +" can place a rock in this "+ location;
    }
}
