package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.RandomElement;
import game.animals.Animal;

import java.util.List;
import java.util.function.Supplier;

/**
 * Caves class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Caves extends Spawners {

    private int rounds = 0;

    /**
     * Constructor for Caves class
     * @param name name of the caves
     */
    public Caves(String name) {
        super('C', name);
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
        List<Supplier<Animal>> spawnPool = this.getPool();

        // Spawn an animal every 5 rounds
        if (rounds % 5 == 0) {
            try {
                Supplier<Animal> supplier = RandomElement.choice(spawnPool);
                if (supplier == null) {
                    return;
                }

                Animal animal = supplier.get();
                animal.onSpawn(location);
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
