package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Location;
import game.maps.ComputerTerminalMaps;

/**
 * TravelMapAction class the extends Action class.
 * A class that is responsible for teleporting the actor to other map within the spaceship
 */
public class TravelMapAction extends Action {

    private ComputerTerminalMaps map;
    private final char spaceShipWall = '#';

    /**
     * Default Constructor
     * @param map map that the user can travel to
     */
    public TravelMapAction(ComputerTerminalMaps map){
        this.map = map;
    }

    /**
     * Find the absolute location where the player is located within the spaceship
     * @param actor actor to be transported
     * @param map map that the actor currently on
     * @return A location that indicates the location reference base on spaceship
     */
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

    /**
     * Adds the player to the new location based on the location reference
     * @param actor - actor to be moved
     * @param map - new map that actor should be added to
     * @param location - refernece location
     * @return A string that represents the new location within the newmap
     */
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
