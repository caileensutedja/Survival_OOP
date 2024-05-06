package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Location;
import game.actors.Status;

import static game.spawners.Spawnable.random;

public class JarOfPickles extends Food{

    private static int CHANCE = 50;
    private static int EXPIRY_DATE = 20;
    private int age = 0;

    public JarOfPickles() {
        super("Jar of Pickles", 'n', true, 1);
    }

    @Override
    public ActionList allowableActions(Actor actor) {
        /*First option for expiry. When picked up 50% chance of it being expired*/
        ActionList actions = new ActionList();
        Action consumeItemAction;
        if (this.hasCapability(Status.POTENTIALLY_EXPIRED)) {
            if (random.nextInt(0, 100) <= CHANCE) {
                consumeItemAction = getConsumableAction(actor, this, getHealthRestore());
            } else {
                consumeItemAction = getConsumableAction(actor, this, -1);
            }
        } else {
            consumeItemAction = getConsumableAction(actor, this, getHealthRestore());
        }
        actions.add(consumeItemAction);
        return actions;
    }

    @Override
    public void tick(Location currentLocation) {
        /*Second option for expiry. Only once expiry date is hit does there become a 50% of food being expired*/
        super.tick(currentLocation);
        age = age + 1;
        if (age == EXPIRY_DATE) {
            this.addCapability(Status.POTENTIALLY_EXPIRED);
        }
    }
}
