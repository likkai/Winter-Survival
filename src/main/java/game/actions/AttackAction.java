package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.weapons.Weapon;
import game.items.Edible;
import game.items.Meat;

/**
 * <h1>AttackAction</h1>
 * Attack Action class to represent an Attack action done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class AttackAction extends Action {

    /**
     * The Actor that is to be attacked
     */
    private Actor target;

    /**
     * The direction of incoming attack.
     */
    private String direction;

    /**
     * Weapon used for the attack
     */
    private Weapon weapon;

    /**
     * Constructor with intrinsic weapon as default
     *
     * @param target the actor to attack
     * @param direction the direction where the attack should be performed (only
     * used for display purposes)
     */
    public AttackAction(Actor target, String direction) {
        setTarget(target);
        setDirection(direction);
    }

    /**
     * Constructor with no direction
     * @param target the actor to attack
     */
    public AttackAction(Actor target) {
        setTarget(target);
    }

    /**
     * Getter method for target attribute
     * @return The target that is being attacked
     */
    public Actor getTarget() {
        return target;
    }

    /**
     * Setter method for target attribute
     * @param target The target that is being attacked
     */
    public void setTarget(Actor target) {
        this.target = target;
    }

    /**
     * Setter method for direction attribute
     * @param direction The direction of the attack
     */
    public void setDirection(String direction) {
        this.direction = direction;
    }

    /**
     * Setter method for weapon to use to attack
     * @param weapon The weapon to use to attack
     */
    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Getter method for direction attribute
     * @return The direction of the attack
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Getter method for weapon attribute
     * @return The weapon to use to attack
     */
    public Weapon getWeapon() {
        return weapon;
    }

    /**
     * Method to attack the target by the actor
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the actor attacked the target
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (getWeapon() == null) {
            setWeapon(actor.getIntrinsicWeapon());
        }
        String result = getWeapon().attack(actor, getTarget(), map);
        if (!getTarget().isConscious()) {
            actor.addItemToInventory(new Meat("meat",'m',true, Edible.RAW));
            result += "\n" + getTarget().unconscious(actor, map);
        }

        return result;
    }

    /**
     * Method to provide description of the attack action
     * @param actor The actor performing the action.
     * @return A string showing that the actor will attack the target with its weapon
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " attacks " + getTarget() + " at " + getDirection() + " with " +
                    (getWeapon() != null ? getWeapon() : actor.getIntrinsicWeapon());
    }
}
