package game.grounds;

import game.capabilities.FruitBearable;
import game.fruits.Apple;
import game.fruits.Fruit;

/**
 * A class representing WildAppleSapling
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class WildAppleSapling extends Sapling implements FruitBearable {


    /**
     * Constructor for the WildAppleSapling class
     * @param turnsToGrow the number of turns the sapling takes to grow
     * @param turnsToDropFruit the number of turns the sapling takes to drop a fruit
     * @param growChance the % chance of a successful growth
     * @param plant the plant that this sapling grows to
     */
    public WildAppleSapling(int turnsToGrow, int turnsToDropFruit, double growChance, Plant plant) {
        super('t', "Wild Apple Sapling",turnsToGrow, turnsToDropFruit, growChance, plant);
        this.setTurnsToDropFruit(turnsToDropFruit);

    }

    /**
     * The method to get the fruit that may be dropped by this sapling
     * @return fruit that may be dropped by this sapling
     */
    @Override
    public Fruit getFruit() {
        return new Apple();
    }

}
