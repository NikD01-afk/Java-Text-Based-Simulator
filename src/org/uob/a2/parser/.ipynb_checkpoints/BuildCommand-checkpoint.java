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
        String entity = String.join(" ", words.subList(1, words.size())); //such that two word entities work!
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
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 10){
                return "Not enough credits to create a snake";
            }
            ctx.state().getProducers().add(new Snake());
            ctx.state().removeResource(ResourceType.CREDITS,10);
            return "Snake has been created";
        }

        else if (entity.startsWith("silk worm")){
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 10){
                return "Not enough credits to create a silk worm";
            }
            ctx.state().getProducers().add(new SilkWorm());
            ctx.state().removeResource(ResourceType.CREDITS,10);
            return "Silk Worm has been created";
        }

        else if (entity.equals("goat")){
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 10){
                return "Not enough credits to create a goat";
            }
            ctx.state().getProducers().add(new Goat());
            ctx.state().removeResource(ResourceType.CREDITS,10);
            return "Goat has been created";
        }

        else if (entity.startsWith("tanning machine")){
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 20){
                return "Not enough credits to build a tanning machine";
            }
            ctx.state().getConverters().add(new TanningMachine());
            ctx.state().removeResource(ResourceType.CREDITS,20);
            return "A Tanning machine has been built";
        }

        else if (entity.startsWith("shearing machine")){
            if (ctx.state().getResourceAmount(ResourceType.CREDITS) < 20){
                return "Not enough credits to build a shearing machine";
            }
            ctx.state().getConverters().add(new ShearingMachine());
            ctx.state().removeResource(ResourceType.CREDITS,20);
            return "A Shearing Machine has been built";
        }

        else if (entity.startsWith("exotic jacket")){
            boolean canBuildConsumer = ctx.state().getResourceAmount(ResourceType.LEATHER)>=10 && ctx.state().getResourceAmount(ResourceType.SILK)>=10 && ctx.state().getResourceAmount(ResourceType.CASHMERE)>=10;

            if (canBuildConsumer){
                ctx.state().removeResource(ResourceType.LEATHER,10);
                ctx.state().removeResource(ResourceType.SILK,10);
                ctx.state().removeResource(ResourceType.CASHMERE,10);
                ctx.state().getConsumers().add(new ExoticJacket());
                return "Exotic Jacket Created";
            }
            return "Not enough materials to create exotic jacket";
        }

        else{
            return "This is an unknown entity";
        }
    }


    
}