package game.weapons;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.Abilities;
import game.coatings.CoatingEffect;
import game.coatings.CoatingTypes;
import game.coatings.SnowEffect;
import game.coatings.YewBerryEffect;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;

/**
 * WeaponItem abstract class to represent a weaponItem that extends item and implements weapon.
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 * */
public abstract class WeaponItem extends Item implements Weapon {

    /**
     * The damage of the weaponItem
     */
    protected int damage;

    /**
     * a word that will be printed in the action
     */
    protected String verb;

    /**
     * the weaponItem's chance to hit
     */
    protected int hitRate;

    /**
     * The weaponItem's coating
     */
    private CoatingTypes coating = null;

    /**
     * A hashmap called coatingEffects that stores all the effects
     */
    private final Map<CoatingTypes, Supplier<CoatingEffect>> coatingEffects = new HashMap<>();

    /**
     * Constructor
     *
     * @param damage damage to health
     * @param verb   a word that will be printed in the action
     * @param hitRate the weapon item's chance to hit
     * @param name   the name of the weapon item
     * @param displayChar the character to use to represent this weapon item if it is on the ground
     * @param portable true if and only if the weapon item can be picked up
     */
    public WeaponItem(int damage, String verb, int hitRate, String name, char displayChar, boolean portable) {
        super(name, displayChar, portable);
        this.damage = damage;
        this.verb = verb;
        this.hitRate = hitRate;
        coatingEffects.put(CoatingTypes.YEWBERRY, YewBerryEffect::new);
        coatingEffects.put(CoatingTypes.SNOW, SnowEffect::new);
    }

    /**
     * A setter method to set the weaponItem's coating
     *
     * @param coating The coating of the weapon
     */
    public void setCoating(CoatingTypes coating) {
        if(this.hasAbility(Abilities.CAN_BE_COATED)){
            this.coating = coating;
        }
    }

    /**
     * A getter method to get the weaponItem's coating
     */
    public CoatingTypes getCoating(){
        return coating;
    }

    /**
     * This method is used to define how the weapon attacks its target
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return the description of what the weapon did when the attack was performed
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        Random rand = new Random();
        if (!(rand.nextInt(100) <= this.hitRate)) {
            return attacker + " misses " + target + ".";
        }
        target.hurt(damage);
        String result = String.format("%s %s %s for %d damage.", attacker, verb, target, damage);

        if(coating != null){
            Supplier<CoatingEffect> supplier = coatingEffects.get(coating);
            if (supplier != null){
                CoatingEffect effect = supplier.get();
                result += effect.apply(target);
            }
        }
        return result;
    }
}