package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Beaconable;

/**
 * <h1>BeaconAction</h1>
 * BeaconAction class to represent a BeaconAction
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BeaconAction extends Action {

    /**
     * The beaconable used in this action
     */
    Beaconable beaconable;

    /**
     * Method to get the beaconable
     * @return the beaconable
     */
    public Beaconable getBeaconable() {
        return beaconable;
    }

    /**
     * Method to set the beaconable
     * @param beaconable the beaconable
     */
    public void setBeaconable(Beaconable beaconable) {
        this.beaconable = beaconable;
    }

    /**
     * Constructor for the class
     * @param beaconable the beaconable
     */
    public BeaconAction(Beaconable beaconable) {
        setBeaconable(beaconable);
    }

    /**
     * Method to apply the beaconable on the beacon
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the beaconable has been applied on the beacon
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return getBeaconable().beaconBy(actor,map);
    }

    /**
     * Method to provide description of the beacon action
     * @param actor The actor performing the action.
     * @return A string showing that the actor will use the beaconable to apply effect
     *         on the beacon
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + "can use " + getBeaconable() + " to apply effect on the beacon";
    }
}
