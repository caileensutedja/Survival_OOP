package game.actors;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actions.DoNothingAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.SellItemAction;
import game.printables.PurchasableItem;
/**
 * HumanoidFigure extends Actor
 * Created By:
 * @author callistacleine
 * Modified By:
 * @author caileensutedja
 */
public class HumanoidFigure extends Actor {
    public HumanoidFigure()
    {
        super("Humanoid Figure", 'H', Integer.MAX_VALUE);
    }
    /**
     * Prevents any damage to this actor, making it invulnerable.
     * @param points Damage points, which are ignored.
     */
    @Override
    public void hurt(int points) {
        // Override to prevent any damage
        // This method now does nothing, effectively making this actor invulnerable.
    }
    /**
     * Ensures that this actor is always considered conscious.
     * @return true, indicating the actor is always conscious.
     */
    @Override
    public boolean isConscious() {
        return true;
    }
    /**
     * Determines allowable actions when other actors are nearby, enabling selling interactions.
     * @param otherActor The actor potentially interacting with this humanoid.
     * @param direction The direction from which the interaction is initiated.
     * @param map The current game map.
     * @return An ActionList containing available interactions.
     */
    @Override
    public ActionList allowableActions(Actor otherActor, String direction, GameMap map) {
        ActionList actions = new ActionList();
        Location myLocation = map.locationOf(this);
        Location otherLocation = map.locationOf(otherActor);
        if (isAdjacent(myLocation, otherLocation)){
            // Add sell actions for each sellable item the other actor is carrying
            for (Item item : otherActor.getItemInventory()) {
                if (item.hasCapability(Status.SELLABLE_ITEM)){
                    actions.add(new SellItemAction((PurchasableItem) item));
                }
            }
        }
        return actions;
    }
    /**
     * Checks if two locations are adjacent or the same, facilitating proximity-based interactions.
     * @param a The location of this humanoid.
     * @param b The location of another actor.
     * @return true if the locations are adjacent or the same.
     */
    private boolean isAdjacent(Location a, Location b) {
        // Checks if locations are next to each other or the same
        return Math.abs(a.x() - b.x()) <= 1 && Math.abs(a.y() - b.y()) <= 1;
    }
    /**
     * HumanoidFigure takes no action during its turn, effectively doing nothing.
     * @return null, as no action is performed.
     */
    @Override
    public Action playTurn(ActionList actions, Action lastAction, GameMap map, edu.monash.fit2099.engine.displays.Display display) {
        // HumanoidFigure does nothing in its turn.
        return new DoNothingAction();
    }
}
