package game;

/**
 * Use this enum to represent abilities.
 * Example #1: if the player can jump over walls, you can attach Abilities.WALL_JUMP to the Player class
 */
public enum Abilities {
    /**
     * Ability to show this actor can attack
     */
    CAN_ATTACK,
    /**
     * Ability to show this actor can tame
     */
    CAN_TAME,
    /**
     * Ability to show that this actor is not afraid of coldness
     */
    COLD_RESISTANT,
    /**
     * Ability to show that this actor is spawned by the meadows
     */
    SPAWNED_BY_MEADOWS,
    /**
     * Ability to show that this actor is the player
     */
    IS_PLAYER,
    /**
     * Ability to show that this weaponItem can be coated
     */
    CAN_BE_COATED,
    /**
     * Ability to show that this Ground cannot be grown on (like a Tree cannot be grown on a Wall)
     */
    CANNOT_BE_GROWN_ON,
    /**
     * Ability to increase damage to other actors
     */
    DAMAGE_BUFFED,
}
