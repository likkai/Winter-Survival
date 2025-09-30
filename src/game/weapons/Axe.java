package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.AttackAction;
import game.capabilities.BleedStatus;

import java.util.Random;

public class Axe extends WeaponItem{
    private final Random random = new Random();

    public Axe(){
        super(15,"chops",75,"axe",'p',true);
    }

    @Override
    public String attack(Actor attacker, Actor target, GameMap map) {
        String result = super.attack(attacker, target, map);
        if(!result.contains("misses")){
            if(random.nextBoolean()){
                target.addStatus(new BleedStatus(2, 10));
                result += " and cause bleeding.";
            }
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
                AttackAction axe = new AttackAction(target, exit.getName());
                axe.setWeapon(this);
                actionsList.add(axe);
            }
        }
        return actionsList;
    }
}
