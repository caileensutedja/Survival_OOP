package game.grounds.computer;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.CreateItemAction;
import game.printables.printableItems.PurchasableItem;

/**
 * ComputerTerminalCreatable interface
 * @author Kaihong Zheng
 */
public interface ComputerTerminalCreatable {
    /**
     * Creates a computer creatable object
     * @param actor the actor preforming action
     * @param item the  PurchasableItem
     * @return new CreateItemAction
     */
    default Action getCreateActionPrintableConsume(Actor actor, PurchasableItem item) {
        return new CreateItemAction(actor, item);
    }

}
