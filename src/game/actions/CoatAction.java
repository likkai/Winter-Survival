package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.CoatingTypes;
import game.capabilities.Coatable;

public class CoatAction extends Action {
    private Coatable coatable;
    private CoatingTypes coatingTypes;
    private Item itemUsedToCoat;

    public CoatAction(Coatable coatable, CoatingTypes coatingTypes, Item itemUsedToCoat) {
        setCoatable(coatable);
        setCoatingTypes(coatingTypes);
        setItemUsedToCoat(itemUsedToCoat);
    }

    private Coatable getCoatable() {
        return coatable;
    }

    private CoatingTypes getCoatingTypes(){
        return coatingTypes;
    }

    private Item getItemUsedToCoat(){
        return itemUsedToCoat;
    }

    private void setCoatable(Coatable coatable) {
        this.coatable = coatable;
    }

    private void setCoatingTypes(CoatingTypes coatingTypes){
        this.coatingTypes = coatingTypes;
    }

    private void setItemUsedToCoat(Item itemUsedToCoat){
        this.itemUsedToCoat = itemUsedToCoat;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        if (itemUsedToCoat != null){
            actor.removeItemFromInventory(itemUsedToCoat);
        }
        return getCoatable().coatedBy(coatingTypes);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " will coat " + getCoatable().getClass().getSimpleName() + " with " + getCoatingTypes();
    }
}
