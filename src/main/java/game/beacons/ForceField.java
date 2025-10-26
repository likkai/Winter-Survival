package game.beacons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.grounds.Snow;

/**
 * <h1>ForceField</h1>
 * ForceField class to represent a force field
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class ForceField extends Ground {
    /**
     * Constant to represent the maximum duration of the forcefield
     */
    private static final int MAX_DURATION = 3;
    /**
     * The current duration of the forcefield
     */
    private int duration;
    /**
     * Constructor.
     */
    public ForceField() {
        super('F', "Force field");
    }

    /**
     * Method to see if actor can enter this forcefield
     * @param actor the Actor to check
     * @return true if actor has is player ability, false otherwise
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return actor.hasAbility(Abilities.IS_PLAYER);
    }

    /**
     * Method to get duration
     * @return duration of the forcefield
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Method to set the duration of the forcefield
     * @param duration the new duration of the forcefield
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Method to get the max duration
     * @return the max duration of the forcefield
     */
    public static int getMaxDuration() {
        return MAX_DURATION;
    }

    /**
     * A method to update the forcefield every turn
     * Will change forcefield to Snow when it expires
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        setDuration(getDuration() + 1);
        if (getDuration() >= getMaxDuration()) {
            location.setGround(new Snow());
        }

    }
}
