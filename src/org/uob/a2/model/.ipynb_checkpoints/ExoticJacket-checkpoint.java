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
        if (ctx.state().getResourceAmount(getProduct()) >= getAmount()){
            ctx.state().removeResource(getProduct(),getAmount()); //for tets
            ctx.state().removeResource(ResourceType.SILK,10); //remove 10 silk
            ctx.state().removeResource(ResourceType.CASHMERE,10); //remove 10 cashmere
            ctx.state().addResource(ResourceType.EXOTIC_JACKET,1); //add an exotic jacket
        }
    }

    //csv method
    public String toCSV(){
        return "Exotic Jacket," + getProduct() + "," + getAmount();
    }



    
}