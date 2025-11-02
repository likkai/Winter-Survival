package game.grounds;

import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.RandomElement;
import game.animals.Animal;

import java.util.List;
import java.util.function.Supplier;

/**
 * Tundra class which can spawn animals which are resistant to cold.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Tundra extends Spawners {

    private static final int ADDITIONAL_HEALTH = 10;

    /**
     * Constructor for Tundra class
     * @param name the name of the Tundra
     */
    public Tundra(String name) {
        super('_', name);
    }

    /**
     * Each Tundra has a 5% chance of spawning a cold-resistant animal every turn.
     * Will spawn animals from the spawn pool.
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        int chance = random.nextInt(100);
        List<Supplier<Animal>> spawnPool = this.getPool();

        // Spawn rate is 5%
        if (chance < 5) {
            try {
                Supplier<Animal> supplier = RandomElement.choice(spawnPool);
                if (supplier == null) {
                    return;
                }

                Animal animal = supplier.get();

                // Animals spawned in Tundra have 10 more HP than usual and are cold resistant
                animal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, ADDITIONAL_HEALTH);
                animal.enableAbility(Abilities.COLD_RESISTANT);

                animal.onSpawn(location);
                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
