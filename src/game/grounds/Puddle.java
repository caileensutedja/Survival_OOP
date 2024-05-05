package game.grounds;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DrinkAction;
import game.actors.Ability;
import game.items.foods.Consumable;

/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author kylepatocs
 */
public class Puddle extends Ground implements Consumable {
    private final int INCREASES_MAX_HP = 1;
    /**
     * Constructor
     */
    public Puddle() {
        super('~');
    }

    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor() && location.getActor().equals(actor) && actor.hasCapability(Ability.CAN_DRINK)) {
            actions.add(new DrinkAction(this.toString(), INCREASES_MAX_HP));
        }
        return actions;
}

    @Override
    public String toString() {
        return "Puddle";
    }
}
