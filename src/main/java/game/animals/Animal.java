package game.animals;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.CommonAttributes;
import game.actions.AttackAction;
import game.actions.DieAction;
import game.behaviours.MeadowConsumeBehaviour;
import game.behaviours.WanderBehaviour;
import game.effects.SpawnEffect;
import game.statuses.ActorStatus;
import game.statuses.TamedStatus;
import game.traps.TrapAbilities;

import java.util.Map;
import java.util.Random;
import java.util.TreeMap;

/**
 * <h1>Animal</h1>
 * Abstract animal class to represent animals
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public abstract class Animal extends Actor implements SpawnEffect {

    /**
     * The behaviours that animals can have
     */
    private final Map<Integer, Behaviour> behaviours = new TreeMap<>();
    protected static Random random = new Random();

    /**
     * The constructor of the Actor class.
     *
     * @param name        the name of the Actor
     * @param displayChar the character that will represent the Actor in the
     *                    display
     * @param hitPoints   the Actor's starting hit points
     */
    public Animal(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addStatus(new ActorStatus());
        this.addBehaviour(MeadowConsumeBehaviour.getPriority(), new MeadowConsumeBehaviour());
        this.addBehaviour(WanderBehaviour.getPriority(), new WanderBehaviour());
    }

    /**
     * Method to add new behaviour
     * @param priority The priority of the behaviour
     * @param behaviour The new behaviour
     */
    public void addBehaviour(Integer priority, Behaviour behaviour) {
        this.behaviours.put(priority, behaviour);
    }

    /**
     * Method to remove the behaviour based on the priority of this behaviour
     * @param priority The priority of the behaviour to be removed
     */
    public void removeBehaviour(Integer priority) {
        this.behaviours.remove(priority);
    }

    /**
     * At each turn, select a valid action to perform.
     *
     * @param actions    collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do interesting things in conjunction with Action.getNextAction()
     * @param map        the map containing the Actor
     * @param display    the I/O object to which messages may be written
     * @return the valid action that can be performed in that iteration or null if no valid action is found
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction != null) {
            Action next = lastAction.getNextAction();
            if(next != null){
                return next;
            }
        }

        // Check if the animal is still alive
        this.attributesCheck();
        if (!this.isConscious()) {
            String description = this.unconscious(map);
            return new DieAction(description);
        }

        if (this.hasAbility(TrapAbilities.IMMOBILIZED)){
            return new DoNothingAction();
        }

        for (Behaviour behaviour : behaviours.values()) {
            Action action = behaviour.generateAction(this, map);
            if(action != null)
                return action;
        }
        return new DoNothingAction();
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
        ActionList actions = new ActionList();

        if (otherActor.hasAbility(Abilities.CAN_ATTACK) && !this.hasStatus(TamedStatus.class)) {
            actions.add(new AttackAction(this, direction));
        }
        return actions;
    }

    /**
     * Method to change animal health to 0 , if the animal's attributes reaches 0
     */
    private void attributesCheck()
    {
        for (CommonAttributes attribute : CommonAttributes.values()) {
            if (getAttribute(attribute) == 0) {
                this.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
            }
        }
    }

    /**
     * Method to describe the animal
     * @return A string describing the animal and its animal attributes
     */
    @Override
    public String toString() {
        return super.toString() + " Warmth Level :" + " ("
                + this.getAttribute(CommonAttributes.WARMTH_LEVEL) + "/"
                + this.getMaximumAttribute(CommonAttributes.WARMTH_LEVEL)
                + ")";
    }

    /**
     * Sets the random object used in Animal.
     * @param random the random object to set
     */
    public void setRandom(Random random) {
        Animal.random = random;
    }
}
