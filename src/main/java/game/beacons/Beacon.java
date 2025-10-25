package game.beacons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

public abstract class Beacon extends Ground {
    /**
     * Constructor.
     */
    public Beacon(String name) {
        super('&', name);
    }

    private BeaconEffect beaconEffect;

    private BeaconEffect getBeaconEffect() {
        return beaconEffect;
    }

    public void setBeaconEffect(BeaconEffect beaconEffect) {
        this.beaconEffect = beaconEffect;
    }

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

    @Override
    public void tick(Location location) {
        if (getBeaconEffect() != null) {
            System.out.println(getBeaconEffect().apply(location));
        }
    }
}
