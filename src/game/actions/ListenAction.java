package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.monologues.MonologueCapable;

/**
 * ListenAction class that extends action class.
 * Created by:
 * @author caileensutedja
 * @author Rafienotsleeping
 */
public class ListenAction extends Action {
    private MonologueCapable monologueCapable;
    private String objectName;

    /**
     * Default constructor for ListenAction.
     * @param monologueCapable The monologue capable.
     * @param objectName The object name.
     */
    public ListenAction(MonologueCapable monologueCapable, String objectName) {
        this.monologueCapable =monologueCapable;
        this.objectName = objectName;
    }

    /**
     * Override method to execute the listen action.
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return the monologue of the object.
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        return monologueCapable.getMonologue(actor);
    }

    /**
     * Override method for the menu description.
     * @param actor The actor performing the action.
     * @return The description of listening to the device.
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " Listen to " + this.objectName;
    }
}
