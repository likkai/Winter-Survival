package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.animals.Bear;
import game.animals.Deer;
import game.maps.MapIdentity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Meadows class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Meadows extends Ground {

    private int rounds = 0;
    private static final Random random = new Random();
    private MapIdentity identity;

    /**
     * Constructor.
     * @param name the name of this meadows
     */
    public Meadows(String name) {
        super('w', name);
    }

    /**
     * Setter for the identity attribute
     * @param identity the map which this Meadows is on
     */
    public void setIdentity(MapIdentity identity) {
        this.identity = identity;
    }
    
    /**
     * An animal will spawn every 7 rounds with 50% chance.
     * If the map is a FOREST, only deer can spawn.
     * If the map is a PLAINS, bears and deers can spawn.
     * Animals spawned here can eat fruits on the ground.
     * 
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        rounds++;

        Actor bear = new Bear("Meadows Bear " + rounds, 'B', 200);
        Actor deer = new Deer("Meadows Deer " + rounds, 'd', 50);

        // Configure spawn bool based on identity of the map
        List<Actor> spawnPool = new ArrayList<>();
        if (identity == MapIdentity.FOREST) {
            spawnPool.add(deer);
        } else {
            spawnPool.add(deer);
            spawnPool.add(bear);
        }

        // Spawn an animal every 7 rounds with 50% chance
        if (rounds % 7 == 0 && random.nextInt(100) < 50) {
            Actor animal = spawnPool.get(random.nextInt(spawnPool.size()));
            animal.enableAbility(Abilities.SPAWNED_BY_MEADOWS);

            try {
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
