package game.grounds.computer;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.printables.printableItems.PurchasableItem;

import java.util.ArrayList;

/**
 * ComputerTerminal class that extends Ground and implements ComputerTerminalCreatable
 * Adds different types of printables into the list and then returning a list of actions.
 */
public class ComputerTerminal extends Ground implements ComputerTerminalCreatable {

    private ArrayList<PurchasableItem> printable = new ArrayList<>();

    /**
     * Constructor.
     */
    public ComputerTerminal() {
        super('=');
    }

    /**
     *  Add PrintableUseless into the list
     * @param computerCreatable An object that is able to be print by the terminal only can pick up and drop down
     */
    public void addPrintable(PurchasableItem computerCreatable){
        printable.add(computerCreatable);
    }


    /**
     * Creates CreateItemAction action returns a list of print action on the Computer Terminal
     * @param actor the actor that performs the action
     * @return a print action
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for (PurchasableItem computerTerminalCreatable: printable){
            Action createItemAction = getCreateActionPrintableConsume(actor, computerTerminalCreatable);
            actions.add(createItemAction);
        }
        return actions;
    }
}
