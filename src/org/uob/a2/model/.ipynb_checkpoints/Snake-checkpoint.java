package org.uob.a2.model;
import org.uob.a2.engine.Context;
import org.uob.a2.engine.Producer;
import org.uob.a2.engine.SimulationState;


public class Snake extends Producer{
    public Snake(){
        super("Snake", ResourceType.SNAKE_SKIN, 10);
    }

    //abstract method from producer.java
    public void produce(Context ctx){
        ctx.state().addResource(getProduct(),getAmount());
    }

    public String toCSV(){
        return "Snake," + getProduct() + "," + getAmount();
    }


}