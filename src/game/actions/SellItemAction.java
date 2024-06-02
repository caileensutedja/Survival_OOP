package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.PurchasableItem;
/**
 * SellItemAction extends Action
 * Created By:
 * @author callistacleine
 * Modified By:
 * @author caileensutedja
 */
public class SellItemAction extends Action
{
    private final PurchasableItem item;
    /**
     * Constructor for SellItemAction
     *
     * @param item The item to be sold
     */
    public SellItemAction(PurchasableItem item) {
        this.item = item;
    }
    /**
     * Executes the sell action, removing the item from the actor's
     * inventory and crediting their balance with the item's price.
     * @param actor The actor performing the sell action.
     * @param map The game map where the action is being performed.
     * @return A string describing the action's outcome, indicating that the item was sold
     * and the sale price added to the actor's balance.
     */
    public String execute(Actor actor, GameMap map) {
        if (item.attemptSell(actor, map)) {
            int salePrice = item.getPrice();
            actor.addBalance(salePrice);
            actor.removeItemFromInventory((Item) item);
            return actor + " sold " + item.getItemName() + " for " + salePrice + " credits.";
        } else {
            return actor + " failed to sell " + item.getItemName() + ".";
        }
    }
    /**
     * Menu description
     *
     * @param actor The actor performing the action.
     * @return A string description of the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + item;
    }
}
