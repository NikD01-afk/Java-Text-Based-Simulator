package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;
import org.uob.a2.model.*;

public class InfoCommand extends Command{ //inherits from command class
    //Constructor
    public InfoCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        String resourceORentity = words.get(1);
        if (words.size()<2){
            return "Needs to be in the form info|i <resource OR entity>";
        }

        if(resourceORentity.equals("resources")){ //if the user types i/info resources then
            //call displayResources() method
            return displayResources(ctx.state());
        }

        else if (resourceORentity.equals("entities")){
            return displayEntities(ctx.state());
        }
        else{
            return "This resource or entity doesn't exist";
        }
    }


    //method if user wants to know about resources
    public String displayResources(SimulationState state){
        String result = "";
        for (ResourceType type: ResourceType.values()){
            result += type.name() + ": " + state.getResourceAmount(type) + "\n";
        }
        return result;
    }

    //method if user wants to know about entities
    //in format of lecture video demonstration
    public String displayEntities(SimulationState state){
        String result = "";
        //loop producers
        for (Producer p : state.getProducers()){
            result+= p.getName() + "-" + p.getAmount() + " [" + p.getProduct() + " x" +p.getAmount() + "]" + "\n";
        }

        //loop converters
        for (Converter c : state.getConverters()){
            result += c.getName() + "-" + "1" + " [" + c.getInput() + " x" + c.getInputAmount() + "---> " + c.getOutput() + " x" + c.getOutputAmount() + "]" + "\n";
        }

        for (Consumer c : state.getConsumers()){
            result += c.getName() + "-" + c.getAmount() + " [" + c.getProduct() + " x" + c.getAmount() + " to consume" + "\n";
        }
        return result;
        
    }
}