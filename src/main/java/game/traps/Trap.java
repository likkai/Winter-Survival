package game.traps;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Trappable;
import game.effects.TrapEffect;
import game.grounds.Snow;

import java.util.function.Supplier;

public abstract class Trap extends Ground implements Trappable {
    private Supplier<TrapEffect> trapEffect;
    private Boolean active = true;

    public Trap(char displayChar, String name, Supplier<TrapEffect> trapEffect){
        super(displayChar, name);
        setTrapEffect(trapEffect);
    }

    public void setTrapEffect(Supplier<TrapEffect> trapEffect){
        this.trapEffect = trapEffect;
    }

    public Supplier<TrapEffect> getTrapEffect() {
        return trapEffect;
    }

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

    public void removeTrap(Location location){
        location.setGround(new Snow());
    }

    @Override
    public void tick(Location location) {
        super.tick(location);
        if(location.containsAnActor()){
            Actor actor = location.getActor();
            trapped(actor, location);
        }
    }
}
