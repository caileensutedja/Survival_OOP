package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.SellableItem;
import game.actions.AddCreditAction;
import game.actors.Status;

import java.util.Random;


/**
 * PotOfGold class to represent the item.
 *
 * Created By:
 * @author caileensutedja
 */
public class PotOfGold extends Scrap implements SellableItem {
    private static int CREDIT = 10;
    private final int PRICE = 500;
    private static final double DISCOUNT_PROBABILITY = 0.25;

    /**
     * Constructor for Pot of Gold.
     */
    public PotOfGold() {
        super("Pot of Gold", '$', true);
        this.addCapability(Status.SELLABLE_ITEM);
    }

    /**
     * Allowable actions list to add an action for any actor that owns this item.
     * @param owner the actor that owns the item
     * @return The actions.
     */
    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new AddCreditAction(this, CREDIT, "takes out", "gold"));
        return actions;
    }

    @Override
    public String getItemName() {
        return "Pot Of Gold";
    }

    @Override
    public int getSalePrice() {
        Random random = new Random();
        return random.nextDouble() < DISCOUNT_PROBABILITY ? 0 : PRICE;
    }
}
