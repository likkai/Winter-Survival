package game.traps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Trappable;
import game.effects.TrapEffect;
import game.grounds.Snow;

import java.util.function.Supplier;

/**
 * Trap abstract class to represent a trap that extends Ground and implements Trappable.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public abstract class Trap extends Ground implements Trappable {

    /**
     * The trap's effect
     */
    private Supplier<TrapEffect> trapEffect;

    /**
     * A boolean to check if the trap is active
     */
    private Boolean active = true;

    /**
     * Constructor
     *
     * @param name   the name of the trap
     * @param displayChar the character to use to represent this trap if it is on the ground
     * @param trapEffect the effects of the trap
     */
    public Trap(char displayChar, String name, Supplier<TrapEffect> trapEffect){
        super(displayChar, name);
        setTrapEffect(trapEffect);
    }

    /**
     * A setter method to set the trap's effect
     *
     * @param trapEffect The effect of the trap
     */
    public void setTrapEffect(Supplier<TrapEffect> trapEffect){
        this.trapEffect = trapEffect;
    }

    /**
     * A getter method to get the trap's effect
     */
    public Supplier<TrapEffect> getTrapEffect() {
        return trapEffect;
    }

    /**
     * A method to show that the trap is triggered
     * The trap will apply its specific effects to the actor
     *
     * @param actor The actor that triggered the trap
     * @param location The location of the trap
     */
    @Override
    public String trapped(Actor actor, Location location) {
        Display display = new Display();
        if (!active){
            return null;
        }
        TrapEffect effect = getTrapEffect().get();
        String result = null;
        if (effect != null) {
            result = effect.apply(actor, location);
        }
        if (result != null){
            display.println(result);
        }
        active = false;
        removeTrap(location);
        return result;
    }

    /**
     * A method to remove the trap when it is stepped
     * The trap will be replaced with a new ground called Snow
     *
     * @param location The location to replace
     */
    public void removeTrap(Location location){
        location.setGround(new Snow());
    }

    /**
     * This method shows that when the location (trap) contains an actor
     * It will run the trapped() method
     *
     * @param location The location of the trap
     */
    @Override
    public void tick(Location location) {
        super.tick(location);
        if(location.containsAnActor()){
            Actor actor = location.getActor();
            trapped(actor, location);
        }
    }
}
