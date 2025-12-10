package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Converter;

public class TanningMachine extends Converter{
    public TanningMachine(){
        super("Tanning Machine", ResourceType.CROCODILE_SKIN, 10, ResourceType.LEATHER,1); //10 croco skin + 10 snake skin = 1 Leather- but only 1 parameter for input so need to code snake skin below
    }

    public void convert(Context ctx){
        boolean isEnoughCroco = ctx.state().removeResource(getInput(), getInputAmount()); //is there enough croco skin
        boolean isEnoughSnake = ctx.state().removeResource(ResourceType.SNAKE_SKIN, getInputAmount()); //is there enough snake skin

        if (isEnoughCroco && isEnoughSnake){ //Is there 10 croco skin and 10 snake skin to make 1 leather
            //if yes then
            ctx.state().addResource(getOutput(), getOutputAmount()); //add 1 leather
        }

        else{
            if (isEnoughCroco){ //we have enough croco skin but not enough snake skin
                ctx.state().addResource(getInput(), getInputAmount()); //we return the croco skin back because the condition doesn't meet
            }

            if (isEnoughSnake){ //but not enough croco skin
                ctx.state().addResource(ResourceType.SNAKE_SKIN, getInputAmount()); //return the 10 snake skin back
            }
        }
    }

    //csv requirement
    public String toCSV(){
        return "Tanning Machine," + getInput() + "," + getInputAmount() + "," + getOutput() + "," + getOutputAmount();
    }

}