package game.grounds;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.animals.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

/**
 * Abstract class representing spawners which can spawn animals.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public abstract class Spawners extends Ground {

    protected static Random random = new Random();

    /**
     * The pool of animals that can be spawned by this Spawner.
     */
    private final List<Supplier<Animal>> spawnPool = new ArrayList<>();

    /**
     * Constructor.
     *
     * @param displayChar the character to display for this spawner
     * @param name the name of this spawner
     */
    public Spawners(char displayChar, String name) {
        super(displayChar, name);
        this.enableAbility(Abilities.CANNOT_BE_GROWN_ON);
    }

    /**
     * Spawners can also experience the joy of time.
     *
     * @param location The location of the Spawner
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
    }

    /**
     * Add animal suppliers to the spawn pool of this Spawner.
     * Each supplier creates a new animal when called.
     *
     * @param animals the list of animal suppliers that can spawn in this Spawner
     */
    public void addPool(List<Supplier<Animal>> animals) {
        this.spawnPool.addAll(animals);
    }

    /**
     * Returns a copy of the spawn pool.
     * @return a list of suppliers that can spawn animals
     */
    protected List<Supplier<Animal>> getPool() {
        return new ArrayList<>(spawnPool);
    }

    /**
     * Sets the random object used in Spawners.
     * @param random the random object to set
     */
    public void setRandom(Random random) {
        Spawners.random = random;
    }
}
