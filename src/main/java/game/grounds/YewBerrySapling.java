package game.grounds;

import game.fruits.Fruit;
import game.fruits.YewBerry;

/**
 * A class representing YewBerrySapling
 * @author Lee Zhe Qi
 * @version 1.0.0
 */
public class YewBerrySapling extends Sapling {

    /**
     * Constructor for the YewBerrySapling class
     * @param turnsToGrow the number of turns the sapling takes to grow
     * @param turnsToDropFruit the number of turns the sapling takes to drop a fruit
     * @param growChance the % chance of a successful growth
     * @param plant the plant that this sapling grows to
     */
    public YewBerrySapling(int turnsToGrow, int turnsToDropFruit, double growChance, Plant plant) {
        super('b', "Yew Berry Sapling",turnsToGrow, turnsToDropFruit,growChance, plant);
    }

    /**
     * The method to get the fruit that may be dropped by this sapling
     * @return fruit that may be dropped by this sapling
     */
    @Override
    public Fruit getFruit(){
        return new YewBerry();
    }
}
