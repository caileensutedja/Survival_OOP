package game.printables;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;
import game.actions.ListenAction;
import game.monologues.MonologueAiDevice;
import game.monologues.MonologueCapable;

public class AIDevice extends Item implements PurchasableItem, MonologueCapable
{
    private final int PRICE = 50;
    private final int PROBABILITY = 100;
    private int tickSinceLastPayment;
    private int price;

    public AIDevice() {
        super("Astley", 'z', true);
        this.price = PRICE;
        this.tickSinceLastPayment = 0;
    }

    public AIDevice(String name, char displayChar, boolean portable, int tickSinceLastPayment, int price)
    {
        super(name, displayChar, portable);
        this.tickSinceLastPayment = tickSinceLastPayment;
        this.price = price;
    }

    @Override
    public boolean attemptPurchase(Actor target) {
        target.deductBalance(this.price);
        target.addItemToInventory(new AIDevice());
        return true;
    }

    @Override
    public String getItemName() {
        return super.toString();
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public int getProbability() {
        return PROBABILITY;
    }

    @Override
    public void setBackOriginalPrice() {
        this.price = PRICE;
    }

    @Override
    public void tick(Location currentLocation, Actor actor)
    {
        if (actor.getItemInventory().contains(this)){
            tickSinceLastPayment++;
            if (tickSinceLastPayment >= 5){
                if(actor.getBalance() > 0){
                    actor.deductBalance(1);
                    tickSinceLastPayment = 0;
                    System.out.println("You have resumed subscription to " + getItemName());
                }else {
                    System.out.println("Not enough credit for " + getItemName() +" subscription fee.");
                }
            }
        }
    }

    @Override
    public String getMonologue(Actor actor)
    {
        return MonologueAiDevice.getMonologue(actor);
    }

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        if (owner.getBalance() > 0) {
            actions.add(new ListenAction(this, getItemName()));
        } else {
            System.out.println("Not enough credit to listen to " + getItemName() + ".");
        }
        return actions;
    }
}
