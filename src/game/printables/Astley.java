package game.printables;

import edu.monash.fit2099.engine.actors.Actor;
import edu.monash.fit2099.engine.items.Item;
import edu.monash.fit2099.engine.positions.Location;

public class Astley extends Item implements PurchasableItem
{

    @Override
    public boolean attemptPurchase(Actor target)
    {
        return false;
    }

    @Override
    public String getItemName()
    {
        return null;
    }

    @Override
    public int getPrice()
    {
        return 0;
    }

    @Override
    public int getProbability()
    {
        return 0;
    }

    @Override
    public void setBackOriginalPrice()
    {

    }
}
