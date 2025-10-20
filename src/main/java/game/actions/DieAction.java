package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;

/**
 * Shows string description of an actor dying
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class DieAction extends Action {
    private final String description;

    /**
     * Constructor.
     *
     * @param description the string describing how the actor dies.
     */
    public DieAction(String description) {
        this.description = description;
    }

    /**
     * Perform the Action.
     *
     * @param actor The actor who died.
     * @param map   The map the actor is on.
     * @return the string describing how the actor dies.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return description;
    }

    /**
     * Describe what action will be performed if this Action is chosen in the menu.
     *
     * @param actor The actor performing the action.
     * @return the action description to be displayed on the menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }
}
