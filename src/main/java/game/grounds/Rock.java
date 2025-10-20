package game.grounds;


import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * A class representing Rock
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class Rock extends Ground {

    /**
     * Constructor for the Rock Class
     */
    public Rock() {
        super('R', "Rock");
    }

    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
