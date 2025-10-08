package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.effects.CoatingEffect;
import game.weapons.WeaponItem;

import java.util.function.Supplier;


/**
 * Coat Action class to represent a Coat action done by an actor.
 *
 * @author Ben Chong Wei Heng
 * @version 1.0.0
 */
public class CoatAction extends Action {

    /**
     * A weaponItem object
     */
    private WeaponItem weaponItem;

    /**
     * A coating types used on the weaponItem
     */
    private Supplier<CoatingEffect> coatingTypes;

    /**
     * The material used
     */
    private String material;

    /**
     * The item used to coat if present
     */
    private Item itemUsedToCoat;

    /**
     * A constructor for the CoatAction Class
     * @param weaponItem A weapon being coated
     * @param coatingTypes A coating types used on the coatable
     * @param material The material used
     * @param itemUsedToCoat The item used to coat if present
     */
    public CoatAction(WeaponItem weaponItem, Supplier<CoatingEffect> coatingTypes, String material, Item itemUsedToCoat) {
        setWeaponItem(weaponItem);
        setCoatingTypes(coatingTypes);
        setMaterial(material);
        setItemUsedToCoat(itemUsedToCoat);
    }

    /**
     * Getter method for coatable attribute
     * @return A coatable object
     */
    private WeaponItem getWeaponItem() {
        return weaponItem;
    }

    /**
     * Getter method for coatingTypes attribute
     * @return A coating types used on the coatable
     */
    private Supplier<CoatingEffect> getCoatingTypes(){
        return coatingTypes;
    }

    /**
     * Getter method for material attribute
     * @return A material string
     */
    private String getMaterial() {
        return material;
    }

    /**
     * Setter method for coatable attribute
     * @param weaponItem A weaponItem object
     */
    private void setWeaponItem(WeaponItem weaponItem) {
        this.weaponItem = weaponItem;
    }

    /**
     * Setter method for coatingTypes attribute
     * @param coatingTypes A coating types used on the coatable
     */
    private void setCoatingTypes(Supplier<CoatingEffect> coatingTypes){
        this.coatingTypes = coatingTypes;
    }

    /**
     * Setter method for itemUsedToCoat attribute
     * @param itemUsedToCoat The item used to coat if present
     */
    private void setItemUsedToCoat(Item itemUsedToCoat){
        this.itemUsedToCoat = itemUsedToCoat;
    }

    /**
     * Setter method for material attribute
     * @return A material string
     */
    private void setMaterial(String material) {
        this.material = material;
    }

    /**
     * Method to coat the coatable by the actor
     * If it's an item in the backpack, remove the item from the backpack
     *
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return A string showing that the coatable coat by the coating types
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (itemUsedToCoat != null){
            actor.removeItemFromInventory(itemUsedToCoat);
        }
        if(weaponItem.hasAbility(Abilities.CAN_BE_COATED)){
            weaponItem.setCoating(coatingTypes);
        }
        return getWeaponItem().getClass().getSimpleName() + " has been coated with " + coatingTypes;
    }

    /**
     * Method to provide description of the coat action
     * @param actor The actor performing the action.
     * @return A string showing that the actor will coat the weapon with its coating types
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " will coat " + getWeaponItem().getClass().getSimpleName() + " with " + getMaterial();
    }
}
