package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.statuses.FrostbittenStatus;

import java.util.List;

/**
 * <h1>BlizzardAction</h1>
 * Blizzard Action class to represent a blizzard action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class BlizzardAction extends Action {

    /**
     * The list of actors that are being attacked with the blizzard
     */
    private List<Actor> actors;
    /**
     * Constant to show how much damage the blizzard will deal
     */
    public static final int DAMAGE = 15;

    /**
     * Constructor for the BlizzardAction class
     * @param actors The list of actors that are being attacked with the blizzard
     */
    public BlizzardAction(List<Actor> actors) {
        setActors(actors);
    }

    /**
     * Getter method for actors
     * @return The list of actors that are being attacked with the blizzard
     */
    public List<Actor> getActors() {
        return actors;
    }

    /**
     * Getter method for damage
     * @return The constant damage
     */
    public int getDamage() {
        return DAMAGE;
    }

    /**
     * Setter method for actors
     * @param actors The list of actors that are being attacked with the blizzard
     */
    public void setActors(List<Actor> actors) {
        this.actors = actors;
    }

    /**
     * Method to attack the actors and also make them have frosbitten status
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing the actor has used blizzard
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String result = actor + " is doing a blizzard attack.";
        for (Actor victim : actors) {
            victim.addStatus(new FrostbittenStatus());
            victim.hurt(getDamage());
            result += ("\n" + victim + " has been hit by the blizzard created by " + actor +
                    " and took " + getDamage() + " damage.");
            if (!victim.isConscious()) {
                result += "\n" + victim.unconscious(actor, map);
            }
        }
        return result;
    }

    /**
     * Menu description to describe the blizzard action
     * @param actor The actor performing the action.
     * @return A string showing the actor can use blizzard
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " can cast blizzard.";
    }
}
