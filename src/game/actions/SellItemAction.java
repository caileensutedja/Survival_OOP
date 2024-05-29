package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.SellableItem;

public class SellItemAction extends Action
{
    private final SellableItem item;

    public SellItemAction(SellableItem item) {
        this.item = item;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        // The item handles all logic, including price adjustments and special effects
//        if (item.attemptSale(actor)) {
        actor.removeItemFromInventory((Item) item);
        return actor + " sold " + item.getItemName() + " for " + item.getSalePrice() + " credits.";
//        } else {
//            return "Failed to sell " + item.getItemName() + ".";
//        }
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + item;
    }
}
