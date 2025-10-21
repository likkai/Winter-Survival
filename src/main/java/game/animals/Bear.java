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
import game.actions.TameAction;
import game.behaviours.AttackBehaviour;
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectBehaviour;
import game.capabilities.Tameable;
import game.fruits.YewBerry;
import game.statuses.TamedStatus;
import game.statuses.TamerStatus;
import game.weapons.Claw;

/**
 * <h1>Bear</h1>
 * Bear class to represent a bear
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class Bear extends Animal implements Tameable  {

    /**
     * The initial warmth level of the bear
     */
    private static final int INITIAL_WARMTH = 50;

    /**
     * The spawn rate of yewberries around the bear upon spawning
     */
    private static final int YEWBERRY_SPAWN_RATE = 50;

    /**
     * The constructor of the Bear class.
     *
     * @param name        the name of the Bear
     * @param displayChar the character that will represent the Bear in the
     *                    display
     * @param hitPoints   the Bear's starting hit points
     */
    public Bear(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        setIntrinsicWeapon(new Claw());
        this.addBehaviour(AttackBehaviour.getPriority(),new AttackBehaviour());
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
     * Method to show that the bear is tamed by the actor using an item
     * @param actor The actor that is taming the bear
     * @param item The item that is used to tame the bear
     * @return A string showing that the bear has been tamed by the actor using an item
     */
    @Override
    public String tamedBy(Actor actor, Item item) {

        this.addStatus(new TamedStatus());
        actor.removeItemFromInventory(item);
        this.removeBehaviour(AttackBehaviour.getPriority());
        this.addBehaviour(FollowBehaviour.getPriority(), new FollowBehaviour(actor));
        this.addBehaviour(ProtectBehaviour.getPriority(),new ProtectBehaviour(actor));
        actor.addStatus(new TamerStatus());
        return this + " has been tamed by the " + actor + " using " + item;
    }

    /**
     * When a bear is spawned, there is a 50% rate of spawning yewberry in each exit.
     * @param location The location where the animal is spawned.
     */
    @Override
    public void onSpawn(Location location) {
        int chance = random.nextInt(100);
        for (Exit exit : location.getExits()) {
            Location surrounding = exit.getDestination();
            if (chance < YEWBERRY_SPAWN_RATE) {
                surrounding.addItem(new YewBerry());
            }
        }
    }
}
