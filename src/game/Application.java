package game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import edu.monash.fit2099.engine.displays.Display;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.FancyGroundFactory;
import edu.monash.fit2099.engine.positions.World;
import game.actors.Player;
import game.grounds.*;
import game.grounds.computer.ComputerTerminal;
import game.grounds.trees.Inheritree;
import game.grounds.trees.InheritreeGrowthStages;
import game.grounds.trees.InheritreeMature;
import game.printables.Theseus;
import game.items.foods.JarOfPickles;
import game.items.scraps.LargeBolt;
import game.items.scraps.MetalPipe;
import game.items.scraps.MetalSheet;
import game.grounds.trees.InheritreeSapling;
import game.items.scraps.PotOfGold;
import game.maps.ComputerTerminalMaps;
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
                "..........................~~~~",
                "..........................~~~~",
                "..........................~~~~",
                "~..........................~..",
                "~~...........#####............",
                "~~~..........#___#............",
                "~~~..........#___#............",
                "~~~..........##_##............",
                "~~~..................~~.......",
                "~~~~................~~~~......",
                "~~~~...............~~~~~......",
                "..~................~~~~.......",
                "....................~~........",
                ".............~~...............",
                "............~~~~..............");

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
        ComputerTerminalMaps polymorphinaMap = new ComputerTerminalMaps(groundFactory, polymorphia, "Polymorphia");
        ComputerTerminalMaps connascenceMap = new ComputerTerminalMaps(groundFactory, connascence, "Connascence");
        ComputerTerminalMaps staticFactoryMap = new ComputerTerminalMaps(groundFactory, staticFactory, "Static Factory");

        for (String line : FancyMessage.TITLE.split("\n")) {
            new Display().println(line);
            try {
                Thread.sleep(1);
            } catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        world.addGameMap(polymorphinaMap);
        world.addGameMap(connascenceMap);
        world.addGameMap(staticFactoryMap);



        Player player = new Player("Intern", '@', 4);
        world.addPlayer(player, polymorphinaMap.at(15, 6));

        Item bolt = new LargeBolt();
        polymorphinaMap.at(8, 8).addItem(bolt);

        Item sheet = new MetalSheet();
        polymorphinaMap.at(8,9).addItem(sheet);

        List<InheritreeGrowthStages> growthStages = new ArrayList<>();
        growthStages.add(InheritreeGrowthStages.MATURE);
        polymorphinaMap.at(3,4).setGround(new InheritreeSapling(growthStages));
        polymorphinaMap.at(24,12).setGround(new Crater(new HuntsmanSpiderSpawner()));

        Item metalpipe = new MetalPipe();
        polymorphinaMap.at(16,10).addItem(metalpipe);

        //Req2
        polymorphinaMap.at(16, 2).setGround(new Crater(new AlienBugSpawner(player)));
        polymorphinaMap.at(20, 7).setGround(new Crater(new SuspiciousAstronautSpawner()));

        //Req3
        polymorphinaMap.at(10,10).addItem(new JarOfPickles());
        polymorphinaMap.at(20,10).addItem(new PotOfGold());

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
        polymorphinaMap.at(14,6).setGround(computerTerminal);
        player.addBalance(1000);

        // Add maps to computer terminal
        computerTerminal.addTravelMaps(polymorphinaMap);
        computerTerminal.addTravelMaps(connascenceMap);
        computerTerminal.addTravelMaps(staticFactoryMap);

        //Add computer terminal to new maps
        connascenceMap.at(14,6).setGround(computerTerminal);
        staticFactoryMap.at(2,3).setGround(computerTerminal);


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
