package org.uob.a2.parser;

import org.uob.a2.*;
import org.uob.a2.engine.*;
import java.util.List;
import org.uob.a2.model.*;

public class BuildCommand extends Command{ //inherits from command class
    //Constructor
    public BuildCommand(List <String> words){
        super(words);
    }

    public String execute(Context ctx){
        String entity = words.get(1);
        if (words.size() < 2){
            return "If you want to build something it needs to be in form build <producer OR converter>";
        }

        if (entity.equals("crocodile")){
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 10){
                return "Not enough credits to create a crocodile";
            }
            ctx.state().getProducers().add(new Crocodile());
            ctx.state().removeResource(ResourceType.CREDITS,10);
            return "Crocodile has been created";
        }
        else if (entity.equals("snake")){
            ctx.state().getProducers().add(new Snake());
            return "Snake has been created";
        }

        else if (entity.equals("silk worm")){
            ctx.state().getProducers().add(new SilkWorm());
            return "Silk Worm has been created";
        }

        else if (entity.equals("goat")){
            ctx.state().getProducers().add(new Goat());
            return "Goat has been created";
        }

        else if (entity.equals("tanning machine")){
            ctx.state().getConverters().add(new TanningMachine());
            return "A Tanning machine has been built";
        }

        else if (entity.equals("shearing machine")){
            ctx.state().getConverters().add(new ShearingMachine());
            return "A Shearing Machine has been built";
        }
        else{
            return "This is an unknown entity";
        }
    }


    
}