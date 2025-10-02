package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Rock;

public class CreateRockAction extends Action {

    private Location location;

    public CreateRockAction(Location location) {
        setLocation(location);
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        getLocation().setGround(new Rock());
        return "The " + actor + "has placed a Rock at this "+getLocation();
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor +" can place a rock in this "+ location;
    }
}
