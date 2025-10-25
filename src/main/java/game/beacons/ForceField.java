package game.beacons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.grounds.Snow;

public class ForceField extends Ground {
    private static final int MAX_DURATION = 3;
    private int duration;
    /**
     * Constructor.
     */
    public ForceField() {
        super('F', "Force field");
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return actor.hasAbility(Abilities.IS_PLAYER);
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public static int getMaxDuration() {
        return MAX_DURATION;
    }

    /**
     * A method to update the forcefield every turn
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {

        if (getDuration() < getMaxDuration()) {
            setDuration(getDuration() + 1);
        } else {
            location.setGround(new Snow());
        }
    }
}
