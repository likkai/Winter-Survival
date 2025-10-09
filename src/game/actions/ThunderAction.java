package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * <h1>Lightning Dragon Attack Action</h1>
 *
 * Effects of Dragon entering lightning form
 *
 * @author Ethan Yeng
 * @version 1.0.0
 */

public class ThunderAction extends Action {

    private final Random rand = new Random();
    private static final int dmg = 40;

    @Override
    public String execute (Actor actor, GameMap gameMap) {
        //num of hits done by dragon in lightning state 0-3
        int hits = rand.nextInt(3);
        Location here = gameMap.locationOf(actor);
        List<Location> adjacent = new ArrayList<>();

        for (Exit exit : here.getExits()) {
            adjacent.add(exit.getDestination());
        }

        while (hits > 0) {
            Location targetLoc =  adjacent.get(rand.nextInt(adjacent.size()));
            if (targetLoc.containsAnActor()) {
                Actor target = targetLoc.getActor();
                if (target != actor) {
                    target.hurt(dmg);
                    return target + " is electrocuted for " + dmg + " damage by " + actor;
                }
            }
            System.out.printf(actor + " whiffs. " + hits + " hit(s) remain.%n");
            hits--;
        }
        return "The ground around " + actor + " crackles with Electrifying Bolts of Lightning as it misses ";
    }

    @Override
    public String menuDescription (Actor actor) {
        return this.getClass().getName() + "attacks ";
    }
}
