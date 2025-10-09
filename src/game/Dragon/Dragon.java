package game.Dragon;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.actions.AttackAction;
import game.states.State;
import game.statuses.TamedStatus;

import java.util.Arrays;

public abstract class Dragon extends Actor {

    Dragon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    private static final int CAPACITY = 3;
    private State[] states = new State[CAPACITY];
    /**
     * This shows how many states are inside states array
     */
    private int statesLength = 0;
    private State currentState;
    private int counter = 0;
    /**
     * Getter method with defensive copying for states
     * @return A copied version of states
     */
    public State[] getStates() {
        return Arrays.copyOf(states, states.length);
    }

    public void setStates(State[] states) {
        this.states = states;
    }

    public void addState(State state) {
        if (statesLength < CAPACITY)
        {
            states[statesLength] = state;
            statesLength++;
        }

    }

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
            currentState = getStates()[counter];
            currentState.adoptState(this);
        }
        else{
            //Revert changes in previous state
            if (currentState.nextState(this))
            {
                //Get next state
                currentState = getStates()[counter%CAPACITY];
                currentState.adoptState(this);
                counter++;
            }

        }

        Behaviour behaviour = currentState.getBehaviour();
        return behaviour.generateAction(this,map);
    }
}
