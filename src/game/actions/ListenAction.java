package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.monologues.MonologueCapable;

public class ListenAction extends Action {
    private MonologueCapable monologueCapable;
    private String objectName;

    public ListenAction(MonologueCapable monologueCapable, String objectName) {
        this.monologueCapable =monologueCapable;
        this.objectName = objectName;
    }

    @Override
    public String execute(Actor actor, GameMap map) {
        return monologueCapable.getMonologue(actor);
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " Listen to " + this.objectName;
    }
}
