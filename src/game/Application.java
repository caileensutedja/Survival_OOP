package game;

import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.GameMap;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.grounds.*;
import game.grounds.computer.ComputerTerminal;
import game.items.foods.JarOfPickles;
import game.items.scraps.LargeBolt;
import game.items.scraps.MetalPipe;
import game.items.scraps.MetalSheet;
import game.grounds.trees.InheritreeSapling;
import game.items.scraps.PotOfGold;
import game.printables.DragonSlayerSword;
import game.printables.EnergyDrink;
import game.printables.PurchasableItem;
import game.printables.ToiletPaperRoll;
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

        List<String> polymorphia = Arrays.asList(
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

        List<String> connascence = Arrays.asList(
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

        List<String> staticFactory = Arrays.asList(
                ".......",
                ".#####.",
                ".#___#.",
                ".#___#.",
                ".##_##.",
                ".......",
                ".......",
                ".......",
                ".......",
                ".......");

        // Maps
        GameMap gameMap = new GameMap(groundFactory, polymorphia);
        
        GameMap connascenceMap = new GameMap(groundFactory, connascence);
        GameMap staticFactoryMap = new GameMap(groundFactory, staticFactory);

        world.addGameMap(gameMap);
        world.addGameMap(connascenceMap);
        world.addGameMap(staticFactoryMap);

        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }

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

        //Req2
        gameMap.at(16, 2).setGround(new Crater(new AlienBugSpawner(player)));
        gameMap.at(20, 7).setGround(new Crater(new SuspiciousAstronautSpawner()));

        //Req3
        gameMap.at(10,10).addItem(new JarOfPickles());
        gameMap.at(20,10).addItem(new PotOfGold());

        //Req4
        ComputerTerminal computerTerminal = new ComputerTerminal();
        PurchasableItem energyDrink = new EnergyDrink();
        PurchasableItem dragonSlayerSword = new DragonSlayerSword();
        PurchasableItem toiletPaperRoll = new ToiletPaperRoll();
        PurchasableItem theseus = new Theseus();
        computerTerminal.addPrintable(energyDrink);
        computerTerminal.addPrintable(dragonSlayerSword);
        computerTerminal.addPrintable(toiletPaperRoll);
        computerTerminal.addPrintable(theseus);
        gameMap.at(14,6).setGround(computerTerminal);
        player.addBalance(1000);


        world.run();
        for (String line : FancyMessage.YOU_ARE_FIRED.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(200);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}
