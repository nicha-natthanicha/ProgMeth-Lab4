package entity.counter;

import logic.Player;
import logic.LogicUtil; // อย่าลืม import
import logic.InvalidIngredientException; // อย่าลืม import

public class Crate extends Counter {
    private String myIngredient;

    public Crate(String s) {
        // 1. แก้ไข Constructor: ใช้ s ตั้งชื่อได้เลย หรือเรียก setMyIngredient ก่อน
        setName(s + " Crate");
        setMyIngredient(s);
    }

    @Override
    public void interact(Player p) {
        if (!p.isHandEmpty() || !isPlacedContentEmpty()) {
            super.interact(p);
        } else {
            try {
                p.setHoldingItem(LogicUtil.createIngredientFromName(myIngredient));
            } catch (InvalidIngredientException e) {
                p.setHoldingItem(null);
            }
        }
    }

    public String getMyIngredient() {
        return myIngredient;
    }

    public void setMyIngredient(String myIngredient) {
        this.myIngredient = myIngredient;
    }
}