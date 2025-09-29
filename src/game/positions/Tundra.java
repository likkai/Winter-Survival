package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.animals.Bear;
import game.animals.Wolf;
import game.maps.MapIdentity;

import java.util.Random;

/**
 * Tundra class which can spawn animals which are resistant to cold.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Tundra extends Ground {

    private static final Random random = new Random();
    private MapIdentity identity;

    /**
     * Constructor for Tundra class
     * @param name the name of the Tundra
     */
    public Tundra(String name) {
        super('_', name);
    }

    /**
     * Setter for the identity attribute
     * @param identity the map which this Tundra is on
     */
    public void setIdentity(MapIdentity identity) {
        this.identity = identity;
    }

    /**
     * Each Tundra has a 5% chance of spawning a cold-resistant animal every turn.
     * Bear will be spawned in the Forest, while Wolf will be spawned in the Plains.
     * Spawned animals will have a random name and 10 more HP than usual because they are cold-resistant.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        int chance = random.nextInt(100);

        // Spawn rate is 5%
        if (chance < 5) {
            try {
                Actor animal;

                // Different spawn behaviour depending on the map identity
                if (identity == MapIdentity.FOREST) {
                    animal = new Bear("Tundra Bear " + chance, 'B', 200+10);
                } else {
                    animal = new Wolf("Tundra Wolf " + chance, 'e', 100+10);
                }

                animal.enableAbility(Abilities.COLD_RESISTANT);
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
