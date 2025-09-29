package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.BleedStatus;

import java.util.Random;

public class Axe extends WeaponItem{
    private final Random random = new Random();

    public Axe(){
        super(15,"chops",75,"axe",'p',true);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if(!result.contains("misses")){
            if(random.nextBoolean()){
                target.addStatus(new BleedStatus(2, 10));
                result += " and cause bleeding.";
            }
        }
        return result;
    }
}
