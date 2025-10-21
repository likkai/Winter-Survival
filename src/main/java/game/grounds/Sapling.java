package game.grounds;

import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.Location;
import game.capabilities.FruitBearable;
import game.fruits.Fruit;

import java.util.ArrayList;
import java.util.Random;

/**
 * A class representing Sapling
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public abstract class Sapling extends Plant implements FruitBearable {

    /**
     * The random number generator
     */
    private final static Random RANDOM = new Random();

    /**
     * The total % chance of growing
     */
    private final static int TOTAL_CHANCE = 100;

    /**
     * The number of turns the sapling takes to grow
     */
    private int turnsToGrow;

    /**
     * The number of turns the sapling takes to drop a fruit
     */
    private int turnsToDropFruit;

    /**
     * The % chance of a successful growth
     */
    private double growChance;

    /**
     * The plant that this sapling grows to
     */
    private Plant plant;

    /**
     * The minimum number of turns the sapling takes to grow
     */
    private final static int MINIMUM_TURNS_TO_GROW = 1;

    /**
     * The minimum % chance of a successful growth
     */
    private final static double MINIMUM_GROW_CHANCE = 0;

    /**
     * Constructor for the Sapling class
     *
     * @param displayChar character to display for this type of terrain
     * @param name The name of this tree
     */
    public Sapling(char displayChar, String name, int turnsToGrow,int turnsToDropFruit, double growChance, Plant plant) {
        super(displayChar, name);
        this.setTurnsToGrow(turnsToGrow);
        this.setTurnsToDropFruit(turnsToDropFruit);
        this.setGrowChance(growChance);
        this.setPlant(plant);
    }

    /**
     * A getter for RANDOM
     * @return the random number generator
     */
    public static Random getRandom() {
        return RANDOM;
    }

    /**
     * A getter for TOTAL_CHANCE
     * @return The total % chance of growing
     */
    public static int getTotalChance() {
        return TOTAL_CHANCE;
    }

    /**
     * A getter for turnsToGrow
     * @return the number of turns the sapling takes to grow
     */
    public int getTurnsToGrow() {
        return this.turnsToGrow;
    }

    /**
     * A setter for turnsToGrow
     * @param turnsToGrow the number of turns the sapling takes to grow
     */
    public void setTurnsToGrow(int turnsToGrow) {
        if (turnsToGrow >= Sapling.getMinimumTurnsToGrow()) {
            this.turnsToGrow = turnsToGrow;
        } else {
            throw new IllegalArgumentException("Turns to Grow must be a positive integer");
        }
    }

    /**
     * A getter for the growChance
     * @return the number of turns the sapling takes to grow
     */
    public double getGrowChance() {
        return this.growChance;
    }

    /**
     * A setter for the growChance
     * @param growChance the number of turns the sapling takes to grow
     */
    public void setGrowChance(double growChance) {
        if (growChance >= Sapling.getMinimumGrowChance() && growChance <= Sapling.getTotalChance()) {
            this.growChance = growChance;
        } else {
            throw new IllegalArgumentException("Grow Chance must be less than or equal to 100 and more than or equal to 0");
        }

    }

    /**
     * A getter for plant
     * @return the plant that this sapling grows to
     */
    public Plant getPlant() {
        return this.plant;
    }

    /**
     * A setter for plant
     * @param plant the plant that this sapling grows to
     */
    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    /**
     * A getter for MINIMUM_TURNS_TO_GROW
     * @return The minimum number of turns the sapling takes to grow
     */
    public static int getMinimumTurnsToGrow(){
        return MINIMUM_TURNS_TO_GROW;
    }

    /**
     * A getter for MINIMUM_GROW_CHANCE
     * @return The minimum % chance of a successful growth
     */
    public static double getMinimumGrowChance(){
        return MINIMUM_GROW_CHANCE;
    }

    /**
     * A method to check whether the sapling successfully grew, true if successfully grew, false otherwise
     * @return true if successfully grew, false otherwise
     */
    public boolean getGrowOutcome(){
        double successfulRoll = getRandom().nextDouble(getTotalChance());
        return successfulRoll >= getTotalChance()-this.getGrowChance();
    }

    /**
     * A method to grow this sapling
     * @param location the location that the sapling is at
     */
    public void grow(Location location){
        location.setGround(this.getPlant());
    }

    /**
     * Method to show the sapling has dropped a fruit
     * @param location The location that the fruit will drop at
     * @param fruit The fruit to be dropped
     */
    @Override
    public void dropFruitBy(Location location, Fruit fruit) {
        location.addItem(fruit);
    }

    /**
     * The method to get the fruit that may be dropped by this sapling
     * @return fruit that may be dropped by this sapling
     */
    public abstract Fruit getFruit();

    /**
     * The method to check if this sapling can grow, true if this sapling can grow, false otherwise
     * @return true if this sapling can grow, false otherwise
     */
    public boolean canGrow(){
        return this.getAge() % this.getTurnsToGrow() == 0;
    }

    /**
     * A getter of turnsToDropFruit
     * @return the number of turns the sapling takes to drop a fruit
     */
    public int getTurnsToDropFruit() {
        return this.turnsToDropFruit;
    }

    /**
     * A setter of turnsToDropFruit
     * @param turnsToDropFruit the number of turns the sapling takes to drop a fruit
     */
    public void setTurnsToDropFruit(int turnsToDropFruit) {
        if (turnsToDropFruit >= this.getTurnsToDropFruit()) {
            this.turnsToDropFruit = turnsToDropFruit;
        } else {
            throw new IllegalArgumentException("Turns to Drop Fruit must be more than or equal to 0");
        }
    }

    /**
     * A getter for VALUE_FOR_NO_DROP
     * @return The value of a drop fruit turn that represents the inability to drop fruits for a particular sapling.
     */
    public int getValueForNoDrop() {
        return VALUE_FOR_NO_DROP;
    }

    /**
     * The method to check if the particular sapling is capable of dropping a fruit, true if the particular sapling is capable of dropping a fruit, false otherwise
     * @return true if the particular sapling is capable of dropping a fruit, false otherwise.
     */
    public boolean isFruitBearable(){
        return this.getTurnsToDropFruit() != this.getValueForNoDrop();
    }

    /**
     * The method to check if the sapling can drop the fruit on this turn, true if the sapling can drop the fruit on this turn, false otherwise.
     * @return true if the sapling can drop the fruit on this turn, false otherwise.
     */
    public boolean canDropFruit(){
        return this.getAge() % this.getTurnsToDropFruit() == 0;
    }

    /**
     * The method to allow the sapling to experience the joy of time
     * @param location The location of the Ground
     */
    @Override
    public void tick(Location location) {
        this.incrementAge(Plant.getIncrement());

        if (this.canGrow() && this.getGrowOutcome()){
            this.grow(location);
        } else if (this.isFruitBearable() && this.canDropFruit())
        {
            ArrayList<Location> locations = new ArrayList<>();
            // Get surrounding locations
            for (Exit exit : location.getExits()) {
                Location destination = exit.getDestination();
                locations.add(destination);

            }
            if (!locations.isEmpty()) {

                Location chosenLocation = locations.get(getRandom().nextInt(locations.size()));
                this.dropFruitBy(chosenLocation,this.getFruit());
            }
        }
    }
}
