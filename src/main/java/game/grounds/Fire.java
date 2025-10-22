/**
 * A package to store all positions
 */
package game.grounds;

import game.Abilities;
import game.statuses.BurnStatus;

import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

/**
 * A class representing Fire
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class Fire extends Ground {

    /**
     * The duration that the fire has lasted
     */
    private int age = 0;

    /**
     * The maximum duration that a fire can last
     */
    private int lifeSpan;

    /**
     * The amount of damage an actor takes from burning in each tick
     */
    private final static int BURN_DAMAGE = 5;

    /**
     * The number of durations that the burning lasts
     */
    private final static int BURN_DURATION = 5;

    /**
     * The amount of duration that is increased each tick
     */
    private final static int AGE_INCREMENT = 1;

    /**
     * Constructor for the Fire class
     * @param lifeSpan the maximum duration that a fire can last
     */
    public Fire(int lifeSpan) {
        super('^', "Fire");
        this.setLifeSpan(lifeSpan);
        this.enableAbility(Abilities.CANNOT_BE_GROWN_ON);
    }

    /**
     * A getter for the lifeSpan
     * @return the maximum duration that a fire can last
     */
    private int getLifeSpan() {
        return this.lifeSpan;
    }

    /**
     * A setter for the lifeSpan
     * @param lifeSpan the maximum duration that a fire can last
     */
    private void setLifeSpan(int lifeSpan) {
        this.lifeSpan = lifeSpan;
    }

    /**
     * A getter for the age
     * @return the duration that the fire has lasted
     */
    private int getAge() {
        return this.age;
    }

    /**
     * A setter for the age
     * @param age the duration that the fire has lasted
     */
    private void setAge(int age) {
        this.age = age;
    }

    /**
     * A method to increase the age based on the increment
     * @param increment the amount of duration that is increased
     */
    private void incrementAge(int increment) {
        this.setAge(this.getAge() + increment);
    }

    /**
     * A getter for the BURN_DAMAGE
     * @return the amount of damage an actor takes from burning in each tick
     */
    private int getBurnDamage() {
        return BURN_DAMAGE;
    }

    /**
     * A getter for the BURN_DURATION
     * @return the number of durations that the burning lasts
     */
    private int getBurnDuration() {
        return BURN_DURATION;
    }

    /**
     * A getter for AGE_INCREMENT
     * @return the amount of duration that is increased each tick
     */
    private int getAgeIncrement(){
        return AGE_INCREMENT;
    }

    /**
     * A method to update the fire every turn
     *
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {

        if (this.getAge() < this.getLifeSpan()) {
            if (location.containsAnActor()) {
                location.getActor().addStatus(new BurnStatus(this.getBurnDamage(),this.getBurnDuration()));
            }

        } else {
            location.setGround(new Dirt());
        }
        this.incrementAge(this.getAgeIncrement());
    }
}
