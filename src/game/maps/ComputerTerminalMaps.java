package game.maps;

import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.GroundFactory;

import java.io.IOException;
import java.util.List;

public class ComputerTerminalMaps extends GameMap {

    private String mapName;

    public ComputerTerminalMaps(GroundFactory groundFactory, char groundChar, int width, int height, String mapName) {
        super(groundFactory, groundChar, width, height);
        this.mapName = mapName;
    }

    public ComputerTerminalMaps(GroundFactory groundFactory, List<String> lines, String mapName) {
        super(groundFactory, lines);
        this.mapName = mapName;
    }

    public ComputerTerminalMaps(GroundFactory groundFactory, String mapFile, String mapName) throws IOException {
        super(groundFactory, mapFile);
        this.mapName = mapName;
    }

    public String getName(){
        return this.mapName;
    }

}
