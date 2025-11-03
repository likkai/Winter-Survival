package game.animals;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.CommonAttributes;
import game.RandomElement;
import game.actions.TameAction;
import game.behaviours.AttackBehaviour;
import game.behaviours.CollectFruitBehaviour;
import game.behaviours.FollowBehaviour;
import game.capabilities.Tameable;
import game.fruits.Apple;
import game.statuses.TamedStatus;

import java.util.List;

/**
 * <h1>Deer</h1>
 * Deer class to represent a deer
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class Deer extends Animal implements Tameable {

    /**
     * The initial warmth level of the deer
     */
    private static final int INITIAL_WARMTH = 10;

    /**
     * The constructor of the Deer class.
     *
     * @param name        the name of the Deer
     * @param displayChar the character that will represent the Deer in the
     *                    display
     * @param hitPoints   the Deer's starting hit points
     */
    public Deer(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addNewStatistic(CommonAttributes.WARMTH_LEVEL, new BaseActorAttribute(INITIAL_WARMTH));
    }

    /**
     * Method to shows the list of actions that the otherActor can perform
     * @param otherActor the Actor that might be performing attack
     * @param direction  String representing the direction of the other Actor
     * @param map        current GameMap
     * @return A list of actions that the otherActor can perform
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = super.allowableActions(otherActor, direction, map);
        if (otherActor.hasAbility(Abilities.CAN_TAME) && !this.hasStatus(TamedStatus.class)) {
            for (Item item : otherActor.getItemInventory()) {
                if (item.hasAbility(Abilities.CAN_TAME)) {

                    actions.add(new TameAction(this, item));
                }
            }
        }
        return actions;
    }

    /**
     * Method to show that the deer is tamed by the actor using an item
     * @param actor The actor that is taming the deer
     * @param item The item that is used to tame the deer
     * @return A string showing that the deer has been tamed by the actor using an item
     */
    @Override
    public String tamedBy(Actor actor, Item item) {
        this.addStatus(new TamedStatus());
        actor.removeItemFromInventory(item);
        this.removeBehaviour(AttackBehaviour.getPriority());
        this.addBehaviour(FollowBehaviour.getPriority(),new FollowBehaviour(actor));
        this.addBehaviour(CollectFruitBehaviour.getPriority(),new CollectFruitBehaviour(actor));
        return this + " has been tamed by the " + actor + " using " + item;
    }

    /**
     * When deer is spawned, an apple is added to one of the exits.
     * @param location The location where the animal is spawned.
     */
    @Override
    public void onSpawn(Location location) {
        List<Exit> exits = location.getExits();
        Exit exit = RandomElement.choice(exits);

        // If there are no available exits, nothing happens
        if (exit == null) {
            return;
        }

        Location surrounding = exit.getDestination();

        // Add an apple to the exit
        surrounding.addItem(new Apple());
    }
}
