package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Producer;
import org.uob.a2.engine.SimulationState;

public class Goat extends Producer{
    public Goat(){
        super("Goat", ResourceType.GOAT_SKIN, 10);
    }

    public String toCSV(){
        return "Goat," + getProduct() + "," + getAmount();
    }

    public void produce(Context ctx){
        ctx.state().addResource(getProduct(),getAmount()); //produces 10 goat skin
    }

}