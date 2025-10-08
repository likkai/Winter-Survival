package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.positions.Rock;
import game.statuses.FrostbittenStatus;

import java.util.List;

public class BlizzardAction extends Action {

    private List<Actor> actors;
    public static final int DAMAGE = 2;
    public BlizzardAction(List<Actor> actors) {
        setActors(actors);
    }

    public List<Actor> getActors() {
        return actors;
    }

    public int getDamage() {
        return DAMAGE;
    }

    public void setActors(List<Actor> actors) {
        this.actors = actors;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        String result = actor + " is doing a blizzard attack.";
        for (Actor victim : actors) {
            //Add frostbite status
//            victim.addStatus(new FrostbittenStatus());
            victim.hurt(getDamage());
            result += ("\n" + victim + " has been hit by the blizzard created by " + actor +
                    " and took " + getDamage() + " damage.");
            if (!victim.isConscious()) {
                result += "\n" + victim.unconscious(actor, map);
            }
        }
        return result;
    }

    @Override
    public String menuDescription(Actor actor) {
        return null;
    }
}
