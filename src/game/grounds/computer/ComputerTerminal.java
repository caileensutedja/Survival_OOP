package game.grounds.computer;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.Ground;
import edu.monash.fit2099.engine.positions.Location;
import game.printables.PrintableConsume;
import game.printables.PrintableUselessItem;
import game.printables.PrintableWeaponItem;

import java.util.ArrayList;

/**
 * ComputerTerminal class that extends Ground and implements ComputerTerminalCreatable
 * Adds different types of printables into the list and then returning a list of actions.
 */
public class ComputerTerminal extends Ground implements ComputerTerminalCreatable {

    private ArrayList<PrintableConsume> printableConsumes = new ArrayList<>();
    private ArrayList<PrintableWeaponItem> printableWeaponItems= new ArrayList<>();
    private ArrayList<PrintableUselessItem> printableUselessItems= new ArrayList<>();

    /**
     * Constructor.
     */
    public ComputerTerminal() {
        super('=');
    }

    /**
     * Add PrintableConsume into the list
     * @param computerCreatable An object that is able to be print by the terminal and consumed
     */
    public void addPrintableConsume(PrintableConsume computerCreatable){
        printableConsumes.add(computerCreatable);
    }

    /**
     * Add PrintableWeaponItem into the list
     * @param computerCreatable An object that is able to be print by the terminal and used as weapon
     */
    public void addPrintableWeaponItems(PrintableWeaponItem computerCreatable){
        printableWeaponItems.add(computerCreatable);
    }

    /**
     *  Add PrintableUseless into the list
     * @param computerCreatable An object that is able to be print by the terminal only can pick up and drop down
     */
    public void addPrintableUselessItems(PrintableUselessItem computerCreatable){
        printableUselessItems.add(computerCreatable);
    }


    /**
     * Creates CreateItemAction action returns a list of print action on the Computer Terminal
     * @param actor the actor that performs the action
     * @return a print action
     */
    @Override
    public ActionList allowableActions(Actor actor, Location location, String direction) {
        ActionList actions = new ActionList();
        for (PrintableConsume computerTerminalCreatable: printableConsumes){
            Action createItemAction = getCreateActionPrintableConsume(actor, computerTerminalCreatable);
            actions.add(createItemAction);
        }
        for (PrintableWeaponItem computerTerminalCreatable: printableWeaponItems){
            Action createItemAction = getCreateActionPrintableWeaponItem(actor, computerTerminalCreatable);
            actions.add(createItemAction);
        }
        for (PrintableUselessItem computerTerminalCreatable: printableUselessItems){
            Action createItemAction = getCreateActionPrintableWeaponItem(actor, computerTerminalCreatable);
            actions.add(createItemAction);
        }
        return actions;
    }
}
