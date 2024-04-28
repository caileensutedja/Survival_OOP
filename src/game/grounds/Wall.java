package game.grounds;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;

/**
 * Created by:
 * @author Riordan D. Alfredo
 * Modified by:
 * @author kylepatocs
 */
public class Wall extends Ground {

    /**
     * Constructor
     */
    public Wall() {
        super('#');
    }

    /**
     * Check whether an actor can enter this ground. In this case they cannot.
     * @param actor the Actor to check
     * @return boolean result
     */
    @Override
    public boolean canActorEnter(Actor actor) {
        return false;
    }
}
