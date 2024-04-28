package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.weapons.WeaponItem;
import game.actions.AttackAction;
import game.actions.ConsumeItemAction;
import game.actors.Status;

/**
 * Special Scrap Abstract Class
 * Created by:
 * @author kylepatocs
 */
public interface Consumable {
    /**
     * Creates a consumable action if the special scrap is able to be consumed
     * @param actor the actor consuming the item
     * @param item the item to be consumed
     * @param HealthRestore the health amount that the actor will gain by consuming the item
     * @return new consumeItemAction if it is able to be consumed if not return null
     */
    default Action getConsumableAction(Actor actor, Item item, int HealthRestore) {
        return new ConsumeItemAction(actor, item, HealthRestore);
    }

}
