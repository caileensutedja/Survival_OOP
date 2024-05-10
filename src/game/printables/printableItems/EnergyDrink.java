package game.printables.printableItems;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import game.actions.ConsumeItemAction;
import game.actors.Status;

/**
 * EnergyDrink class that extends PrintableConsume
 * @author Kaihong Zheng
 */
public class EnergyDrink extends Item implements PurchasableItem{

    public static final String NAME = "Energy drink";
    private static final int HEAL_POINT = 1;
    private int healPoint;

    private int price;
    private int probability;

    public static final int ORIGINAL_PRICE  = 10;

    /**
     * Default Constructor
     */
    public EnergyDrink(){
        super(NAME, '*', true);
        this.healPoint = HEAL_POINT;
        this.addCapability(Status.CONSUMABLE);
        this.price = ORIGINAL_PRICE;
        this.probability = 20;
    }

    /**
     * Getter for healPoint of item
     * @return healpoint of item
     */
    public int getHealPoint(){
        return this.healPoint;
    }

    /**
     * Setter to set the new healPoint
     * @param newHealPoint new healPoint
     */
    public void setHealPoint(int newHealPoint){
        this.healPoint = newHealPoint;
    }

    /**
     * Modifiable constructor
     * @param name name of the Energy drink
     * @param displayChar the Energy drink display character
     * @param portability can be pick up/drop down
     * @param probability probability that price will increase/decrease
     * @param price credit that requires to print the object
     * @param healPoint heal point of the item
     */
    public EnergyDrink(String name, char displayChar, boolean portability, int probability, int price, int healPoint) {
        super(name, displayChar, portability);
        setHealPoint(healPoint);
        this.probability = probability;
        this.price =price;
    }

    /**
     * List of allowable actions that the item can perform to the current actor
     * @param actor the actor that owns the item
     * @return an unmodifiable list of Actions
     */
    @Override
    public ActionList allowableActions(Actor actor) {
        ActionList actions = new ActionList();
        Action consumeItemAction = new ConsumeItemAction(actor, this, getHealPoint());
        actions.add(consumeItemAction);
        return actions;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        if ( random.nextInt(0,100) <= this.getProbability()){
            this.setPrice(this.getPrice() *2);
        }
        if (target.getBalance() < this.getPrice()){
            return false;
        }
        target.deductBalance(this.getPrice());
        target.addItemToInventory(new EnergyDrink());
        return true;
    }

    private void setPrice(int newPrice) {
        this.price = newPrice;
    }

    @Override
    public String getItemName() {
        return NAME;
    }


    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getProbability() {
        return this.probability;
    }

    @Override
    public void setBackOriginalPrice() {
        this.price = ORIGINAL_PRICE;
    }
}
