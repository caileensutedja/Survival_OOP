package game.items.foods;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;

import static game.spawners.Spawnable.random;

public class JarOfPickles extends Food{

    private static int CHANCE = 50;

    public JarOfPickles() {
        super("Jar of Pickles", 'n', true, 1);
    }

    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction;
        if( random.nextInt(0,100)<= CHANCE) {
            consumeItemAction = getConsumableAction(actor, this, getHealthRestore());
        } else{
            consumeItemAction = getConsumableAction(actor, this, -1);
        }
        actions.add(consumeItemAction);
        return actions;
    }
}
