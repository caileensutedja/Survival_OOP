package game.printables.printableItems;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.ConsumeItemAction;
import game.actors.Status;
import game.grounds.computer.ComputerTerminalCreatable;
import game.printables.PrintableConsume;

/**
 * EnergyDrink class that extends PrintableConsume it implements
 * ComputerTerminal.
 * @author Kaihong Zheng
 */
public class EnergyDrink extends PrintableConsume implements ComputerTerminalCreatable{

    public static final String NAME = "Energy drink";
    private static final int HEAL_POINT = 1;
    private int healPoint;

    /**
     * Default Constructor
     */
    public EnergyDrink(){
        super(NAME, '*', true, 20, 10);
        this.healPoint = HEAL_POINT;
        this.addCapability(Status.CONSUMABLE);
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
        super(name, displayChar, portability, probability, price);
        setHealPoint(healPoint);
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
}
