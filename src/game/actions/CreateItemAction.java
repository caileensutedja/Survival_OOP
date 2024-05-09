package game.actions;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.GameMap;
import game.printables.printableItems.DragonSlayerSword;
import game.printables.printableItems.EnergyDrink;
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
    private Item item;
    private int price;
    private int percentage;

    /**
     * Creates an CreateItemAction object
     * @param target - Actor performing action
     * @param item - item to be printed
     * @param price - credit takes to print the item from computer terminal
     * @param percentage - probability of price change
     */
    public CreateItemAction(Actor target, Item item, int price, int percentage){
        this.target = target;
        this.item = item;
        this.price = price;
        this.percentage = percentage;
    }

    /**
     * Set new price for the item
     * @param newPrice - new price to set
     */
    public void setPrice(int newPrice){
        this.price = newPrice;
    }

    /**
     * Get the price of the item
     * @return - price of the item
     */
    public int getPrice(){
        return this.price;
    }

    /**
     * Adds item into the targets inventory if the requirements are meet
     * @param actor The actor performing the action.
     * @param map The map the actor is on.
     * @return string output as a result of create item action
     */
    @Override
    public String execute(Actor actor, GameMap map) {
        //Condition check for toilet paper
        if (item.toString().equals(ToiletPaperRoll.NAME)){
            if( random.nextInt(0,100) <= percentage){
                setPrice(ToiletPaperRoll.OVER_SUPPLY_PRICE);
            }
        }

        if (target.getBalance() < getPrice()){
            return "Your wallet balance is not enough to purchase " + item + " which cost " + price + ". Your balance: " + target.getBalance();
        }

        // Condition check for energy drink
        if (item.toString().equals(EnergyDrink.NAME)){
            //TODO: May need to add comments to indicate that price has doubled so it is not successful
            if ( random.nextInt(0,100) <= percentage){
                setPrice(getPrice() *2);
            }
            if (target.getBalance() < getPrice()){
                return "Your wallet balance is not enough to purchase " + item + " which cost " + price + ". Your balance: " + target.getBalance();
            }
        }

        // Condition check for Dragon Slayer Sword
        else if (item.toString().equals(DragonSlayerSword.NAME)){

            if( random.nextInt(0,100) <= percentage){
                target.deductBalance(price);
                return "Error has occurred " + price + " credits has being deducted from you balance . Your balance: " + target.getBalance();
            }
        }

        target.deductBalance(price);
        target.addItemToInventory(item);
        return "Purchase successful, " + price + " credits has being deducted. " + item + " has being added to your inventory. Your remaining balance: " + target.getBalance();
    }

    /**
     * Menu Description
     * @param actor The actor performing the action.
     * @return Menu description of the action
     */
    @Override
    public String menuDescription(Actor actor) {
        return "Print " + item + " for " + price + " credits";
    }
}
