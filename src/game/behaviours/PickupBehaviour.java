package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.items.PickUpAction;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

public class PickupBehaviour implements Behaviour
{

    @Override
    public Action getAction(Actor actor, GameMap map)
    {
        Location actorLocation = map.locationOf(actor);
        List<Item> items = actorLocation.getItems();

        if (!items.isEmpty()) {
            Item itemToPickUp = items.get(0);
            return new PickUpAction(itemToPickUp);
        }

        return null;
    }
}
