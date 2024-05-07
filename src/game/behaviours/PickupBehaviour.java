package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;
import java.util.Random;

/**
 * A behavior that enables an Actor to pick up the first available item from the ground at its current location.
 * This behavior is part of the decision-making process that determines which action an Actor should perform
 * during its turn based on the items available at its location in the GameMap.
 */
public class PickupBehaviour implements Behaviour
{
    private Random random = new Random();
    /**
     * Determines the action to be performed by the Actor in terms of item collection from the ground.
     * This method checks if there are any items at the Actor's current location, and if so,
     * creates a PickUpAction for the first item found, effectively allowing the Actor to pick it up.
     *
     * @param actor The actor performing the pickup action.
     * @param map The game map containing the actor and items.
     * @return An action that allows the actor to pick up an item, or null if no items are available to pick up.
     */
    @Override
    public Action getAction(Actor actor, GameMap map)
    {
        Location actorLocation = map.locationOf(actor);
        List<Item> items = actorLocation.getItems();

        if (!items.isEmpty()) {
            int itemPickedUp = random.nextInt(0,items.size());
            Item itemToPickUp = items.get(itemPickedUp);
            return new PickUpAction(itemToPickUp);
        }

        return null;
    }
}
