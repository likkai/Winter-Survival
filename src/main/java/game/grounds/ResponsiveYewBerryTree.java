package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.RandomElement;
import game.fruits.YewBerry;

import java.util.List;
import java.util.Random;

/**
 * A class representing a Responsive Yew Berry Tree that behaves like a regular Yew Berry Tree.
 * Except it will only drop fruits if there are actors nearby.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class ResponsiveYewBerryTree extends YewBerryTree {

    private static final Random random = new Random();

    /**
     * Constructor.
     *
     * @param displayChar character to display for this tree
     * @param name The name of this tree
     */
    public ResponsiveYewBerryTree(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * This tree only drops fruit if there are actors in its surrounding locations.
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        boolean actorNearby = false;
        List<Exit> exits = location.getExits();

        // Check whether there are any actors in the surrounding locations
        for (Exit exit : exits) {
            if (exit.getDestination().containsAnActor()) {
                actorNearby = true;
                break;
            }
        }

        // Drop fruit to a random location if there is an actor nearby
        if (actorNearby) {
            Exit randomExit = RandomElement.choice(exits);
            if (randomExit == null) {
                return;
            }

            Location randomLocation = randomExit.getDestination();
            randomLocation.addItem(new YewBerry());
        }
    }
}
