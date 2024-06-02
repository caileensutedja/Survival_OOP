package game.monologues;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Player;

/**
 * Public interface of monologueCapable.
 * Created by:
 * @author Rafienotsleeping
 * Mondified by:
 * @author caileensutedja
 */
public interface MonologueCapable
{
    /**
     * Method to get the monologue from the actor.
     * @param actor The actor.
     * @return The monologue options
     */
    String getMonologue(Actor actor);

    /**
     * Method to get the item's name.
     * @return The item name.
     */
    String getItemName();
}