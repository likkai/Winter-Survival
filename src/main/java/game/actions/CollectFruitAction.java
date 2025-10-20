package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.fruits.Fruit;

import java.util.List;

/**
 * <h1>CollectFruitAction</h1>
 * Collect Fruit Action class to represent a CollectFruitAction done by an actor.
 *
 * @author Lim Kian Bong
 * @version 1.0.0
 */
public class CollectFruitAction extends Action {

    /**
     * The tamer to give the fruits to
     */
    private Actor tamer;
    /**
     * The fruits collected to give to the tamer
     */
    private List<Fruit> fruits;

    /**
     * Constructor for the CollectFruitAction class
     * @param tamer The person to give the fruits to
     * @param fruits The fruits collected to give to the tamer
     */
    public CollectFruitAction(Actor tamer,List<Fruit>fruits) {
        setTamer(tamer);
        setFruits(fruits);
    }

    /**
     * Setter method for the tamer attribute
     * @param tamer The person to give the fruits to
     */
    public void setTamer(Actor tamer) {
        this.tamer = tamer;
    }

    /**
     * Getter method for the tamer attribute
     * @return The person to give the fruits to
     */
    public Actor getTamer() {
        return tamer;
    }

    /**
     * Getter method for the fruits attribute
     * @return The fruits collected to give to the tamer
     */
    public List<Fruit> getFruits() {
        return fruits;
    }

    /**
     * Setter method for the fruits attribute
     * @param fruits The fruits collected to give to the tamer
     */
    public void setFruits(List<Fruit> fruits) {
        this.fruits = fruits;
    }

    /**
     * Method to give fruits to the tamer
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing the actor collected the fruits and gave it to the tamer
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        for (Fruit fruit : getFruits()){
            getTamer().addItemToInventory(fruit);
        }
        return actor + " collected "+ getFruits().size() +" fruits for " + getTamer();
    }

    /**
     * Method to show the description of CollectFruitAction
     * @param actor The actor performing the action.
     * @return nothing as it's used by behaviour only
     */
    @Override
    public String menuDescription(Actor actor) {
        return "";
    }
}
