package entity.counter;

import entity.base.Ingredient;
import entity.base.Choppable; // อย่าลืม import Interface นี้
import logic.Player;

public class ChoppingBoard extends Counter {

    public ChoppingBoard() {
        super("Chopping Board");
    }

    @Override
    public void interact(Player p) {
        if (!isPlacedContentEmpty()) {
            super.interact(p);
        } else {
            if (p.getHoldingItem() instanceof Ingredient) {
                super.interact(p);

                if (getPlacedContent() instanceof Choppable) {
                    ((Choppable) getPlacedContent()).chop();
                }
            }
        }
    }
}