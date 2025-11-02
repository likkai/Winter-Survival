package game.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.EatAction;
import game.beacons.*;
import game.capabilities.Beaconable;
import game.effects.BeaconDamageBuffEffect;
import game.effects.BeaconEffect;

/**
 * <h1>Hazelnut</h1>
 * Hazelnut class to represent a hazelnut
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class Hazelnut extends Fruit implements Beaconable {

    /**
     * Constant to show how much max health will be increased when eating this hazelnut
     */
    private static final int MAX_HEALTH_INCREASED = 1;

    /**
     * The Beacon Effect that all hazelnut has, which is BeaconDamageBuffEffect
     */
    private static final BeaconEffect BEACON_EFFECT = new BeaconDamageBuffEffect();

    /**
     * Constructor for this class
     */
    public Hazelnut() {
        super("Hazelnut",'n', true);
    }

    /**
     * Method to show this hazelnut is eaten by the actor
     * @param actor the actor that owns the edible
     * @return A string showing that the hazelnut has been eaten by the actor and increased its maximum health
     */
    @Override
    public String ateBy(Actor actor) {
        actor.modifyStatsMaximum(BaseAttributes.HEALTH,ActorAttributeOperation.INCREASE,MAX_HEALTH_INCREASED);
        actor.removeItemFromInventory(this);
        return actor + " ate this " + this + " and gained maximum health.";
    }

    /**
     * Method to return a list of actions that the owner can perform on the hazelnut
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can perform on the hazelnut
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionsList = new ActionList();
        actionsList.add(new EatAction(this));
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
     * Method to show that this hazelnut has been used to apply on the beacon for the hazelnut's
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
