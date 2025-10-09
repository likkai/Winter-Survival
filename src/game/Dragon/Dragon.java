package game.Dragon;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.actions.AttackAction;
import game.states.State;
import game.statuses.TamedStatus;

import java.util.Arrays;

/**
 * <h1>Dragon</h1>
 * Dragon class to represent Dragon
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public abstract class Dragon extends Actor {

    /**
     * Constructor for the dragon class
     * @param name The name of the dragon
     * @param displayChar the character that will represent the Dragon in the display
     * @param hitPoints The dragon's starting hit point
     */
    public Dragon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    /**
     * Constant to show the capacity of states the dragon can have at most
     */
    private static final int CAPACITY = 3;
    /**
     * Array of capacity = CAPACITY to store the states the dragon has
     */
    private final State[] states = new State[CAPACITY];
    /**
     * This shows how many states are inside states array
     */
    private int statesLength = 0;
    /**
     * The current state that the dragon is adopting
     */
    private State currentState;
    /**
     * The index of the currentState
     */
    private int currentStateIndex = 0;

    /**
     * Getter method with defensive copying for states
     * @return A copied version of states
     */
    public State[] getStates() {
        return Arrays.copyOf(states, states.length);
    }

    /**
     * Method to add state into states array
     * @param state The state to be added into states array
     */
    public void addState(State state) {
        if (statesLength < CAPACITY)
        {
            states[statesLength] = state;
            statesLength++;
        }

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
        if (currentState == null)
        {
            //Get first state if current state is null
            currentState = getStates()[currentStateIndex];
            currentState.adoptState(this);
            currentStateIndex = (currentStateIndex + 1) % CAPACITY;
        }
        else{
            //Revert changes in previous state
            if (currentState.nextState(this))
            {
                //Get next state
                currentState = getStates()[currentStateIndex];
                currentState.adoptState(this);
                currentStateIndex = (currentStateIndex + 1) % CAPACITY;
            }

        }

        Behaviour behaviour = currentState.getBehaviour();
        return behaviour.generateAction(this,map);
    }
}
