package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.effects.CoatingEffect;
import game.actions.CoatAction;
import game.effects.SnowEffect;
import game.weapons.WeaponItem;

import java.util.function.Supplier;

/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 */
public class Snow extends Ground {

    public static final Supplier<CoatingEffect> SNOW_SUPPLIER = SnowEffect::new;

    /**
     * Constructor for this class
     */
    public Snow() {
        super('.', "Snow");
    }

    /**
     * Method to return a list of actions that the owner can perform on the Snow
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return A list of actions that the owner can perform on the Snow
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actionsList = new ActionList();
        if(location.getActor() == actor){
            for(WeaponItem item : actor.getItemInventoryAs(WeaponItem.class)){
                if(item.hasAbility(Abilities.CAN_BE_COATED) && item.getCoating() != SNOW_SUPPLIER){
                    actionsList.add(new CoatAction(item, SNOW_SUPPLIER,"Snow", null));
                }
            }
        }
        return actionsList;
    }
}package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.effects.CoatingEffect;
import game.actions.CoatAction;
import game.effects.SnowEffect;
import game.weapons.WeaponItem;

import java.util.function.Supplier;

/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 */
public class Snow extends Ground {

    public static final Supplier<CoatingEffect> SNOW_SUPPLIER = SnowEffect::new;

    /**
     * Constructor for this class
     */
    public Snow() {
        super('.', "Snow");
    }

    /**
     * Method to return a list of actions that the owner can perform on the Snow
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return A list of actions that the owner can perform on the Snow
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actionsList = new ActionList();
        if(location.getActor() == actor){
            for(WeaponItem item : actor.getItemInventoryAs(WeaponItem.class)){
                if(item.hasAbility(Abilities.CAN_BE_COATED) && item.getCoating() != SNOW_SUPPLIER){
                    actionsList.add(new CoatAction(item, SNOW_SUPPLIER,"Snow", null));
                }
            }
        }
        return actionsList;
    }
}