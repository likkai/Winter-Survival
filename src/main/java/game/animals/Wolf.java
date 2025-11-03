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
import game.behaviours.FollowBehaviour;
import game.behaviours.ProtectBehaviour;
import game.capabilities.Tameable;
import game.grounds.ResponsiveYewBerryTree;
import game.statuses.TamedStatus;
import game.weapons.Fangs;

import java.util.ArrayList;
import java.util.List;

/**
 * <h1>Wolf</h1>
 * Wolf class to represent a wolf
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class Wolf extends  Animal implements Tameable {

    /**
     * The initial warmth level of the wolf
     */
    private static final int INITIAL_WARMTH = 25;

    /**
     * The constructor of the Wolf class.
     *
     * @param name        the name of the Wolf
     * @param displayChar the character that will represent the Wolf in the
     *                    display
     * @param hitPoints   the Wolf's starting hit points
     */
    public Wolf(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        setIntrinsicWeapon(new Fangs());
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
     * Method to show that the wolf is tamed by the actor using an item
     * @param actor The actor that is taming the wolf
     * @param item The item that is used to tame the wolf
     * @return A string showing that the wolf has been tamed by the actor using an item
     */
    @Override
    public String tamedBy(Actor actor, Item item) {
        this.addStatus(new TamedStatus());
        actor.removeItemFromInventory(item);
        this.removeBehaviour(AttackBehaviour.getPriority());
        this.addBehaviour(FollowBehaviour.getPriority(),new FollowBehaviour(actor));
        this.addBehaviour(ProtectBehaviour.getPriority(),new ProtectBehaviour(actor));
        return this + " has been tamed by the " + actor  + " using " + item;
    }

    /**
     * When a wolf is spawned, it will grow a Responsive Yew Berry Tree in one of its surrounding.
     * Before growing, it will check whether the ground can be entered by actors and does not have the CANNOT_BE_GROWN_ON ability.
     *
     * @param location The location where the animal is spawned.
     */
    @Override
    public void onSpawn(Location location) {
        List<Exit> exits = location.getExits();
        List<Location> validLocations = new ArrayList<>();

        // The trees cannot be grown on grounds that cannot be entered or those with the CANNOT_BE_GROWN_ON ability.
        // For example, we cannot grow on a WildAppleTree. Otherwise, it will replace the existing tree.
        for (Exit exit : exits) {
            Location destination = exit.getDestination();
            if (destination.canActorEnter(this) && !destination.getGround().hasAbility(Abilities.CANNOT_BE_GROWN_ON)) {
                validLocations.add(destination);
            }
        }

        Location growLocation = RandomElement.choice(validLocations);
        if (growLocation == null) {
            return;
        }

        growLocation.setGround(new ResponsiveYewBerryTree('Y', "Responsive Yew Berry Tree"));
    }
}
