package game.monologues;

import edu.monash.fit2099.engine.actors.Actor;
import game.actors.Player;

public interface MonologueCapable
{
    String getMonologue(Actor actor);

    String getItemName();
}