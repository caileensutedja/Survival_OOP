package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ConsumeItemAction;
import game.actors.Ability;
import game.actors.Status;

import static game.spawners.Spawnable.random;

/**
 * JarOfPickles class that extends Food.
 *
 * Created By:
 * @author caileensutedja
 * Modified By:
 * @author kylepatocs
 */
public class JarOfPickles extends Food{

    private static int CHANCE = 50;

    /**
     * Constructor class for Jar of pickles.
     */
    public JarOfPickles() {
        super("Jar of Pickles", 'n', true, 1);
        this.addCapability(Status.POTENTIALLY_EXPIRED);
    }

    /**
     * Allowable actions class to add the actions.
     *
     * @param actor the actor that owns the item
     * @return The actions.
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction;
        if (random.nextInt(0, 100) <= CHANCE) {
            consumeItemAction = new ConsumeItemAction(actor, this, getHealthRestore());
        } else {
            consumeItemAction = new ConsumeItemAction(actor, this, -1);
        }
        actions.add(consumeItemAction);
        return actions;
    }

}
