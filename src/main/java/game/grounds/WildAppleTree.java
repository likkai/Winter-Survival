package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FruitBearable;
import game.fruits.Apple;
import game.fruits.Fruit;

import java.util.ArrayList;
import java.util.Random;

/**
 * <h1>WildAppleTree</h1>
 * Wild Apple Tree class to represent a wild apple tree
 * @author Lim Kian Bong
 * @author Lee Zhe Qi
 * @version 1.0.0
 * */
public class WildAppleTree extends Tree implements FruitBearable {

    /**
     * How many turns it takes before spawning an apple
     */
    private static final int INTERVAL = 3;
    /**
     * Constructor for this class
     */
    public WildAppleTree() {
        super('T', "Wild Apple Tree");

    }
    /**
     * Method to show the wild apple tree has dropped a fruit
     * @param location The location that the fruit will drop at
     * @param fruit The fruit to be dropped
     */
    @Override
    public void dropFruitBy(Location location,Fruit fruit) {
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
                dropFruitBy(chosenLocation,new Apple());
            }
        }
    }
}
