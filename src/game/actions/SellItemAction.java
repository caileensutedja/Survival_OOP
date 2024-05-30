package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.PurchasableItem;

public class SellItemAction extends Action
{
    private final PurchasableItem item;

    public SellItemAction(PurchasableItem item) {
        this.item = item;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        actor.removeItemFromInventory((Item) item);
        return actor + " sold " + item.getItemName() + " for " + item.getPrice() + " credits.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + item;
    }
}
