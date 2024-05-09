package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.MoveActorAction;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.List;

/**\
 * Follow Behaviour for Mobs that need to follow a particular actor
 *
 * Initially Created by:
 * @author FIT2099 Team
 *
 * Built Upon by:
 * @author kylepatocs
 */
public class FollowBehaviour implements Behaviour {

    private final Actor target;

    /**
     * Constructor
     * @param subject the actor that is followed
     */
    public FollowBehaviour(Actor subject) {
        this.target = subject;
    }

    /**
     * Create an action to move the actor in the direction of its target.
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return either null or a new action to move the actor in the direction of the target
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        if (!map.contains(target) || !map.contains(actor)) {
            return null;
        }
        Location mobLocation = map.locationOf(actor);
        Location targetLocation = map.locationOf(target);

        int currentDistance = distance(mobLocation, targetLocation);
        if (currentDistance <= 2) {
            for (Exit exit : mobLocation.getExits()) {
                Location destination = exit.getDestination();
                if (destination.canActorEnter(actor)) {
                    int newDistance = distance(destination, targetLocation);
                    if (newDistance < currentDistance) {
                        return new MoveActorAction(destination, exit.getName());
                        }
                    }
                }
        }

        return null;
    }


    /**
     * Compute the Manhattan distance between two locations.
     *
     * @param a the first location
     * @param b the first location
     * @return the number of steps between a and b if you only move in the four cardinal directions.
     */
    private int distance(Location a, Location b) {
        return Math.abs(a.x() - b.x()) + Math.abs(a.y() - b.y());
    }
}
