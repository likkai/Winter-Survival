package game.beacons;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

public class BeaconAction extends Action {

    Beaconable beaconable;

    public Beaconable getBeaconable() {
        return beaconable;
    }

    public void setBeaconable(Beaconable beaconable) {
        this.beaconable = beaconable;
    }

    public BeaconAction(Beaconable beaconable) {
        setBeaconable(beaconable);
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return getBeaconable().beaconBy(actor,map);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + "can use " + getBeaconable() + " to apply effect on the beacon";
    }
}
