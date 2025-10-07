package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CoatingTypes;
import game.actions.AttackAction;
import game.capabilities.Coatable;
import game.statuses.BleedStatus;
import game.statuses.FrostbittenStatus;
import game.statuses.PoisonStatus;

import java.util.Random;

public class Axe extends WeaponItem implements Coatable {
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
                result += " Able to cause bleeding.";
            }
            if (this.getCoating() == CoatingTypes.YEWBERRY){
                target.addStatus(new PoisonStatus(5,4));
                result += " It also successfully poison the target.";
            } else if (this.getCoating() == CoatingTypes.SNOW){
                if (!target.hasAbility(Abilities.COLD_RESISTANT)){
                    target.addStatus(new FrostbittenStatus(3));
                    result += " It also successfully frostbitten the target.";
                } else {
                    result += " The target was not frostbitten.";
                }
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

    @Override
    public String coatedBy(CoatingTypes coating) {
        setCoating(coating);
        return this + " is coated with " + coating;
    }
}