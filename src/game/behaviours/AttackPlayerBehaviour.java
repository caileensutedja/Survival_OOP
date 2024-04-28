package game.behaviours;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.actors.Behaviour;
import edu.monash.fit2099.engine.positions.Exit;
import edu.monash.fit2099.engine.positions.GameMap;
import game.actions.AttackAction;
import game.actors.Status;

/**
 * Class for non player character to be able to attack the player
 */
public class AttackPlayerBehaviour implements Behaviour {
    /**
     * Creates an attack player action based on the location.
     * @param actor the Actor acting
     * @param map the GameMap containing the Actor
     * @return attack action if an attack is possible. If not returns null.
     */
    @Override
    public Action getAction(Actor actor, GameMap map) {
        for (Exit exit : map.locationOf(actor).getExits()) {
            Actor actorAtExit = map.getActorAt(exit.getDestination());
            if(actorAtExit != null) {
                if (actorAtExit.hasCapability(Status.HOSTILE_TO_ENEMY)){
                    Action attack = new AttackAction(actorAtExit, exit.getName());
                return attack;
                }
            }
        }
        return null;
    }
}
