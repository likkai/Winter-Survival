package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Caves class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Caves extends Ground {

    private int rounds = 0;
    private static final Random random = new Random();
    private final List<Supplier<Actor>> spawnPool = new ArrayList<>();

    /**
     * Constructor for Caves class
     * @param name name of the caves
     */
    public Caves(String name) {
        super('C', name);
    }

    /**
     * Add animal suppliers to the spawn pool of this Cave.
     * Each supplier creates a new animal when called.
     *
     * @param animals the list of animal suppliers that can spawn in this Cave
     */
    public void addPool(List<Supplier<Actor>> animals) {
        this.spawnPool.addAll(animals);
    }

    /**
     * An animal will spawn every 5 rounds.
     * Will spawn animals from the spawn pool.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        rounds++;

        // Spawn an animal every 5 rounds
        if (rounds % 5 == 0) {
            try {
                Supplier<Actor> supplier = spawnPool.get(random.nextInt(spawnPool.size()));
                Actor animal = supplier.get();
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
