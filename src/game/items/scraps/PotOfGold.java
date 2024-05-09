package game.items.scraps;

import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.AddCreditAction;

/**
 * PotOfGold class to represent the item.
 *
 * Created By:
 * @author caileensutedja
 */
public class PotOfGold extends Scrap{
    private static int CREDIT = 10;

    /**
     * Constructor for Pot of Gold.
     */
    public PotOfGold() {
        super("Pot of Gold", '$', true);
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
}
