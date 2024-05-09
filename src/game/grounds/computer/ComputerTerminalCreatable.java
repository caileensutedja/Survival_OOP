package game.grounds.computer;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.CreateItemAction;
import game.printables.PrintableConsume;
import game.printables.PrintableUselessItem;
import game.printables.PrintableWeaponItem;

/**
 * ComputerTerminalCreatable interface
 * @author Kaihong Zheng
 */
public interface ComputerTerminalCreatable {
    /**
     * Creates a computer creatable object
     * @param actor the actor preforming action
     * @param item the PrintableConsume
     * @return new CreateItemAction
     */
    default Action getCreateActionPrintableConsume(Actor actor, PrintableConsume item) {
        return new CreateItemAction(actor, item, item.getPrice(), item.getProbability());
    }

    /**
     * Creates a computer creatable object
     * @param actor the actor preforming action
     * @param item the PrintableWeaponItem
     * @return new CreateItemAction
     */
    default Action getCreateActionPrintableWeaponItem(Actor actor, PrintableWeaponItem item) {
        return new CreateItemAction(actor, item, item.getPrice(), item.getProbability());
    }

    /**
     * Creates a computer creatable object
     * @param actor the actor preforming action
     * @param item the PrintableUselessItem
     * @return new CreateItemAction
     */
    default Action getCreateActionPrintableWeaponItem(Actor actor, PrintableUselessItem item) {
        return new CreateItemAction(actor, item, item.getPrice(), item.getProbability());
    }


}
