package game.items.scraps;

import edu.monash.fit2099.engine.actions.Action;
import edu.monash.fit2099.engine.actions.ActionList;
import edu.monash.fit2099.engine.actors.Actor;
import game.actions.AddCreditAction;

public class PotOfGold extends Scrap{
    private static int CREDIT = 10;
    public PotOfGold() {
        super("Pot of Gold", '$', true);
    }

    @Override
    public ActionList allowableActions(Actor owner) {
        ActionList actions = new ActionList();
        actions.add(new AddCreditAction(this, CREDIT, "takes out", "gold"));
        return actions;
    }
}
