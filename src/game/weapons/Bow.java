package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class Bow extends WeaponItem{
    public Bow(){
        super(5,"shoots",25,"bow",'c',true);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {

        //show that can be attack in 5 tiles
        return super.attack(attacker, target, map);
    }
}
