package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.coatings.CoatingTypes;
import game.grounds.Fire;
import game.statuses.BurnStatus;


/**
 * Class representing a weaponItem that implements coatable called Torch,
 * This weaponItem deals 10 damage points with a 50% chance
 * to hit the target.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class Torch extends WeaponItem{

    /**
     * Constructor for the Torch class
     */
    public Torch(){
        super(10,"lights up",50,"torch",'y',true);
    }

    /**
     * This method is used to define how the weapon attacks its target
     * When successfully hit the target, it adds a burn status to the target
     * It also spreads fire to the surrounding.
     *
     * @param attacker the actor who performed the attack
     * @param target   the actor who is the target of the attack
     * @param map      the map on which the attack was executed
     * @return the description of what the weapon did when the attack was performed
     */
    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if(!result.contains("misses")){
            target.addStatus(new BurnStatus(7, 3));
            Location location = map.locationOf(attacker);
            for (Exit exit : location.getExits()){
                exit.getDestination().setGround(new Fire(5));
            }
            result += " Able to set the ground on fire.";
        }
        return result;
    }

    /**
     * Method to return a list of actions that the owner can perform on the Torch
     * @param owner the actor that owns the weaponItem
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can perform on the Torch
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionsList = new ActionList();
        Location here = map.locationOf(owner);
        for (Exit exit : here.getExits()){
            Location there = exit.getDestination();
            if (there.containsAnActor()){
                Actor target = there.getActor();
                AttackAction torch = new AttackAction(target, exit.getName());
                torch.setWeapon(this);
                actionsList.add(torch);
            }
        }
        return actionsList;
    }
}