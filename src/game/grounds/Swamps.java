package game.grounds;

import edu.monash.fit2099.engine.positions.Location;
import game.animals.Animal;
import game.statuses.PoisonStatus;

import java.util.List;
import java.util.function.Supplier;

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

    @Override
    public void tick(Location location) {
        super.tick(location);
        int chance = random.nextInt(100);
        List<Supplier<Animal>> spawnPool = this.getPool();

        // Spawn rate is 50%
        if (chance < SPAWN_RATE) {
            try {
                Supplier<Animal> supplier = spawnPool.get(random.nextInt(spawnPool.size()));
                Animal animal = supplier.get();

                // Animals spawned in Swamps are poisoned
                animal.addStatus(new PoisonStatus(POISON_DURATION, POISON_DAMAGE));

                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
