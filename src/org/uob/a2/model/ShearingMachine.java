package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Converter;

public class ShearingMachine extends Converter{
    public ShearingMachine(){
        super("Shearing Machine", ResourceType.GOAT_SKIN, 10, ResourceType.CASHMERE, 1);
    }

    public void convert(Context ctx){
        boolean isEnough = ctx.state().removeResource(getInput(),getInputAmount()); //calls the removeResource method from simulation state that returns true or false depending if there is enough resource

        if (isEnough){
            ctx.state().addResource(getOutput(),getOutputAmount());
        }
        
    }

    public String toCSV(){
        return "Shearing Machine," + getInput() + "," + getInputAmount() + "," + getOutput() + "," + getOutputAmount();
    }

}