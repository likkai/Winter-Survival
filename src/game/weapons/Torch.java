package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.capabilities.BurnStatus;
import game.grounds.Fire;

public class Torch extends WeaponItem{
    public Torch(){
        super(10,"lights up",50,"torch",'y',true);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if(!result.contains("misses")){
            target.addStatus(new BurnStatus(7, 3));
            Location location = map.locationOf(attacker);
            for (Exit exit : location.getExits()){
                exit.getDestination().setGround(new Fire(5));
            }
            result += " and sets the ground on fire.";
        }
        return result;
    }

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
