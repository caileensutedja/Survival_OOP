package game.actors;

/**
 * Use this enum class to represent a status.
 * Example #1: if the player is sleeping, you can attack a Status.SLEEP to the player class
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author kylepatocs
 * @author caileensutedja
 */

public enum Status {
    HOSTILE_TO_ENEMY, ATTACK_ENEMY,
    POTENTIALLY_EXPIRED, CONSUMABLE,
    SELLABLE_ITEM
}
