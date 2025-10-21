package game.animals;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.CommonAttributes;
import game.behaviours.AttackBehaviour;
import game.statuses.PoisonStatus;
import game.weapons.Jaws;

/**
 * Crocodile class which represents a crocodile animal.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class Crocodile extends Animal {

    /**
     * The initial warmth level of the crocodile
     */
    private static final int INITIAL_WARMTH = 55;
    private static final int POISON_DURATION = 3;
    private static final int POISON_DAMAGE = 10;

    public Crocodile(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        setIntrinsicWeapon(new Jaws());
        this.addBehaviour(AttackBehaviour.getPriority(), new AttackBehaviour());
        this.addNewStatistic(CommonAttributes.WARMTH_LEVEL, new BaseActorAttribute(INITIAL_WARMTH));
    }

    /**
     * When a crocodile spawns, it applies poison to all actors in surrounding locations.
     * @param location The location where the animal is spawned.
     */
    @Override
    public void onSpawn(Location location) {
        for (Exit exit : location.getExits()) {
            // Apply poison to all actors in surrounding locations
            Location surrounding = exit.getDestination();
            Actor actor = surrounding.getActor();

            // Exits early if no actor present
            if (actor == null) {
                continue;
            }

            actor.addStatus(new PoisonStatus(POISON_DURATION, POISON_DAMAGE));
        }
    }
}
