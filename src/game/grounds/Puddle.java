package game.grounds;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Ground;
import game.actions.ConsumeItemAction;
import game.items.foods.Consumable;

/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author kylepatocs
 */
public class Puddle extends Ground implements Consumable {
    /**
     * Constructor
     */
    public Puddle() {
        super('~');
    }

    @Override
    public Action getConsumableAction(Actor actor, Item item, int HealthRestore) {
        return new ConsumeItemAction(actor, item, 1);
    }
}

