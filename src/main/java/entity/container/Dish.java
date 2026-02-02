package entity.container;

import entity.base.Container;
import entity.base.Ingredient;
import logic.StringUtil;

public class Dish extends Container {
    private int dirty;

    public Dish() {
        super("Dish", 4);
        setDirty(0);
    }
    public Dish(int dirty){
        super("Dish",4);
        setDirty(dirty);
    }
    public boolean isDirty(){
        return (dirty>0);
    }
    public boolean verifyContent(Ingredient i){
        return (!this.isDirty() && i.isEdible());
    }
    public void setDirty(int dirty) {
        this.dirty = (dirty<0)? 0:dirty;
        if(dirty>0){
            setName("Dirty Dish");
        }else {
            setName("Dish");
        }
    }

    public int getDirty() {
        return dirty;
    }
    public void clean(int amount){
        setDirty(getDirty()-amount);
    }
    public String toString(){
        if(this.isDirty()) return StringUtil.formatNamePercentage(getName(),getDirty());
        return super.toString();
    }
}
