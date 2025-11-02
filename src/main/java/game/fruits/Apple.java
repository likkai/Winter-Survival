package game.fruits;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.actions.EatAction;
import game.beacons.Beacon;
import game.effects.BeaconEffect;
import game.effects.BeaconHealEffect;
import game.capabilities.Beaconable;
import game.players.PlayerAttributes;

/**
 * <h1>Apple</h1>
 * Apple class to represent an apple.
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class Apple extends Fruit implements Beaconable {

    /**
     * Constant to show how many healths will be increased when eating this apple
     */
    private static final int HEALTH_INCREASED = 3;
    /**
     * Constant to show how much hydration's level will be increased when eating this apple
     */
    private static final int HYDRATION_INCREASED = 2;

    /**
     * The Beacon Effect that all apples has, which is BeaconHealEffect
     */
    private static final BeaconEffect BEACON_EFFECT = new BeaconHealEffect();
    /**
     * Constructor for the class
     */
    public Apple() {
        super("Apple",'a', true);
    }

    /**
     * Method to show that the apple has been eaten by the actor
     * @param actor the actor that owns the edible
     * @return A string showing that the apple has been eaten by the actor
     */
    @Override
    public String ateBy(Actor actor) {
        actor.heal(HEALTH_INCREASED);
        String outcome = actor + " ate this " + this + " and regained health";

        // Only players have hydration level
        if (actor.hasAbility(Abilities.IS_PLAYER)) {
            actor.modifyAttribute(PlayerAttributes.HYDRATION_LEVEL, ActorAttributeOperation.INCREASE, HYDRATION_INCREASED);
            outcome += " and hydration level.";
        }

        actor.removeItemFromInventory(this);
        return outcome;
    }

    /**
     * Method to show list of actions that the owner can act on this apple
     * @param owner the actor that owns the item
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can act on this apple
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
     * Method to show that this apple has been used to apply on the beacon for the apple's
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
