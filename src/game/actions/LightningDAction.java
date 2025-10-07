package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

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

public class LightningDAction extends Action {

    Random rand = new Random();
    private List<Actor> actors;
    private List<Location> location;

    public LightningDAction(List<Location> locations) {
        this.location = locations;
    }

    @Override
    public String execute (Actor actor, GameMap gameMap) {
        //num of hits done by dragon in lightning state 0-3
        int hits = rand.nextInt(3);

        while (hits > 0) {
            for (Location location : location) {
                if (location.containsAnActor()) {
                    for (Actor hit : actors) {
                        hit.hurt(40);
                    }
                }
            }
            hits--;
        }
        return null;
    }

    @Override
    public String menuDescription (Actor actor) {
        return this.getClass().getName() + "attacks ";
    }
}
