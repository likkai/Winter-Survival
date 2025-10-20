package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.capabilities.Drinkable;

/**
 * <h1>DrinkAction</h1>
 * Drink Action class to represent a drink action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class DrinkAction extends Action {

    /**
     * A drinkable object
     */
    private Drinkable drinkable;

    /**
     * A constructor for the DrinkAction Class
     * @param drinkable A drinkable object
     */
    public DrinkAction(Drinkable drinkable) {
        setDrinkable(drinkable);

    }

    /**
     * Getter method for drinkable attribute
     * @return A drinkable object
     */
    private Drinkable getDrinkable() {
        return drinkable;
    }

    /**
     * Setter method for drinkable attribute
     * @param drinkable A drinkable object
     */
    private void setDrinkable(Drinkable drinkable) {
        this.drinkable = drinkable;
    }

    /**
     * Method to drink the drinkable by the actor
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the drink action has been executed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return getDrinkable().drunkBy(actor);

    }

    /**
     * Method to provide description of the drink action
     * @param actor The actor performing the action.
     * @return A string describing that the actor will drink this drinkable, in menu
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will drink this " + getDrinkable().getClass().getSimpleName() + " to regain hydration levels.";
    }


}
