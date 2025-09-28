package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.animals.Bear;
import game.animals.Deer;
import game.animals.Wolf;
import game.maps.MapIdentity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Caves class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Caves extends Ground {

    private int rounds = 0;
    private static final Random random = new Random();
    private MapIdentity identity;

    /**
     * Constructor for Caves class
     * @param name name of the caves
     */
    public Caves(String name) {
        super('C', name);
    }

    /**
     * Setter for the identity attribute
     * @param identity the map which this Caves is on
     */
    public void setIdentity(MapIdentity identity) {
        this.identity = identity;
    }

    /**
     * An animal will spawn every 5 rounds.
     * If the map is a FOREST, any animals can spawn.
     * If the map is a PLAINS, only bears and wolves can spawn.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        rounds++;

        Actor bear = new Bear("Caves Bear " + rounds, 'B', 200);
        Actor wolf = new Wolf("Caves Wolf " + rounds, 'e', 100);
        Actor deer = new Deer("Caves Deer " + rounds, 'd', 50);

        // Configure spawn bool based on identity of the map
        List<Actor> spawnPool = new ArrayList<>();
        if (identity == MapIdentity.FOREST) {
            spawnPool.add(bear);
            spawnPool.add(wolf);
            spawnPool.add(deer);
        } else {
            spawnPool.add(bear);
            spawnPool.add(wolf);
        }

        // Spawn an animal every 5 rounds
        if (rounds % 5 == 0) {
            Actor animal = spawnPool.get(random.nextInt(spawnPool.size()));
            try {
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
