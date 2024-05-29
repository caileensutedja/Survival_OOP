package game.actors;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.SellableItem;
import game.actions.SellItemAction;

public class HumanoidFigure extends Actor {
    public HumanoidFigure()
    {
        super("Humanoid Figure", 'H', Integer.MAX_VALUE);
    }

    @Override
    public void hurt(int points) {
        // Override to prevent any damage
        // This method now does nothing, effectively making this actor invulnerable.
    }
    @Override
    public boolean isConscious() {
        return true;
    }
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        // Add sell actions for each sellable item the other actor is carrying
        for (Item item : otherActor.getItemInventory()) {
            if (item.hasCapability(Status.SELLABLE_ITEM)){
                actions.add(new SellItemAction((SellableItem) item));
            }
        }
        return actions;
    }
}
