package game.grounds.computer;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.maps.ComputerTerminalMaps;
import game.actions.TravelMapAction;
import game.actions.CreateItemAction;
import game.printables.PurchasableItem;

import java.util.ArrayList;

/**
 * ComputerTerminal class that extends Ground and
 * Adds purchaseableItems into the list and then returning a list of actions.
 */
public class ComputerTerminal extends Ground{

    private ArrayList<PurchasableItem> printable = new ArrayList<>();

    private ArrayList<ComputerTerminalMaps> maps = new ArrayList<>();

    /**
     * Constructor.
     */
    public ComputerTerminal() {
        super('=');
    }

    /**
     *  Add PurchasableItem into the list
     * @param computerCreatable An item that is able to be print by the terminal
     */
    public void addPrintable(PurchasableItem computerCreatable){
        printable.add(computerCreatable);
    }

    /**
     * Add computerTerminalMaps into the list
     * @param map An map that the actor can be travel to
     */
    public void addTravelMaps(ComputerTerminalMaps map){ maps.add(map);};

    /**
     * Creates CreateItemAction action returns a list of print action on the Computer Terminal
     * @param actor the actor that performs the action
     * @param location location of the actor
     * @param direction string representation of the position
     * @return a print action
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for (PurchasableItem computerTerminalCreatable: printable){
            Action createItemAction = new CreateItemAction(computerTerminalCreatable);
            actions.add(createItemAction);
        }
        for (ComputerTerminalMaps map: maps){
            if (!map.contains(actor)) {
                Action teleportMapAction = new TravelMapAction(map);
                actions.add(teleportMapAction);
            }
        }
        return actions;
    }
}
