package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.RandomElement;
import game.animals.Animal;
import game.statuses.PoisonStatus;

import java.util.List;
import java.util.function.Supplier;

/**
 * Swamps class which can spawn animals.
 * Animals spawned here is poisoned for 10 rounds.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Swamps extends Spawners {

    /**
     * The spawn rate percentage for Swamps
     */
    private static final int SPAWN_RATE = 50;

    /**
     * The duration of the poison effect
     */
    private static final int POISON_DURATION = 10;

    /**
     * The damage dealt for poison
     */
    private static final int POISON_DAMAGE = 5;

    /**
     * Constructor for Swamps class
     * @param name the name of the Swamp
     */
    public Swamps(String name) {
        super('~', name);
    }

    /**
     * Each Swamp has a 50% chance of spawning an animal every turn.
     * Animals spawned here are poisoned for 10 rounds.
     * Will spawn animals from the spawn pool.
     *
     * @param location The location of the Spawner
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        int chance = random.nextInt(100);
        boolean actorNearby = false;
        List<Supplier<Animal>> spawnPool = this.getPool();

        // Check for nearby actors
        for (Exit exit : location.getExits()) {
            if (exit.getDestination().containsAnActor()) {
                actorNearby = true;
                break;
            }
        }

        // Spawn rate is 50%
        if (actorNearby && chance < SPAWN_RATE) {
            try {
                Supplier<Animal> supplier = RandomElement.choice(spawnPool);
                if (supplier == null) {
                    return;
                }

                Animal animal = supplier.get();

                // Animals spawned in Swamps are poisoned
                animal.addStatus(new PoisonStatus(POISON_DURATION, POISON_DAMAGE));

                animal.onSpawn(location);
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
