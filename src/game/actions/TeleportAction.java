package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;

import java.util.Random;

public class TeleportAction extends Action {

    private Item item;
    private Location location;
    private final Random random = new Random();


    public TeleportAction(Item item, Location location){
        System.out.println("output");
        this.item = item;
        this.location =location;
    }
    @Override
    public String execute(Actor actor, GameMap map) {
        int newX = random.nextInt(map.getXRange().max());
        int newY = random.nextInt(map.getYRange().max());
        map.moveActor(actor, map.at(newX,newY));
        return "Actor now has been teleported to (" +newX + ", " + newY + ")";
    }

    @Override
    public String menuDescription(Actor actor) {
        return actor + " teleports with " + item.toString();
    }

}
