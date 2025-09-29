package game.players;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.ActorAttributeOperation;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttribute;
import edu.monash.fit2099.engine.actors.attributes.BaseAttributes;
import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.displays.Menu;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.Abilities;
import game.items.BedRoll;
import game.items.Bottle;
import game.weapons.BareFist;

/**
 * Class representing the Player.
 * @author Adrian Kristanto
 */
public class Player extends Actor {
    private boolean firstTurn = true;

    /**
     * Constructor.
     *
     * @param name        Name to call the player in the UI
     * @param displayChar Character to represent the player in the UI
     * @param hitPoints   Player's starting number of hitpoints
     */
    public Player(String name, char displayChar, int hitPoints) {
        super(name, displayChar, hitPoints);
        this.setIntrinsicWeapon(new BareFist());
        this.addNewStatistic(PlayerAttributes.HYDRATION_LEVEL, new BaseActorAttribute(20));
        this.addNewStatistic(PlayerAttributes.WARMTH_LEVEL, new BaseActorAttribute(30));
        Item bedroll = new BedRoll("Good Bedroll", '=', true);
        Item bottle = new Bottle("Good Bottle", 'o', true);
        this.addItemToInventory(bedroll);
        this.addItemToInventory(bottle);
        this.enableAbility(Abilities.CAN_ATTACK);
        this.enableAbility(Abilities.IS_PLAYER);
    }

    /**
     * Select and return an action to perform on the current turn.
     * @param actions collection of possible Actions for this Actor
     * @param lastAction The Action this Actor took last turn. Can do
     * interesting things in conjunction with Action.getNextAction()
     * @param map the map containing the Actor
     * @param display the I/O object to which messages may be written
     * @return An action that the player decided to perform
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, Display display) {
        // Handle multi-turn Actions
        if (lastAction.getNextAction() != null) {
            return lastAction.getNextAction();
        }
        //If not first turn
        if (!firstTurn) {
            //Decrease warmth level and hydration level by 1
            reduceAttributes();

            //If warmth level or hydration level reaches 0, then make health = 0
            attributesCheck();

        }
        //If the player is not conscious, then remove it from the map
        if (!consciousCheck(map))
        {
            return new DoNothingAction();
        }
        firstTurn = false;
        // return/print the console menu
        Menu menu = new Menu(actions);
        return menu.showMenu(this, display);
    }

    /**
     * Method to describe the player
     * @return A string describing the player and its player attributes
     */
    @Override
    public String toString() {
        return super.toString() + " Hydration Level :" + " ("
                + this.getAttribute(PlayerAttributes.HYDRATION_LEVEL) + "/"
                + this.getMaximumAttribute(PlayerAttributes.HYDRATION_LEVEL)
                + ")" + " Warmth Level :" + " ("
                + this.getAttribute(PlayerAttributes.WARMTH_LEVEL) + "/"
                + this.getMaximumAttribute(PlayerAttributes.WARMTH_LEVEL)
                + ")";
    }

    /**
     * Method to remove player from map if he is unconscious
     * @param map A map within the system
     * @return True if the player is conscious, false otherwise
     */
    private Boolean consciousCheck(GameMap map)
    {
        if (!this.isConscious()) {
            this.unconscious(map);
            return false;
        }
        return true;
    }

    /**
     * Method to reduce all player attributes by one
     */
    private void reduceAttributes()
    {
        this.modifyAttribute(PlayerAttributes.WARMTH_LEVEL, ActorAttributeOperation.DECREASE, 1);
        this.modifyAttribute(PlayerAttributes.HYDRATION_LEVEL, ActorAttributeOperation.DECREASE, 1);
    }

    /**
     * Method to change player health to 0 , if the player's attributes reaches 0
     */
    private void attributesCheck()
    {
        for (PlayerAttributes attribute : PlayerAttributes.values()) {
            if (getAttribute(attribute) == 0) {
                this.modifyAttribute(BaseAttributes.HEALTH, ActorAttributeOperation.UPDATE, 0);
            }
        }
    }


}