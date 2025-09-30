package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Meadows class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Meadows extends Ground {

    private int rounds = 0;
    private static final Random random = new Random();
    private final List<Supplier<Actor>> spawnPool = new ArrayList<>();

    /**
     * Constructor.
     * @param name the name of this meadows
     */
    public Meadows(String name) {
        super('w', name);
    }

    /**
     * Add animal suppliers to the spawn pool of this Meadow.
     * Each supplier creates a new animal when called.
     *
     * @param animals the list of animal suppliers that can spawn in this Meadow
     */
    public void addPool(List<Supplier<Actor>> animals) {
        this.spawnPool.addAll(animals);
    }
    
    /**
     * An animal will spawn every 7 rounds with 50% chance.
     * Animals spawned here can eat fruits on the ground.
     * Will spawn animals from the spawn pool.
     * 
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        rounds++;

        // Spawn an animal every 7 rounds with 50% chance
        if (rounds % 7 == 0 && random.nextInt(100) < 50) {
            try {
                // Use this ability to mutate meadows spawned animals' behaviour (Eat foods on ground)
                Supplier<Actor> supplier = spawnPool.get(random.nextInt(spawnPool.size()));
                Actor animal = supplier.get();
                animal.enableAbility(Abilities.SPAWNED_BY_MEADOWS);

                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
