package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.SellItemAction;
import game.printables.PurchasableItem;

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
                actions.add(new SellItemAction((PurchasableItem) item));
            }
        }
        return actions;
    }
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, edu.monash.fit2099.engine.displays.Display display) {
        // HumanoidFigure does nothing in its turn.
        return null;
    }
}
