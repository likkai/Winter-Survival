package game.Dragooner;

import edu.monash.fit2099.engine.actors.Actor;
import game.states.State;

public abstract class Dragon extends Actor {
    Dragon(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
    }

    private final State[] states = new State[3];

}
