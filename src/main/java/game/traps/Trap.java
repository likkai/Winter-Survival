package game.traps;

import edu.monash.fit2099.demo.forest.Dirt;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.Trappable;
import game.effects.TrapEffect;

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
        if (!active){
            return null;
        }
        TrapEffect effect = getTrapEffect().get();
        String result = effect.apply(actor, location);
        active = false;
        removeTrap(location);
        return result;
    }

    public void removeTrap(Location location){
        location.setGround(new Dirt());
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
