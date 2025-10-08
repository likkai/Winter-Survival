package game.grounds;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.coatings.CoatingTypes;
import game.actions.CoatAction;
import game.weapons.WeaponItem;

/**
 * A class representing snow on the ground.
 * @author Adrian Kristanto
 */
public class Snow extends Ground {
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
                if(item.hasAbility(Abilities.CAN_BE_COATED) && item.getCoating() != CoatingTypes.SNOW){
                    actionsList.add(new CoatAction(item, CoatingTypes.SNOW, null));
                }
            }
        }
        return actionsList;
    }
}
