package game.printables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class Astley extends Item implements PurchasableItem
{
    public static final String NAME = "AI Device";
    public static final int ORIGINAL_PRICE = 50;
    private int price;
    private int tickSinceLastPayment;
    private final int PROBABILITY = 100;



    public Astley(String name, char displayChar, boolean portable, int price)
    {
        super(name, displayChar, portable);
        this.price = price;
        this.tickSinceLastPayment = 0;
    }

    public Astley(){
        super(NAME, 'z', true);
        this.price = ORIGINAL_PRICE;
        this.tickSinceLastPayment = 0;

    }

    @Override
    public boolean attemptPurchase(Actor target)
    {
        target.deductBalance(price);
        target.addItemToInventory(new Astley());
        return true;

    }

    @Override
    public String getItemName()
    {
        return NAME;
    }

    @Override
    public int getPrice()
    {
        return this.price;
    }

    @Override
    public int getProbability()
    {
        return PROBABILITY;
    }

    @Override
    public void setBackOriginalPrice()
    {
        this.price = ORIGINAL_PRICE;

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
                }else {
                    System.out.println("not enough credit");
                }
            }

        }
    }
}
