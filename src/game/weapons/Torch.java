package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.BleedStatus;
import game.capabilities.BurnStatus;
import game.positions.Fire;

public class Torch extends WeaponItem{
    public Torch(){
        super(10,"lights up",50,"torch",'y',true);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if(!result.contains("misses")){
            target.addStatus(new BurnStatus(7, 3));
            Location location = map.locationOf(attacker);
            for (Exit exit : location.getExits()){
                exit.getDestination().setGround(new Fire(5));
            }
            result += " and sets the ground on fire.";
        }
        return result;
    }
}
