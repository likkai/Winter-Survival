package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.Abilities;
import game.CoatingTypes;
import game.actions.AttackAction;
import game.capabilities.Coatable;
import game.statuses.FrostbittenStatus;
import game.statuses.PoisonStatus;

/**
 * Class representing a weaponItem that implements coatable called Bow,
 * This weaponItem deals 5 damage points with a 25% chance
 * to hit the target.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class Bow extends WeaponItem implements Coatable {

    /**
     * The range of the bow shooting distance
     */
    public static final int RANGE = 3;

    /**
     * Constructor for the Bow class
     */
    public Bow(){
        super(5,"shoots",25,"bow",'c',true);
    }

    /**
     * This method is used to define how the weapon attacks its target
     * When successfully hit the target, it checks if the weapon is coated with anything.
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
            if (this.getCoating() == CoatingTypes.YEWBERRY){
                target.addStatus(new PoisonStatus(5,4));
                result += " It also successfully poison the target.";
            } else if (this.getCoating() == CoatingTypes.SNOW){
                if (!target.hasAbility(Abilities.COLD_RESISTANT)){
                    target.addStatus(new FrostbittenStatus(3));
                    result += " It also successfully frostbitten the target.";
                }
                result += " The target was not frostbitten.";
            }
        }
        return result;
    }

    /**
     * Method to return a list of actions that the owner can perform on the Bow
     * The AttackAction happens when the weapon owner is 3 tiles or less, away from the target.
     * The owner scans a 3x3 tile, and only checks if the actor is in a straight line.
     *
     * @param owner the actor that owns the weaponItem
     * @param map the map where the actor is performing the action on
     * @return A list of actions that the owner can perform on the Bow
     */
    @Override
    public ActionList allowableActions(Actor owner, GameMap map) {
        ActionList actionsList = new ActionList();
        Location here = map.locationOf(owner);

        for (int dist_x = -RANGE; dist_x <= RANGE; dist_x++){
            for (int dist_y = -RANGE; dist_y <= RANGE; dist_y++){
                if((dist_x == 0 && dist_y != 0 || dist_x != 0 && dist_y == 0)){
                    int x, y;
                    x = here.x() + dist_x;
                    y = here.y() + dist_y;
                    if(map.getXRange().contains(x) && map.getYRange().contains(y)){
                        Location there = map.at(x, y);
                        if(there.containsAnActor()){
                            NumberRange xs, ys;
                            xs = new NumberRange(Math.min(here.x(), there.x()), Math.abs(here.x() - there.x()) + 1);
                            ys = new NumberRange(Math.min(here.y(), there.y()), Math.abs(here.y() - there.y()) + 1);

                            for (int i : xs){
                                for (int j : ys){
                                    if(map.at(i, j).getGround().blocksThrownObjects())
                                        return actionsList;
                                }
                            }

                            String destination;
                            if(here.x() == there.x()){
                                if(there.y() < here.y()){
                                    destination = "North";
                                } else {
                                    destination = "South";
                                }
                            } else {
                                if(there.x() < here.x()){
                                    destination = "West";
                                } else {
                                    destination = "East";
                                }
                            }

                            Actor target = there.getActor();
                            AttackAction bow = new AttackAction(target, destination);
                            bow.setWeapon(this);
                            actionsList.add(bow);
                        }
                    }
                }
            }
        }
        return actionsList;
    }

    /**
     * Method to show the bow has been coated by the coating types
     * @param coating the coating that was coat on this weapon
     * @return A string showing that the weapon being coated with
     */
    @Override
    public String coatedBy(CoatingTypes coating) {
        setCoating(coating);
        return this.getClass().getSimpleName() + " is coated with " + coating;
    }
}