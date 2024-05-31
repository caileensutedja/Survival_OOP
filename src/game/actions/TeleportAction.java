package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;

/**
 * TeleportAction that teleports the actor to other position within the game map
 */
public class TeleportAction extends Action {

    private Item item;

    private final Random random = new Random();

    /**
     * Default constructor
     * @param item
     */
    public TeleportAction(Item item){
        this.item = item;
    }

    /**
     * Execute the action that teleports the play to random position within the map
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return a String that represents  the transtion of the actor
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        int newX = random.nextInt(map.getXRange().max());
        int newY = random.nextInt(map.getYRange().max());
        Location teleportLocation = new Location(map, newX, newY);
        if (map.isAnActorAt(teleportLocation)) {
            return "Teleport fails.";
        }
        map.moveActor(actor, map.at(newX,newY));
        return "Actor now has been teleported to (" +newX + ", " + newY + ")";
    }

    /**
     * Display message
     * @param actor The actor performing the action.
     * @return A menu discription
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports with " + item.toString();
    }

}
