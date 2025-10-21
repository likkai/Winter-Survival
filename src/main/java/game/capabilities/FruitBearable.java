package game.capabilities;


import edu.monash.fit2099.engine.positions.Location;
import game.fruits.Fruit;

/**
 * <h1>FruitBearable</h1>
 * Fruit Bearable interface to represent a FruitBearable
 * @author Lim Kian Bong
 * @author Lee Zhe Qi
 * @version 1.0.0
 * */
public interface FruitBearable {

    /**
     * The value of a drop fruit turn that represents the inability to drop fruits for a particular object.
     */
    int VALUE_FOR_NO_DROP = 0;
    /**
     * Method to show that a fruit has been drop by this fruitbearable to a location
     * @param location The location that the fruit will drop at
     * @param fruit The fruit to be dropped
     */
    void dropFruitBy(Location location, Fruit fruit);
}
