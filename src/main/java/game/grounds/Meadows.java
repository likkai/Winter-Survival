package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.RandomElement;
import game.animals.Animal;

import java.util.List;
import java.util.function.Supplier;

/**
 * Meadows class which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Meadows extends Spawners {

    private int rounds = 0;

    /**
     * Constructor.
     * @param name the name of this meadows
     */
    public Meadows(String name) {
        super('w', name);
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
        List<Supplier<Animal>> spawnPool = this.getPool();

        // Spawn an animal every 7 rounds with 50% chance
        if (rounds % 7 == 0 && random.nextInt(100) < 50) {
            try {
                // Use this ability to mutate meadows spawned animals' behaviour (Eat foods on ground)
                Supplier<Animal> supplier = RandomElement.choice(spawnPool);
                if (supplier == null) {
                    return;
                }

                Animal animal = supplier.get();
                animal.enableAbility(Abilities.SPAWNED_BY_MEADOWS);

                animal.onSpawn(location);
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
