package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Edible;

/**
 * <h1>EatAction</h1>
 * Eat Action class to represent an eat action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class EatAction extends Action {

    /**
     * The edible food to be eaten
     */
    private Edible edible;

    /**
     * Getter method for edible attribute
     * @return The edible food to be eaten
     */
    public Edible getEdible() {
        return edible;
    }

    /**
     * Setter method for edible attribute
     * @param edible The edible food to be eaten
     */
    public void setEdible(Edible edible) {
        this.edible = edible;
    }

    /**
     * Constructor for the class
     * @param edible The edible food to be eaten
     */
    public EatAction(Edible edible) {
        setEdible(edible);
    }

    /**
     * Method to execute the eat action by the actor
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing the edible food is eaten by the actor
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        String description = getEdible().ateBy(actor);

        // If the actor consumed something deadly, remove immediately to avoid further actions
        if (!actor.isConscious()) {
            actor.unconscious(map);
        }
        return description;
    }

    /**
     * Method showing the description of the eat action
     * @param actor The actor performing the action.
     * @return A string showing that the actor will eat this edible
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will eat this " + getEdible().getClass().getSimpleName();
    }
}

