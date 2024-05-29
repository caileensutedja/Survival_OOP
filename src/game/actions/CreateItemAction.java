package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.PurchasableItem;

import java.util.Random;

/**
 * CreateItemAction that inherits the Action abstract class
 *
 * @author Kaihong Zheng
 */
public class CreateItemAction extends Action {
    private PurchasableItem item;

    /**
     * Creates an CreateItemAction object
     * @param item - item to be printed
     */
    public CreateItemAction(PurchasableItem item){
        this.item = item;
    }

    /**
     * Adds item into the targets inventory if the requirements are meet
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return string output as a result of create item action
     */
    @Override
    public String execute(Actor actor, GameMap map) {

        if (actor.getBalance() >= item.getPrice()) {
            if (!item.attemptPurchase(actor)) {
                if (actor.getBalance() < item.getPrice()) {
                    String failMessage = String.format("Your wallet balance is not enough to purchase %s which cost %d credit. Your remaining balance is %d credit", item.getItemName(), item.getPrice(), actor.getBalance());
                    item.setBackOriginalPrice();
                    return failMessage;
                }
                return "Error has occurred: " + item.getPrice() + " credits has been deducted from your balance. Your balance: " + actor.getBalance();
            }
            String successMessage = String.format("Purchase successful, " + item.getPrice() + " credits has being deducted. " + item.getItemName() + " has being added to your inventory. Your remaining balance: " + actor.getBalance());
            item.setBackOriginalPrice();
            return successMessage;
        }
        return String.format("Your wallet balance is not enough to purchase %s which cost %d credit. Your remaining balance is %d credit", item.getItemName(), item.getPrice(), actor.getBalance());
    }

    /**
     * Menu Description
     * @param actor The actor performing the action.
     * @return Menu description of the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Print " + item.getItemName() + " for " + item.getPrice() + " credits";
    }
}
