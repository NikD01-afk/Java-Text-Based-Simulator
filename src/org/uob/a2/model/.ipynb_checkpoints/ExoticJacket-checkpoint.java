package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Consumer;
import org.uob.a2.engine.SimulationState;

public class ExoticJacket extends Consumer{
    public ExoticJacket(){
        super("Exotic Jacket", ResourceType.LEATHER, 10); //Leather[10] + Silk[10] + CashMere[10] = 1 exotic jacket
        //but again there is only 1 parameter for the resource type so we need to code the others below
    }

    public void consume(Context ctx){
        ctx.state().removeResource(getProduct(),getAmount());
    }

    //csv method
    public String toCSV(){
        return "Exotic Jacket," + getProduct() + "," + getAmount();
    }
}