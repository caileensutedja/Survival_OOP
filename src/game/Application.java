package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.World;
import game.actors.enemies.HuntsmanSpider;
import game.actors.Player;
import game.grounds.*;
import game.items.scraps.LargeBolt;
import game.items.scraps.MetalPipe;
import game.items.scraps.MetalSheet;
import game.grounds.trees.InheritreeSapling;
import game.spawners.AlienBugSpawner;
import game.spawners.HuntsmanSpiderSpawner;
import game.spawners.SuspiciousAstronautSpawner;

/**
 * The main class to start the game.
 * Created by:
 * @author Adrian Kristanto
 * Modified by:
 * @author kylepatocs
 */
public class Application {

    public static void main(String[] args) {

        World world = new World(new Display());

        FancyGroundFactory groundFactory = new FancyGroundFactory(new Dirt(),
                new Wall(), new Floor(), new Puddle());

        List<String> map = Arrays.asList(
                "...~~~~.........~~~...........",
                "...~~~~.......................",
                "...~~~........................",
                "..............................",
                ".............#####............",
                ".............#___#...........~",
                ".............#___#..........~~",
                ".............##_##.........~~~",
                ".................~~........~~~",
                "................~~~~.......~~~",
                ".............~~~~~~~........~~",
                "......~.....~~~~~~~~.........~",
                ".....~~~...~~~~~~~~~..........",
                ".....~~~~~~~~~~~~~~~~........~",
                ".....~~~~~~~~~~~~~~~~~~~....~~");

        GameMap gameMap = new GameMap(groundFactory, map);
        world.addGameMap(gameMap);

        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

        gameMap.at(7, 9).addActor(new HuntsmanSpider());
        gameMap.at(15, 8).addActor(new HuntsmanSpider());


        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, gameMap.at(15, 6));

        Item bolt = new LargeBolt();
        gameMap.at(8, 8).addItem(bolt);

        Item sheet = new MetalSheet();
        gameMap.at(8,9).addItem(sheet);



        gameMap.at(3,4).setGround(new InheritreeSapling());
        gameMap.at(24,12).setGround(new Crater(new HuntsmanSpiderSpawner()));

        Item metalpipe = new MetalPipe();
        gameMap.at(16,10).addItem(metalpipe);

        gameMap.at(10, 10).setGround(new Crater(new AlienBugSpawner(player)));
        gameMap.at(16,14). setGround(new Crater(new SuspiciousAstronautSpawner()));


        gameMap.at(10, 10).setGround(new Crater(new AlienBugSpawner(player)));
        gameMap.at(16,14). setGround(new Crater(new SuspiciousAstronautSpawner()));


        world.run();
    }
}

