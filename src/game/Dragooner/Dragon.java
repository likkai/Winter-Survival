package game.Dragooner;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.EarthState;
import game.states.State;

import java.util.Arrays;

public abstract class Dragon extends Actor {
    Dragon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    private final State[] states = new State[3];

    /**
     * Getter method with defensive copying for states
     * @return A copied version of states
     */
    public State[] getStates() {
        return Arrays.copyOf(states, states.length);
    }
}
