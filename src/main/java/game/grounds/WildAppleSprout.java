package game.grounds;

import game.fruits.Apple;
import game.fruits.Fruit;

/**
 * A class representing WildAppleSprout
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class WildAppleSprout extends Sprout {
    
    /**
     * Constructor for the WildAppleSprout class
     * @param turnsToGrow the number of turns the sprout takes to grow
     * @param turnsToDropFruit the number of turns the sprout takes to drop a fruit
     * @param growChance the % chance of a successful growth
     * @param plant the plant that this sprout grows to
     */
    public WildAppleSprout(int turnsToGrow, int turnsToDropFruit, double growChance, Plant plant) {
        super(',', "Wild Apple Sprout",turnsToGrow, turnsToDropFruit,growChance, plant);


    }

    /**
     * The method to get the fruit that may be dropped by this sprout
     * @return fruit that may be dropped by this sprout
     */
    @Override
    public Fruit getFruit() {
        return new Apple();
    }


}
