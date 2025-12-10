package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Producer;
import org.uob.a2.engine.SimulationState;

public class SilkWorm extends Producer{
    public SilkWorm(){
        super("Silk Worm", ResourceType.SILK,1); //Silk Worm produces amount 1 only of resource silk
    }

    public void produce(Context ctx){
        ctx.state().addResource(getProduct(),getAmount()); //adds this amount of silk after tick
    }

    public String toCSV(){
        return "Silk Worm," + getProduct() + "," + getAmount();
    }


    
}