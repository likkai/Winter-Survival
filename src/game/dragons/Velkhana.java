package game.dragons;

import game.states.EarthState;
import game.states.IceState;
import game.states.WindState;

/**
 * <h1>Velkhana</h1>
 * Velkhana class to represent Velkhana which is a dragon
 * This dragon will have 3 states , which are wind , ice and earth state
 * The states are cycled from wind to ice to earth back to wind
 * @author Lim Kian Bong
 * @version 1.0.0
 * */
public class Velkhana extends Dragon{

    /**
     * Constructor for the Velkhana class
     * @param name The name of the Velkhana
     * @param displayChar the character that will represent the Velkhana in the display
     * @param hitPoints The Velkhana's starting hit point
     */
    public Velkhana(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.addState(new WindState());
        this.addState(new IceState());
        this.addState(new EarthState());
    }


}
