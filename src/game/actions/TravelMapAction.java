package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.maps.ComputerTerminalMaps;

public class TravelMapAction extends Action {

    private ComputerTerminalMaps map;

    private final char spaceShipWall = '#';

    public TravelMapAction(ComputerTerminalMaps map){
        this.map = map;
    }

    public Location findLocationCurrentMap(Actor actor, GameMap map){
        Location actorLocation= map.locationOf(actor);

        int firstWallX = 0;
        int firstWallY = 0;

        for (int x = map.getXRange().min(); x < map.getXRange().max(); x++) {
            for (int y = map.getYRange().min(); y < map.getYRange().max(); y++) {
                if (map.at(x,y).getGround().getDisplayChar() == spaceShipWall) {
                    firstWallX = actorLocation.x() - x;
                    firstWallY =actorLocation.y() - y;
                    return map.at(firstWallX, firstWallY);
                }

            }
        }
        return null;
    }

    public String addPlayerToNewMap(Actor actor, GameMap map, Location location){

        for (int x = this.map.getXRange().min(); x < this.map.getXRange().max(); x++) {
            for (int y = this.map.getYRange().min(); y < this.map.getYRange().max(); y++) {
                if (this.map.at(x,y).getGround().getDisplayChar() == spaceShipWall) {
                    int xLocation = location.x() + x;
                    int yLocation = location.y() + y;
                    map.removeActor(actor); // removes actor so actors does not occur in two location
                    if (this.map.isAnActorAt(this.map.at(xLocation, yLocation))){ // checking weather there are actor at same position
                        return "Teleport failed due to another actor at same position";
                    }
                    this.map.addActor(actor, this.map.at(xLocation, yLocation));
                    return "Actor now traveled to " + this.map.getName() + " at (" + xLocation + ", " + yLocation + ")";
                }
            }
        }
        return null;
    }

    /**
     * Moves the actor to other maps
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return message of action that has being preformed
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        // Note according to Req1 traveling using terminal we can assume that each map has a separate spaceship.
        Location location = findLocationCurrentMap(actor, map);
        return addPlayerToNewMap(actor, map, location);
    }

    /**
     * Add display message
     * @param actor The actor performing the action.
     * @return String to display
     */
    @Override
    public String menuDescription(Actor actor) {
        return actor + " travels to " + map.getName();
    }
}
