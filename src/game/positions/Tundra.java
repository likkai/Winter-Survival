package game.positions;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Tundra class which can spawn animals which are resistant to cold.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Tundra extends Ground {

    private static final Random random = new Random();
    private final List<Supplier<Actor>> spawnPool = new ArrayList<>();

    /**
     * Constructor for Tundra class
     * @param name the name of the Tundra
     */
    public Tundra(String name) {
        super('_', name);
    }

    /**
     * Add animal suppliers to the spawn pool of this Tundra.
     * Each supplier creates a new animal when called.
     *
     * @param animals the list of animal suppliers that can spawn in this Tundra
     */
    public void addPool(List<Supplier<Actor>> animals) {
        this.spawnPool.addAll(animals);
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

        // Spawn rate is 5%
        if (chance < 5) {
            try {
                Supplier<Actor> supplier = spawnPool.get(random.nextInt(spawnPool.size()));
                Actor animal = supplier.get();

                // Animals spawned in Tundra have 10 more HP than usual and are cold resistant
                animal.modifyStatsMaximum(BaseAttributes.HEALTH, ActorAttributeOperation.INCREASE, 10);
                animal.enableAbility(Abilities.COLD_RESISTANT);

                location.addActor(animal);
            } catch (Exception ignored) {
            }
        }
    }
}
