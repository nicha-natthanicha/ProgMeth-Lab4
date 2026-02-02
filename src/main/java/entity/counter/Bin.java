package entity.counter;

import logic.Player;
import entity.base.Container;
import entity.base.Ingredient;
import entity.base.Item;

public class Bin extends Counter{
    public Bin(){
        super("Bin");
    }
    @Override
    public void interact(Player p){
        if(!p.isHandEmpty()){
            Item item = p.getHoldingItem();

            if (item instanceof Ingredient) {
                p.setHoldingItem(null);
            } else if (item instanceof Container) {
                ((Container) item).clearContent();
            }
        }
    }
}
