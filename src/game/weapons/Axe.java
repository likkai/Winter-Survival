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

/**
 * Class representing a weaponItem that implements coatable called Axe,
 * This weaponItem deals 15 damage points with a 75% chance
 * to hit the target.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class Axe extends WeaponItem implements Coatable {
    private final Random random = new Random();

    /**
     * Constructor for the Axe class
     */
    public Axe(){
        super(15,"chops",75,"axe",'p',true);
    }

    /**
     * This method is used to define how the weapon attacks its target
     * When successfully hit the target, there is a 50% chance of applying
     * bleeding status to the target.
     * Next, it checks if the weapon is being coated with something,
     * If its being coated with yewberry, it applies poison effect to the target.
     * If its being coated with snow, it applies frostbitten effect to the target.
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

    /**
     * Method to return a list of actions that the owner can perform on the Axe
     * @param owner the actor that owns the weaponItem
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can perform on the Axe
     */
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

    /**
     * Method to show the axe has been coated by the coating types
     * @param coating the coating that was coat on this weapon
     * @return A string showing that the weapon being coated with
     */
    @Override
    public String coatedBy(CoatingTypes coating) {
        setCoating(coating);
        return this.getClass().getSimpleName() + " is coated with " + coating;
    }
}