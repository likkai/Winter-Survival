package game.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.beacons.*;
import game.capabilities.Beaconable;
import game.effects.BeaconBlockEffect;
import game.effects.BeaconEffect;
import game.effects.CoatingEffect;
import game.actions.CoatAction;
import game.actions.EatAction;
import game.effects.YewBerryEffect;
import game.weapons.WeaponItem;

import java.util.function.Supplier;

/**
 * <h1>YewBerry</h1>
 * YewBerry class to represent a YewBerry
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class YewBerry extends Fruit implements Beaconable {

    public static final Supplier<CoatingEffect> YEWBERRY_SUPPLIER = YewBerryEffect::new;
    /**
     * The Beacon Effect that all yewberry has, which is BeaconBlockEffect
     */
    private static final BeaconEffect BEACON_EFFECT = new BeaconBlockEffect();
    /**
     * Constructor for this class
     */
    public YewBerry() {
        super("Yew Berry",'x', true);
    }

    /**
     * Method to show the yewberry has been eaten by the edible
     * @param actor the actor that owns the edible
     * @return A string showing that the actor died after eating this yewberry
     */
    @Override
    public String ateBy(Actor actor) {
        actor.modifyAttribute(BaseAttributes.HEALTH,ActorAttributeOperation.UPDATE,0);
        actor.removeItemFromInventory(this);
        return actor + " ate this " + this + " and died of food poisoning";
    }

    /**
     * Method to return a list of actions that the owner can perform on the YewBerry
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can perform on the YewBerry
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionsList = new ActionList();
        actionsList.add(new EatAction(this));
        for(WeaponItem item : owner.getItemInventoryAs(WeaponItem.class)){
            if(item.hasAbility(Abilities.CAN_BE_COATED)  && item.getCoating() != YEWBERRY_SUPPLIER){
                actionsList.add(new CoatAction(item, YEWBERRY_SUPPLIER,"YewBerry", this));
            }
        }
        return actionsList;
    }

    /**
     * Method to get beacon effect
     * @return the beacon effect
     */
    public static BeaconEffect getBeaconEffect() {
        return BEACON_EFFECT;
    }

    /**
     * Method to show that this yewberry has been used to apply on the beacon for the yewberry's
     * beacon effect
     * @param actor The actor that owns the beaconable
     * @param map The map that the actor is on
     * @return A string showing that the actor has used this beaconable on the beacon
     *         For the beacon effect
     */
    @Override
    public String beaconBy(Actor actor,GameMap map) {
        Location location = map.locationOf(actor);
        Beacon beacon = location.getGroundAs(Beacon.class);
        beacon.setBeaconEffect(getBeaconEffect());
        actor.removeItemFromInventory(this);
        return actor + "has used " + this + "to apply " + getBeaconEffect() + " onto the beacon";
    }
}