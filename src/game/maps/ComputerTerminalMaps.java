package game.maps;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.GroundFactory;

import java.io.IOException;
import java.util.List;

/**
 * ComputerTerminalMaps that inherits GameMap. Adds the name of each map
 */
public class ComputerTerminalMaps extends GameMap {

    private String mapName;

    /**
     * Constructor.
     *
     * @param groundFactory Factory to create Ground objects
     * @param groundChar    Symbol that will represent empty Ground in this map
     * @param width         width of the GameMap, in characters
     * @param height        height of the GameMap, in characters
     * @param mapName       name of the map
     */
    public ComputerTerminalMaps(GroundFactory groundFactory, char groundChar, int width, int height, String mapName) {
        super(groundFactory, groundChar, width, height);
        this.mapName = mapName;
    }

    /**
     * Constructor that creates a map from a sequence of ASCII strings.
     *
     * @param groundFactory Factory to create Ground objects
     * @param lines         List of Strings representing rows of the map
     * @param mapName       name of the map
     */
    public ComputerTerminalMaps(GroundFactory groundFactory, List<String> lines, String mapName) {
        super(groundFactory, lines);
        this.mapName = mapName;
    }

    /**
     * Constructor that reads a map from file.
     *
     * @param groundFactory Factory to create Ground objects
     * @param mapFile       Name of a file containing an ASCII representation of a
     *                      level
     * @throws IOException when file I/O fails
     * @param mapName       name of the Map
     */
    public ComputerTerminalMaps(GroundFactory groundFactory, String mapFile, String mapName) throws IOException {
        super(groundFactory, mapFile);
        this.mapName = mapName;
    }

    /**
     * Getter to get the name of map
     * @return String name of the map
     */
    public String getName(){
        return this.mapName;
    }

}
