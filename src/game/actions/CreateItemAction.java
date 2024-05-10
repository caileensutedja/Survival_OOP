package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.printableItems.DragonSlayerSword;
import game.printables.printableItems.EnergyDrink;
import game.printables.printableItems.PurchasableItem;
import game.printables.printableItems.ToiletPaperRoll;

import java.util.Random;

/**
 * CreateItemAction that inherits the Action abstract class
 *
 * @author Kaihong Zheng
 */
public class CreateItemAction extends Action {

    Random random = new Random();
    private Actor target;
    private PurchasableItem item;



    /**
     * Creates an CreateItemAction object
     * @param target - Actor performing action
     * @param item - item to be printed
     */
    public CreateItemAction(Actor target, PurchasableItem item){
        this.target = target;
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

        if (target.getBalance() >= item.getPrice()) {
            if (!item.attemptPurchase(target)) {
                if (target.getBalance() < item.getPrice()) {
                    String failMessage = String.format("Your wallet balance is not enough to purchase %s which cost %d credit. Your remaining balance is %d credit", item.getItemName(), item.getPrice(), target.getBalance());
                    item.setBackOriginalPrice();
                    return failMessage;
                }
                return "Error has occurred: " + item.getPrice() + " credits has been deducted from your balance. Your balance: " + target.getBalance();
            }
            String successMessage = String.format("Purchase successful, " + item.getPrice() + " credits has being deducted. " + item.getItemName() + " has being added to your inventory. Your remaining balance: " + target.getBalance());
            item.setBackOriginalPrice();
            return successMessage;
        }
        return String.format("Your wallet balance is not enough to purchase %s which cost %d credit. Your remaining balance is %d credit", item.getItemName(), item.getPrice(), target.getBalance());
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
