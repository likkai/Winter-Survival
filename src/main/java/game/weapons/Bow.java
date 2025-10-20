package game.weapons;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import edu.monash.fit2099.engine.positions.NumberRange;
import game.Abilities;
import game.actions.AttackAction;

/**
 * Class representing a weaponItem that implements coatable called Bow,
 * This weaponItem deals 5 damage points with a 25% chance
 * to hit the target.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class Bow extends WeaponItem{

    /**
     * The range of the bow shooting distance
     */
    public static final int RANGE = 3;

    /**
     * Constructor for the Bow class
     */
    public Bow(){
        super(5,"shoots",25,"bow",'c',true);
        this.enableAbility(Abilities.CAN_BE_COATED);
    }

    /**
     * Method to return a list of actions that the owner can perform on the Bow
     * The AttackAction happens when the weapon owner is 3 tiles or less, away from the target.
     * The owner scans a 3x3 tile, and only checks if the actor is in a straight line.
     * If its in a straight line, it performs the action.
     * After that, it also checks that during the straight line its looping, it will check if
     * there is an object that can block our bows, if there is, we return and if there isn't, we perform
     * the action.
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
}