package game.grounds;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.DrinkAction;
import game.actors.Ability;


/**
 * A class that represents the floor inside a building.
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author kylepatocs
 * @author caileensutedja
 */
public class Puddle extends Ground{
    private final int INCREASES_MAX_HP = 1;
    /**
     * Constructor
     */
    public Puddle() {
        super('~');
    }

    /**
     * Adding the action that can be done with the puddle.
     *
     * @param actor the Actor acting
     * @param location the current Location
     * @param direction the direction of the Ground from the Actor
     * @return The actions.
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        if (location.containsAnActor() && location.getActor().equals(actor) && actor.hasCapability(Ability.CAN_DRINK)) {
            actions.add(new DrinkAction(this.toString(), INCREASES_MAX_HP));
        }
        return actions;
}

    /**
     * Returns the string description of the class.
     *
     * @return The puddle string.
     */
    @Override
    public String toString() {
        return "Puddle";
    }
}
