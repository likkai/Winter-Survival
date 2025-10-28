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
     * Constant to represent the maximum duration of the forcefield to the right or to the
     * bottom of the forcefield (This is because of the tick method bug in engine)
     */
    private static final int MAX_DURATION_RIGHT_BOTTOM = 3;

    /**
     * Constant to represent the maximum duration of the forcefield to the left or to the
     * top of forcefield (This is because of the tick method bug in engine)
     */
    private static final int MAX_DURATION_LEFT_TOP = 2;
    /**
     * The current duration of the forcefield
     */
    private int duration = 0;

    private boolean isLeftTop;
    /**
     * Constructor.
     */
    public ForceField(boolean isLeftTop) {
        super('F', "Force field");
        setLeftTop(isLeftTop);

    }

    /**
     * Method to get isLeftTop
     * @return isLeftTop
     */
    public boolean getIsLeftTop() {
        return isLeftTop;
    }

    /**
     * Method to set isLeftTop
     * @param isLeftTop the new isLeftTop
     */
    public void setLeftTop(boolean isLeftTop) {
        this.isLeftTop = isLeftTop;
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
     * Method to get MAX_DURATION_LEFT_TOP
     * @return MAX_DURATION_LEFT_TOP
     */
    public static int getMaxDurationLeftTop() {
        return MAX_DURATION_LEFT_TOP;
    }

    /**
     * Method to get MAX_DURATION_RIGHT_BOTTOM
     * @return MAX_DURATION_RIGHT_BOTTOM
     */
    public static int getMaxDurationRightBottom() {
        return MAX_DURATION_RIGHT_BOTTOM;
    }

    /**
     * A method to update the forcefield every turn
     * Will change forcefield to Snow when it expires
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        setDuration(getDuration() + 1);
        if (getIsLeftTop()) {
            if (getDuration() >= getMaxDurationLeftTop()) {
                location.setGround(new Snow());
            }
        }
        else{
            if (getDuration() >= getMaxDurationRightBottom()) {
                location.setGround(new Snow());
            }
        }


    }
}
