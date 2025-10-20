package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.Abilities;
import game.actions.DrinkAction;
import game.actions.EatAction;
import game.capabilities.Drinkable;
import game.fruits.Fruit;

import java.util.List;

/**
 * This class is for animals that will behave if spawned in the Meadow.
 * It will only generate an action if the animal has a specific ability.
 * Animals with this behaviour enabled will consume fruit on the ground.
 *
 * @author Brand Chong
 * @version 1.0.0
 */
public class MeadowConsumeBehaviour implements Behaviour {

    /**
     * The priority of this behaviour.
     */
    private static final int PRIORITY = 4;

    /**
     * Generate an action to consume fruit or drink from drinkable on the ground if there is any.
     * Only works for animals spawned in the Meadow.
     *
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return an EatAction if there is fruit on the ground, null otherwise
     */
    @Override
    public Action generateAction(Actor actor, GameMap map) {
        // Specific to Meadow animals
        if (!actor.hasAbility(Abilities.SPAWNED_BY_MEADOWS))
            return null;

        // Get fruits on the ground and eat it
        // In this implementation, Fruit is currently the only edible item
        // But if expansion is needed, we just implements the Edible interface like how Fruit works now
        Location here = map.locationOf(actor);
        List<Fruit> fruits = here.getItemsAs(Fruit.class);
        for (Fruit fruit : fruits) {
            here.removeItem(fruit);
            return new EatAction(fruit);
        }

        // Also able to drink from drinkable, but the empty item will remain on the ground
        // Because animals cannot pick up items
        List<Drinkable> drinkables = here.getItemsAs(Drinkable.class);
        for (Drinkable drinkable : drinkables) {
            if (drinkable.canDrink())
                return new DrinkAction(drinkable);
        }

        return null;
    }

    /**
     * Get the priority of this behaviour.
     * @return the priority of this behaviour
     */
    public static int getPriority() {
        return PRIORITY;
    }
}
