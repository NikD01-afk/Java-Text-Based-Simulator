package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Producer;
import org.uob.a2.engine.SimulationState;

public class Crocodile extends Producer{
    public Crocodile(){
        super("Crocodile", ResourceType.CROCODILE_SKIN,10);
    }

    //abstract method from producer
    public void produce(Context ctx){
        ctx.state().addResource(getProduct(),getAmount()); //produces 10 croco skin
    }

    public String toCSV(){
        return "Crocodile," + getProduct() + "," + getAmount();
    }

}