package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.CoatingTypes;

import java.util.Random;

public abstract class WeaponItem extends Item implements Weapon {

    protected int damage;
    protected String verb;
    protected int hitRate;
    private CoatingTypes coating;

    public WeaponItem(int damage, String verb, int hitRate, String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
    }

    public void setCoating(CoatingTypes coating) {
        this.coating = coating;
    }

    public CoatingTypes getCoating(){
        return coating;
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            return attacker + " misses " + target + ".";
        }
        target.hurt(damage);
        return String.format("%s %s %s for %d damage.", attacker, verb, target, damage);
    }
}