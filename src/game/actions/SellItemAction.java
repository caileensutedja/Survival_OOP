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
        actor.removeItemFromInventory((Item) item);
        return actor + " sold " + item.getItemName() + " for " + item.getSalePrice() + " credits.";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " sells " + item;
    }
}
