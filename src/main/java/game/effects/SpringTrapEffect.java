package game.effects;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

/**
 * SpringTrapEffect class to represent a SpringTrapEffect that implements TrapEffect.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public class SpringTrapEffect implements TrapEffect{

    /**
     * The distance that the spring trap can bounce
     */
    private static final int SPRING_DISTANCE = 3;

    private final Random random = new Random();

    /**
     * This method checks if there are any available positions it can bounce to.
     * If there are, it will choose the random available positions and bounce to it.
     * The bouncing distance is 3
     *
     * @param target the actor that triggered the trap
     * @param location the location of the trap
     * @return A string that shows what happens after it triggered the trap
     */
    public String apply(Actor target, Location location){
        GameMap map = location.map();
        List<Exit> exits = location.getExits();
        if(exits.isEmpty()){
            return target + " triggered the spring trap but there is no way to go.";
        }
        Exit randomExit = exits.get(random.nextInt(exits.size()));
        Location destination = randomExit.getDestination();

        if(!destination.canActorEnter(target) || destination.containsAnActor() || destination.getGround().blocksThrownObjects()){
            return target + " triggered the spring trap but there is no way to go.";
        }

        for (int i = 1; i < SPRING_DISTANCE; i++){
            int dist_x, dist_y;
            dist_x = destination.x() - location.x();
            dist_y = destination.y() - location.y();
            int new_x, new_y;
            new_x = destination.x() + dist_x;
            new_y = destination.y() + dist_y;
            if(map.getXRange().contains(new_x) && map.getYRange().contains(new_y)){
                Location next = map.at(new_x, new_y);
                if(next.canActorEnter(target) && !next.containsAnActor()){
                    destination = next;
                } else {
                    break;
                }
            } else {
                break;
            }
        }

        Action bounce = destination.getMoveAction(target, " due to spring trap", randomExit.getHotKey());
        if (bounce != null){
            bounce.execute(target, map);
            return target + " triggered the trap and was thrown away to a new destination";
        }
        return target + " triggered the spring trap but there is no way to go.";
    }
}
