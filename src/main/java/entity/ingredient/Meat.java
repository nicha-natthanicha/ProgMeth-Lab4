package entity.ingredient;

import entity.base.Choppable;
import entity.base.Cookable;
import entity.base.Ingredient;
import logic.StringUtil;

public class Meat extends Ingredient implements Choppable,Cookable{
    private boolean chopState;
    private int cookedPercentage;

    public Meat() {
        super("Meat");
        setChopState(false);
        setCookedPercentage(0);
    }

    @Override
    public void chop(){
        if(!isChopped()){
            setChopState(true);
            setName("Minced Meat");
        }
    }
    @Override
    public boolean isChopped(){
        return chopState;
    }
    @Override
    public void cook(){
        if(!isChopped()){
            setCookedPercentage(getCookedPercentage()+10);
            if(0< getCookedPercentage() && getCookedPercentage()<=50){
                setName("Raw Meat");
                setEdible(false);
            }
            else if(getCookedPercentage()<=80){
                setName("Medium Rare Steak");
                setEdible(true);
            }
            else if(getCookedPercentage()<=100){
                setName("Well Done Steak");
                setEdible(true);
            }
            else{
                setName("Burnt Steak");
                setEdible(false);
            }
        }
        else {
            setCookedPercentage(getCookedPercentage()+15);
            if(0< getCookedPercentage() && getCookedPercentage()<=80){
                setName("Raw Burger");
                setEdible(false);
            }
            else if(getCookedPercentage()<=100){
                setName("Cooked Burger");
                setEdible(true);
            }
            else{
                setName("Burnt Burger");
                setEdible(false);
            }
        }
    }
    @Override
    public boolean isBurnt(){
        return (getCookedPercentage()>100);
    }
    @Override
    public String toString(){
        return StringUtil.formatNamePercentage(getName(),getCookedPercentage());
    }
    public boolean isChopState() {
        return chopState;
    }

    public int getCookedPercentage() {
        return cookedPercentage;
    }

    public void setChopState(boolean chopState) {
        this.chopState = chopState;
    }

    public void setCookedPercentage(int cookedPercentage) {
        this.cookedPercentage = cookedPercentage;
    }
}
