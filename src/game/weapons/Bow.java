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
import game.statuses.BleedStatus;
import game.statuses.FrostbittenStatus;
import game.statuses.PoisonStatus;

public class Bow extends WeaponItem implements Coatable {
    public static final int RANGE = 3;
    public Bow(){
        super(5,"shoots",25,"bow",'c',true);
    }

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

    @Override
    public String coatedBy(CoatingTypes coating) {
        setCoating(coating);
        return this + " is coated with " + coating;
    }
}