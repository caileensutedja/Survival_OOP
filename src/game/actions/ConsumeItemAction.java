package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.attributes.BaseActorAttributes;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actors.Status;

/**
 * Action for actor to consume Item
 *
 * Created By:
 * @author kylepatocs
 * Modified By:
 * @author caileensutedja
 */
public class ConsumeItemAction extends Action {
    private Actor target;
    private Item consumable;
    private int regenerationAmount;

    /**
     * Constructor
     * @param target the actor consuming the item
     * @param consumable the item being consumed
     * @param regenerationAmount the amount being regenerated from consuming the item
     */
    public ConsumeItemAction(Actor target, Item consumable, int regenerationAmount) {
        this.target = target;
        this.consumable = consumable;
        this.regenerationAmount = regenerationAmount;
    }

    /**
     * Adds regeneration amount to the targets health if the item is consumable.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return string output as a result of consume action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        if (consumable.hasCapability(Status.CONSUMABLE)) {
            if (target.getAttribute(BaseActorAttributes.HEALTH) != target.getAttributeMaximum(BaseActorAttributes.HEALTH)) {
                target.heal(regenerationAmount);
                target.removeItemFromInventory(consumable);
            }
            String string = target + " consumed " + consumable + " and gained " + regenerationAmount + "HP as a result!\n" +
                    "New HP is " + target.getAttribute(BaseActorAttributes.HEALTH) + "/" + target.getAttributeMaximum(BaseActorAttributes.HEALTH);
            if (!target.isConscious()) {
                return string + target.unconscious(actor, map);
            } else {
                if (target.getAttribute(BaseActorAttributes.HEALTH) != target.getAttributeMaximum(BaseActorAttributes.HEALTH)) {
                    return target + " gained " + regenerationAmount + "HP as a result!";
                } else {
                    return target + " is fully healed.";
                }
            }
        }else{
            return "Item is not consumable.";
        }
    }

    /**
     * Menu Description
     * @param actor The actor performing the action.
     * @return Menu description of the action
     */
    @Override
    public String menuDescription(Actor actor) {
        if(consumable.hasCapability(Status.POTENTIALLY_EXPIRED)) {
            return target + " consumes " + consumable;
        }
        return target + " consumes " + consumable + " for " + regenerationAmount + " HP";
    }
}
