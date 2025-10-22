package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FruitBearable;
import game.fruits.Fruit;
import game.fruits.YewBerry;

import java.util.ArrayList;
import java.util.Random;
/**
 * <h1>YewBerryTree</h1>
 * Yew Berry Tree class to represent a YewBerryTree
 * @author Lim Kian Bong
 * @author Lee Zhe Qi
 * @version 1.0.0
 * */
public class YewBerryTree extends Tree implements FruitBearable {

    /**
     * How many turns it takes before spawning a yew berry
     */
    private static final int INTERVAL = 5;

    /**
     * Constructor for this class
     */
    public YewBerryTree(char displayChar, String name) {
        super(displayChar, name);
    }

    /**
     * Method to show the yew berry tree has dropped a fruit
     * @param location The location that the fruit will drop at
     * @param fruit The fruit to be dropped
     */
    @Override
    public void dropFruitBy(Location location, Fruit fruit) {
        location.addItem(fruit);
    }

    /**
     * A getter for the INTERVAL
     * @return the number of turns it takes before spawning an apple
     */
    public int getInterval(){
        return INTERVAL;
    }
    /**
     * Method to allow the tree to experience time and drop fruit if it's time
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        this.incrementAge(Plant.getIncrement());
        if (this.getAge() % this.getInterval() == 0)
        {
            ArrayList<Location> locations = new ArrayList<>();
            // Get surrounding locations
            for (Exit exit : location.getExits()) {
                Location destination = exit.getDestination();
                locations.add(destination);

            }
            if (!locations.isEmpty()) {
                Random random = new Random();
                Location chosenLocation = locations.get(random.nextInt(locations.size()));
                dropFruitBy(chosenLocation,new YewBerry());
            }
        }
    }
}
