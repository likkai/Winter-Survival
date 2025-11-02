package game.beacons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.BeaconAction;
import game.capabilities.Beaconable;
import game.effects.BeaconEffect;

import java.util.List;

/**
 * <h1>Beacon</h1>
 * Abstract Beacon class to represent a Beacon
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public abstract class Beacon extends Ground {
    /**
     * Constructor for Beacon
     */
    public Beacon(String name, BeaconEffect startingBeaconEffect) {
        super('&', name);
        setBeaconEffect(startingBeaconEffect);
    }

    /**
     * The current beacon effect
     */
    private BeaconEffect beaconEffect;

    /**
     * Method to get the beacon effect
     * @return The Beacon Effect
     */
    public BeaconEffect getBeaconEffect() {
        return beaconEffect;
    }

    /**
     * Method to set the beacon effect
     * @param beaconEffect The new beacon effect
     */
    public void setBeaconEffect(BeaconEffect beaconEffect) {
        this.beaconEffect = beaconEffect;
    }

    /**
     * Method to show the list of actions that the actor can act on this Beacon
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return A list of actions that actor can act on this beacon
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.getActor() == actor) {
            List<Beaconable> beaconables = actor.getItemInventoryAs(Beaconable.class);
            for (Beaconable beaconable : beaconables) {
                actions.add(new BeaconAction(beaconable));
            }
        }
        return actions;
    }

    /**
     * Called every turn to use the beacon effect
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        Display display = new Display();
        if (getBeaconEffect() != null) {
            display.println(getBeaconEffect().apply(location));
        }
    }
}
